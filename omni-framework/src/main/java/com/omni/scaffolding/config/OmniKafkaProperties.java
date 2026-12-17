package com.omni.scaffolding.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Kafka 开关与脚手架约定配置。
 *
 * <p>默认 {@code enabled=false}：不连接 Broker，也不加载监听器；
 * 需要时设 {@code omni.kafka.enabled=true} 并配置 {@code spring.kafka.bootstrap-servers}。
 */
@Component
@ConfigurationProperties(prefix = "omni.kafka")
public class OmniKafkaProperties {
    /**
     * 是否启用 Kafka。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.kafka.KafkaEnableEnvironmentPostProcessor}
     * 排除 {@code KafkaAutoConfiguration}，应用可无 Kafka 正常启动。
     */
    private boolean enabled = false;
    /**
     * 演示 Topic，示例生产者 / 消费者共用。
     */
    private String demoTopic = "omni.demo.events";
    /**
     * 是否由脚手架自动声明演示 Topic（{@link org.apache.kafka.clients.admin.NewTopic}）。
     * <p>外部集群无建 Topic 权限时设为 false。
     */
    private boolean autoCreateTopic = true;

    public OmniKafkaProperties() {
    }

    /**
     * 是否启用 Kafka。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.kafka.KafkaEnableEnvironmentPostProcessor}
     * 排除 {@code KafkaAutoConfiguration}，应用可无 Kafka 正常启动。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 演示 Topic，示例生产者 / 消费者共用。
     */
    public String getDemoTopic() {
        return this.demoTopic;
    }

    /**
     * 是否由脚手架自动声明演示 Topic（{@link org.apache.kafka.clients.admin.NewTopic}）。
     * <p>外部集群无建 Topic 权限时设为 false。
     */
    public boolean isAutoCreateTopic() {
        return this.autoCreateTopic;
    }

    /**
     * 是否启用 Kafka。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.kafka.KafkaEnableEnvironmentPostProcessor}
     * 排除 {@code KafkaAutoConfiguration}，应用可无 Kafka 正常启动。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 演示 Topic，示例生产者 / 消费者共用。
     */
    public void setDemoTopic(final String demoTopic) {
        this.demoTopic = demoTopic;
    }

    /**
     * 是否由脚手架自动声明演示 Topic（{@link org.apache.kafka.clients.admin.NewTopic}）。
     * <p>外部集群无建 Topic 权限时设为 false。
     */
    public void setAutoCreateTopic(final boolean autoCreateTopic) {
        this.autoCreateTopic = autoCreateTopic;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OmniKafkaProperties)) return false;
        final OmniKafkaProperties other = (OmniKafkaProperties) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        if (this.isAutoCreateTopic() != other.isAutoCreateTopic()) return false;
        final java.lang.Object this$demoTopic = this.getDemoTopic();
        final java.lang.Object other$demoTopic = other.getDemoTopic();
        if (this$demoTopic == null ? other$demoTopic != null : !this$demoTopic.equals(other$demoTopic)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OmniKafkaProperties;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        result = result * PRIME + (this.isAutoCreateTopic() ? 79 : 97);
        final java.lang.Object $demoTopic = this.getDemoTopic();
        result = result * PRIME + ($demoTopic == null ? 43 : $demoTopic.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OmniKafkaProperties(enabled=" + this.isEnabled() + ", demoTopic=" + this.getDemoTopic() + ", autoCreateTopic=" + this.isAutoCreateTopic() + ")";
    }
}
