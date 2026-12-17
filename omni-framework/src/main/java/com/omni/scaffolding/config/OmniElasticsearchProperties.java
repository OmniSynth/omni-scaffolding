package com.omni.scaffolding.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Elasticsearch 开关与脚手架约定配置。
 *
 * <p>默认 {@code enabled=false}：不连接 ES，也不加载检索 Bean；
 * 需要时设 {@code omni.elasticsearch.enabled=true} 并配置 {@code spring.elasticsearch.uris}。
 */
@Component
@ConfigurationProperties(prefix = "omni.elasticsearch")
public class OmniElasticsearchProperties {
    /**
     * 是否启用 Elasticsearch。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.elasticsearch.ElasticsearchEnableEnvironmentPostProcessor}
     * 排除 ES / Spring Data Elasticsearch 自动配置，应用可无 ES 正常启动。
     */
    private boolean enabled = false;
    /**
     * 演示商品索引名（需与 {@code DemoProductDocument} 的 {@code @Document} 一致）。
     */
    private String productIndex = "omni_demo_product";

    public OmniElasticsearchProperties() {
    }

    /**
     * 是否启用 Elasticsearch。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.elasticsearch.ElasticsearchEnableEnvironmentPostProcessor}
     * 排除 ES / Spring Data Elasticsearch 自动配置，应用可无 ES 正常启动。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 演示商品索引名（需与 {@code DemoProductDocument} 的 {@code @Document} 一致）。
     */
    public String getProductIndex() {
        return this.productIndex;
    }

    /**
     * 是否启用 Elasticsearch。
     * <p>false（默认）时由 {@link com.omni.scaffolding.config.elasticsearch.ElasticsearchEnableEnvironmentPostProcessor}
     * 排除 ES / Spring Data Elasticsearch 自动配置，应用可无 ES 正常启动。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 演示商品索引名（需与 {@code DemoProductDocument} 的 {@code @Document} 一致）。
     */
    public void setProductIndex(final String productIndex) {
        this.productIndex = productIndex;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OmniElasticsearchProperties)) return false;
        final OmniElasticsearchProperties other = (OmniElasticsearchProperties) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        final java.lang.Object this$productIndex = this.getProductIndex();
        final java.lang.Object other$productIndex = other.getProductIndex();
        if (this$productIndex == null ? other$productIndex != null : !this$productIndex.equals(other$productIndex)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OmniElasticsearchProperties;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        final java.lang.Object $productIndex = this.getProductIndex();
        result = result * PRIME + ($productIndex == null ? 43 : $productIndex.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OmniElasticsearchProperties(enabled=" + this.isEnabled() + ", productIndex=" + this.getProductIndex() + ")";
    }
}
