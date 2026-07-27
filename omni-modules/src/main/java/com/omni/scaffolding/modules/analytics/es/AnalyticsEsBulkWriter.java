package com.omni.scaffolding.modules.analytics.es;

import com.omni.scaffolding.config.OmniElasticsearchProperties;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsNormalizedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.data.elasticsearch.core.document.Document;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.IndexQuery;
import org.springframework.data.elasticsearch.core.query.IndexQueryBuilder;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 埋点事件 ES bulk 写入器。
 *
 * <p>按环境与日期分索引，自动建索引与 mapping；需 {@code omni.elasticsearch.enabled=true}。
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "omni.elasticsearch", name = "enabled", havingValue = "true")
public class AnalyticsEsBulkWriter {

    private static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");
    private static final DateTimeFormatter DAY_INDEX = DateTimeFormatter.ofPattern("yyyy.MM.dd");

    private final ElasticsearchOperations elasticsearchOperations;
    private final OmniElasticsearchProperties elasticsearchProperties;

    /**
     * 批量写入事件；按目标索引分组后 bulk。
     *
     * @param events 标准化事件列表
     */
    public void bulkIndex(List<AnalyticsNormalizedEvent> events) {
        if (events == null || events.isEmpty()) {
            return;
        }
        Map<String, List<IndexQuery>> byIndex = new LinkedHashMap<>();
        for (AnalyticsNormalizedEvent event : events) {
            String index = indexName(event);
            ensureIndex(index);
            AnalyticsEventDocument doc = toDocument(event);
            IndexQuery query = new IndexQueryBuilder()
                    .withId(doc.getId())
                    .withObject(doc)
                    .build();
            byIndex.computeIfAbsent(index, k -> new ArrayList<>()).add(query);
        }
        for (Map.Entry<String, List<IndexQuery>> entry : byIndex.entrySet()) {
            elasticsearchOperations.bulkIndex(entry.getValue(), IndexCoordinates.of(entry.getKey()));
            log.debug("ES bulk index={}, size={}", entry.getKey(), entry.getValue().size());
        }
    }

    /**
     * 计算事件目标索引名：{@code {prefix}-{envId}-{yyyy.MM.dd}}。
     *
     * @param event 标准化事件
     * @return 索引名
     */
    public String indexName(AnalyticsNormalizedEvent event) {
        String day = DAY_INDEX.format(event.getEventTime().atZone(ZONE));
        return elasticsearchProperties.getAnalyticsEventsIndexPrefix() + "-" + event.getEnvId() + "-" + day;
    }

    /**
     * 索引不存在时创建并应用 {@link AnalyticsEventDocument} mapping。
     *
     * @param index 索引名
     */
    private void ensureIndex(String index) {
        IndexCoordinates coordinates = IndexCoordinates.of(index);
        IndexOperations ops = elasticsearchOperations.indexOps(coordinates);
        if (!ops.exists()) {
            ops.create();
            Document mapping = ops.createMapping(AnalyticsEventDocument.class);
            ops.putMapping(mapping);
            log.info("Analytics ES index created: {}", index);
        }
    }

    /**
     * 标准化事件转 ES 文档。
     *
     * @param event 标准化事件
     * @return ES 文档
     */
    private AnalyticsEventDocument toDocument(AnalyticsNormalizedEvent event) {
        AnalyticsEventDocument doc = new AnalyticsEventDocument();
        doc.setId(event.getEnvId() + "_" + event.getEventId());
        doc.setEventId(event.getEventId());
        doc.setEventName(event.getEventName());
        doc.setEventTime(event.getEventTime());
        doc.setIngestTime(event.getIngestTime());
        doc.setAppId(event.getAppId());
        doc.setEnvId(event.getEnvId());
        doc.setClientId(event.getClientId());
        doc.setUserId(event.getUserId());
        doc.setAnonymousId(event.getAnonymousId());
        doc.setSessionId(event.getSessionId());
        doc.setChannel(event.getChannel());
        doc.setOs(event.getOs());
        doc.setDeviceModel(event.getDeviceModel());
        doc.setDeviceBrand(event.getDeviceBrand());
        doc.setAppVersion(event.getAppVersion());
        doc.setPlatform(event.getPlatform());
        doc.setIp(event.getIp());
        doc.setUa(event.getUa());
        doc.setProps(event.getProps());
        return doc;
    }
}
