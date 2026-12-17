package com.omni.scaffolding.modules.ops.dto;

/**
 * Redis Key 列表项。
 */
public class RedisKeyView {
    /**
     * Key 名称。
     */
    private String key;
    /**
     * 类型：string / hash / list / set / zset / none / unknown。
     */
    private String type;
    /**
     * TTL 秒：-1 永不过期，-2 不存在。
     */
    private Long ttlSeconds;

    /** 无参构造，供反序列化使用。 */
    public RedisKeyView() {
    }

    /**
     * Key 名称。
     */
    public String getKey() {
        return this.key;
    }

    /**
     * 类型：string / hash / list / set / zset / none / unknown。
     */
    public String getType() {
        return this.type;
    }

    /**
     * TTL 秒：-1 永不过期，-2 不存在。
     */
    public Long getTtlSeconds() {
        return this.ttlSeconds;
    }

    /**
     * Key 名称。
     */
    public void setKey(final String key) {
        this.key = key;
    }

    /**
     * 类型：string / hash / list / set / zset / none / unknown。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * TTL 秒：-1 永不过期，-2 不存在。
     */
    public void setTtlSeconds(final Long ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RedisKeyView)) return false;
        final RedisKeyView other = (RedisKeyView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$ttlSeconds = this.getTtlSeconds();
        final java.lang.Object other$ttlSeconds = other.getTtlSeconds();
        if (this$ttlSeconds == null ? other$ttlSeconds != null : !this$ttlSeconds.equals(other$ttlSeconds)) return false;
        final java.lang.Object this$key = this.getKey();
        final java.lang.Object other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RedisKeyView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $ttlSeconds = this.getTtlSeconds();
        result = result * PRIME + ($ttlSeconds == null ? 43 : $ttlSeconds.hashCode());
        final java.lang.Object $key = this.getKey();
        result = result * PRIME + ($key == null ? 43 : $key.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RedisKeyView(key=" + this.getKey() + ", type=" + this.getType() + ", ttlSeconds=" + this.getTtlSeconds() + ")";
    }
}
