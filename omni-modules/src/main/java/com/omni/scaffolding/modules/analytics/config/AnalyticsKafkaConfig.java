package com.omni.scaffolding.modules.analytics.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;

/**
 * 埋点专用 Kafka Listener 配置。
 *
 * <p>注册批量消费工厂 {@code analyticsKafkaListenerContainerFactory}，
 * 不影响 demo 模块的单条监听。
 */
@Configuration
@ConditionalOnProperty(prefix = "omni.kafka", name = "enabled", havingValue = "true")
public class AnalyticsKafkaConfig {

    /**
     * 埋点批量 Listener 容器工厂（并发 3，batch 模式）。
     *
     * @param consumerFactory Spring Kafka 消费者工厂
     * @return 批量 Listener 工厂
     */
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> analyticsKafkaListenerContainerFactory(
            ConsumerFactory<String, String> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setBatchListener(true);
        factory.setConcurrency(3);
        return factory;
    }
}
