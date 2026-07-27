package com.omni.scaffolding.modules.analytics.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.scaffolding.config.OmniKafkaProperties;
import com.omni.scaffolding.infra.kafka.KafkaEventPublisher;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsNormalizedEvent;
import com.omni.scaffolding.modules.analytics.es.AnalyticsEsBulkWriter;
import com.omni.scaffolding.modules.analytics.service.AnalyticsMetricsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 埋点 Kafka 批量消费者。
 *
 * <p>消费标准化事件后写入热指标（Redis）与 ES bulk；解析或处理失败时投递 DLQ。
 * 需 {@code omni.kafka.enabled=true}。
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "omni.kafka", name = "enabled", havingValue = "true")
public class AnalyticsEventKafkaListener {

    private final ObjectMapper objectMapper;
    private final AnalyticsMetricsService metricsService;
    private final ObjectProvider<AnalyticsEsBulkWriter> esBulkWriter;
    private final ObjectProvider<KafkaEventPublisher> kafkaEventPublisher;
    private final OmniKafkaProperties kafkaProperties;

    /**
     * 批量消费埋点事件：记指标 + ES 索引；失败整批进 DLQ。
     *
     * @param payloads JSON 字符串列表（每条对应 {@link AnalyticsNormalizedEvent}）
     */
    @KafkaListener(
            topics = "${omni.kafka.analytics-topic}",
            groupId = "${spring.kafka.consumer.group-id:omni-scaffolding}-analytics",
            containerFactory = "analyticsKafkaListenerContainerFactory"
    )
    public void onBatch(List<String> payloads) {
        if (payloads == null || payloads.isEmpty()) {
            return;
        }
        List<AnalyticsNormalizedEvent> events = new ArrayList<>(payloads.size());
        for (String payload : payloads) {
            try {
                events.add(objectMapper.readValue(payload, AnalyticsNormalizedEvent.class));
            } catch (Exception ex) {
                log.warn("Skip invalid analytics payload: {}", ex.getMessage());
                publishDlq(payload, "parse_error");
            }
        }
        if (events.isEmpty()) {
            return;
        }
        try {
            for (AnalyticsNormalizedEvent event : events) {
                metricsService.record(event);
            }
            AnalyticsEsBulkWriter writer = esBulkWriter.getIfAvailable();
            if (writer != null) {
                writer.bulkIndex(events);
            } else {
                log.warn("ES writer unavailable, metrics recorded only, size={}", events.size());
            }
        } catch (Exception ex) {
            log.error("Analytics batch process failed, size={}, err={}", events.size(), ex.getMessage(), ex);
            for (AnalyticsNormalizedEvent event : events) {
                try {
                    publishDlq(objectMapper.writeValueAsString(event), "process_error");
                } catch (Exception ignore) {
                    // ignore
                }
            }
        }
    }

    /**
     * 将失败 payload 投递到死信队列。
     *
     * @param payload 原始 JSON
     * @param reason  失败原因码
     */
    private void publishDlq(String payload, String reason) {
        KafkaEventPublisher publisher = kafkaEventPublisher.getIfAvailable();
        if (publisher == null) {
            return;
        }
        try {
            publisher.publish(kafkaProperties.getAnalyticsDlqTopic(), reason, payload);
        } catch (Exception ex) {
            log.error("Publish DLQ failed: {}", ex.getMessage());
        }
    }
}
