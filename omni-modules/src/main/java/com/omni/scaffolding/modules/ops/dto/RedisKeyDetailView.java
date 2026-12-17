package com.omni.scaffolding.modules.ops.dto;

/**
 * Redis Key 详情（大 value 会截断）。
 */
public class RedisKeyDetailView {
    /**
     * Key 名称。
     */
    private String key;
    /**
     * 类型。
     */
    private String type;
    /**
     * TTL 秒。
     */
    private Long ttlSeconds;
    /**
     * 元素数量或字符串长度。
     */
    private Long size;
    /**
     * 字符串值，或结构化数据的 JSON 文本。
     */
    private String value;
    /**
     * 值是否被截断。
     */
    private boolean truncated;

    /** 无参构造，供反序列化使用。 */
    public RedisKeyDetailView() {
    }

    /**
     * Key 名称。
     */
    public String getKey() {
        return this.key;
    }

    /**
     * 类型。
     */
    public String getType() {
        return this.type;
    }

    /**
     * TTL 秒。
     */
    public Long getTtlSeconds() {
        return this.ttlSeconds;
    }

    /**
     * 元素数量或字符串长度。
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * 字符串值，或结构化数据的 JSON 文本。
     */
    public String getValue() {
        return this.value;
    }

    /**
     * 值是否被截断。
     */
    public boolean isTruncated() {
        return this.truncated;
    }

    /**
     * Key 名称。
     */
    public void setKey(final String key) {
        this.key = key;
    }

    /**
     * 类型。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * TTL 秒。
     */
    public void setTtlSeconds(final Long ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }

    /**
     * 元素数量或字符串长度。
     */
    public void setSize(final Long size) {
        this.size = size;
    }

    /**
     * 字符串值，或结构化数据的 JSON 文本。
     */
    public void setValue(final String value) {
        this.value = value;
    }

    /**
     * 值是否被截断。
     */
    public void setTruncated(final boolean truncated) {
        this.truncated = truncated;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RedisKeyDetailView)) return false;
        final RedisKeyDetailView other = (RedisKeyDetailView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isTruncated() != other.isTruncated()) return false;
        final java.lang.Object this$ttlSeconds = this.getTtlSeconds();
        final java.lang.Object other$ttlSeconds = other.getTtlSeconds();
        if (this$ttlSeconds == null ? other$ttlSeconds != null : !this$ttlSeconds.equals(other$ttlSeconds)) return false;
        final java.lang.Object this$size = this.getSize();
        final java.lang.Object other$size = other.getSize();
        if (this$size == null ? other$size != null : !this$size.equals(other$size)) return false;
        final java.lang.Object this$key = this.getKey();
        final java.lang.Object other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$value = this.getValue();
        final java.lang.Object other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RedisKeyDetailView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isTruncated() ? 79 : 97);
        final java.lang.Object $ttlSeconds = this.getTtlSeconds();
        result = result * PRIME + ($ttlSeconds == null ? 43 : $ttlSeconds.hashCode());
        final java.lang.Object $size = this.getSize();
        result = result * PRIME + ($size == null ? 43 : $size.hashCode());
        final java.lang.Object $key = this.getKey();
        result = result * PRIME + ($key == null ? 43 : $key.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $value = this.getValue();
        result = result * PRIME + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RedisKeyDetailView(key=" + this.getKey() + ", type=" + this.getType() + ", ttlSeconds=" + this.getTtlSeconds() + ", size=" + this.getSize() + ", value=" + this.getValue() + ", truncated=" + this.isTruncated() + ")";
    }
}
