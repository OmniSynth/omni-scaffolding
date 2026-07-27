package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.cache.RedisKeys;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.config.OmniElasticsearchProperties;
import com.omni.scaffolding.config.OmniKafkaProperties;
import com.omni.scaffolding.infra.kafka.KafkaEventPublisher;
import com.omni.scaffolding.infra.redis.RedisService;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsNormalizedEvent;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsTrackAcceptedView;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsTrackEventRequest;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsTrackRequest;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsAppEnv;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;

/**
 * 开放埋点接入服务。
 *
 * <p>校验管道开关 → 解析环境 → Redis 幂等 → 归一化 → 入 Kafka。
 * 要求 {@code omni.kafka.enabled} 与 {@code omni.elasticsearch.enabled} 均为 true。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsIngestService {

    private static final Duration DEDUP_TTL = Duration.ofHours(48);

    private final AnalyticsEnvService envService;
    private final RedisService redisService;
    private final OmniKafkaProperties kafkaProperties;
    private final OmniElasticsearchProperties elasticsearchProperties;
    private final ObjectProvider<KafkaEventPublisher> kafkaEventPublisher;

    /**
     * 受理批量埋点；按 eventId 去重，重复计入 skipped。
     *
     * @param openClientId 开放客户端主键（用于解析环境）
     * @param request      批量上报请求
     * @return 受理摘要（环境、accepted、skipped）
     */
    public AnalyticsTrackAcceptedView track(Long openClientId, AnalyticsTrackRequest request) {
        ensurePipelineEnabled();
        AnalyticsAppEnv env = envService.resolveEnvByClientId(openClientId);
        KafkaEventPublisher publisher = kafkaEventPublisher.getIfAvailable();
        if (publisher == null) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "Kafka 未就绪");
        }

        Instant now = Instant.now();
        int accepted = 0;
        int skipped = 0;
        for (AnalyticsTrackEventRequest item : request.getEvents()) {
            if (!StringUtils.hasText(item.getUserId()) && !StringUtils.hasText(item.getAnonymousId())) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "userId 与 anonymousId 至少填一个");
            }
            String dedupKey = RedisKeys.analyticsDedup(env.getId(), item.getEventId().trim());
            if (!redisService.setIfAbsent(dedupKey, "1", DEDUP_TTL)) {
                skipped++;
                continue;
            }
            AnalyticsNormalizedEvent event = normalize(env, openClientId, item, now);
            String partitionKey = env.getId() + ":" + firstNonBlank(event.getUserId(), event.getAnonymousId(), event.getEventId());
            publisher.publish(kafkaProperties.getAnalyticsTopic(), partitionKey, event);
            accepted++;
        }
        return new AnalyticsTrackAcceptedView(env.getId(), env.getAppId(), accepted, skipped);
    }

    /**
     * 校验 Kafka 与 ES 均已开启。
     */
    private void ensurePipelineEnabled() {
        if (!kafkaProperties.isEnabled()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "埋点管道未开启：请设置 omni.kafka.enabled=true");
        }
        if (!elasticsearchProperties.isEnabled()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "埋点管道未开启：请设置 omni.elasticsearch.enabled=true");
        }
    }

    /**
     * 将客户端上报事件归一化为内部消息体。
     *
     * @param env        埋点环境
     * @param clientId   开放客户端主键
     * @param item       单条上报事件
     * @param ingestTime 受理时间
     * @return 归一化事件
     */
    private AnalyticsNormalizedEvent normalize(AnalyticsAppEnv env, Long clientId,
                                               AnalyticsTrackEventRequest item, Instant ingestTime) {
        AnalyticsNormalizedEvent event = new AnalyticsNormalizedEvent();
        event.setEventId(item.getEventId().trim());
        event.setEventName(item.getEventName().trim());
        Instant eventTime = item.getEventTime() == null
                ? ingestTime
                : Instant.ofEpochMilli(item.getEventTime());
        event.setEventTime(eventTime);
        event.setIngestTime(ingestTime);
        event.setAppId(env.getAppId());
        event.setEnvId(env.getId());
        event.setClientId(clientId);
        event.setUserId(trimToNull(item.getUserId()));
        event.setAnonymousId(trimToNull(item.getAnonymousId()));
        event.setSessionId(trimToNull(item.getSessionId()));
        event.setChannel(trimToNull(item.getChannel()));
        if (item.getDevice() != null) {
            event.setOs(trimToNull(item.getDevice().getOs()));
            event.setDeviceModel(trimToNull(item.getDevice().getModel()));
            event.setDeviceBrand(trimToNull(item.getDevice().getBrand()));
        }
        if (item.getApp() != null) {
            event.setAppVersion(trimToNull(item.getApp().getVersion()));
            event.setPlatform(trimToNull(item.getApp().getPlatform()));
        }
        if (item.getContext() != null) {
            event.setIp(trimToNull(item.getContext().getIp()));
            event.setUa(trimToNull(item.getContext().getUa()));
        }
        event.setProps(item.getProps() == null ? new HashMap<>() : item.getProps());
        return event;
    }

    /**
     * 去空白后为空则返回 null。
     *
     * @param value 原始字符串
     * @return 去空白后的值或 null
     */
    private static String trimToNull(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        return value.trim();
    }

    /**
     * 返回第一个非空字符串；均空则 {@code unknown}（用作 Kafka 分区键兜底）。
     *
     * @param values 候选值
     * @return 第一个非空值
     */
    private static String firstNonBlank(String... values) {
        for (String value : values) {
            if (StringUtils.hasText(value)) {
                return value;
            }
        }
        return "unknown";
    }
}

