package com.omni.scaffolding.modules.analytics.service;

import co.elastic.clients.elasticsearch._types.SortOrder;
import co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.config.OmniElasticsearchProperties;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDetailView;
import com.omni.scaffolding.modules.analytics.es.AnalyticsEventDocument;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsAppQueryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * 埋点明细 Elasticsearch 查询服务。
 *
 * <p>强制按 {@code envId} 隔离并按日索引检索；时间窗最多 31 天。
 * 仅在 {@code omni.elasticsearch.enabled=true} 时装配。
 */
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "omni.elasticsearch", name = "enabled", havingValue = "true")
public class AnalyticsEventQueryService {

    private static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");
    private static final DateTimeFormatter DAY_INDEX = DateTimeFormatter.ofPattern("yyyy.MM.dd");
    private static final int MAX_DETAIL_DAYS = 31;

    private final ElasticsearchOperations elasticsearchOperations;
    private final OmniElasticsearchProperties elasticsearchProperties;
    private final AnalyticsAppQueryMapper appQueryMapper;

    /**
     * 分页检索事件明细（强制 envId + 时间窗）。
     *
     * @param envId     环境主键
     * @param userId    可选，用户 ID 精确匹配
     * @param eventName 可选，事件名精确匹配
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）
     * @param page      页码
     * @param size      每页条数
     * @return 分页明细
     */
    public PageResult<AnalyticsEventDetailView> search(Long envId, String userId, String eventName,
                                                       LocalDate from, LocalDate to, Long page, Long size) {
        if (envId == null || appQueryMapper.findEnvById(envId) == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "环境不存在");
        }
        LocalDate end = to == null ? LocalDate.now(ZONE) : to;
        LocalDate start = from == null ? end.minusDays(0) : from;
        if (start.isAfter(end)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "开始日期不能晚于结束日期");
        }
        if (ChronoUnit.DAYS.between(start, end) > MAX_DETAIL_DAYS) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "明细查询最多 " + MAX_DETAIL_DAYS + " 天");
        }
        PageQuery pq = PageQuery.of(page, size);
        Instant fromTs = start.atStartOfDay(ZONE).toInstant();
        Instant toTs = end.plusDays(1).atStartOfDay(ZONE).toInstant();

        BoolQuery.Builder bool = new BoolQuery.Builder()
                .filter(f -> f.term(t -> t.field("envId").value(envId)))
                .filter(f -> f.range(r -> r.date(d -> d.field("eventTime")
                        .gte(fromTs.toString())
                        .lt(toTs.toString()))));
        if (StringUtils.hasText(userId)) {
            bool.filter(f -> f.term(t -> t.field("userId").value(userId.trim())));
        }
        if (StringUtils.hasText(eventName)) {
            bool.filter(f -> f.term(t -> t.field("eventName").value(eventName.trim())));
        }
        Query query = Query.of(q -> q.bool(bool.build()));
        NativeQuery nativeQuery = NativeQuery.builder()
                .withQuery(query)
                .withSort(s -> s.field(f -> f.field("eventTime").order(SortOrder.Desc)))
                .withPageable(PageRequest.of((int) (pq.getPage() - 1), (int) pq.getSize()))
                .build();

        IndexCoordinates coordinates = IndexCoordinates.of(indexNames(envId, start, end));
        SearchHits<AnalyticsEventDocument> hits = elasticsearchOperations.search(
                nativeQuery, AnalyticsEventDocument.class, coordinates);
        List<AnalyticsEventDetailView> records = hits.getSearchHits().stream()
                .map(SearchHit::getContent)
                .map(this::toView)
                .toList();
        return pq.toResult(hits.getTotalHits(), records);
    }

    /**
     * 按日期范围生成 ES 索引名列表（按环境 + 日分片）。
     *
     * @param envId 环境主键
     * @param from  开始日期（含）
     * @param to    结束日期（含）
     * @return 索引名数组
     */
    private String[] indexNames(Long envId, LocalDate from, LocalDate to) {
        List<String> names = new ArrayList<>();
        for (LocalDate d = from; !d.isAfter(to); d = d.plusDays(1)) {
            names.add(elasticsearchProperties.getAnalyticsEventsIndexPrefix() + "-" + envId + "-"
                    + DAY_INDEX.format(d));
        }
        return names.toArray(String[]::new);
    }

    /**
     * ES 文档转明细读模型。
     *
     * @param doc ES 事件文档
     * @return 明细读模型
     */
    private AnalyticsEventDetailView toView(AnalyticsEventDocument doc) {
        AnalyticsEventDetailView view = new AnalyticsEventDetailView();
        view.setEventId(doc.getEventId());
        view.setEventName(doc.getEventName());
        view.setEventTime(doc.getEventTime());
        view.setIngestTime(doc.getIngestTime());
        view.setAppId(doc.getAppId());
        view.setEnvId(doc.getEnvId());
        view.setUserId(doc.getUserId());
        view.setAnonymousId(doc.getAnonymousId());
        view.setSessionId(doc.getSessionId());
        view.setChannel(doc.getChannel());
        view.setOs(doc.getOs());
        view.setPlatform(doc.getPlatform());
        view.setAppVersion(doc.getAppVersion());
        view.setProps(doc.getProps());
        return view;
    }
}

