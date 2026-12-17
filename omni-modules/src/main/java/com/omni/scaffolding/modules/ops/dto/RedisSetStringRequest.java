package com.omni.scaffolding.modules.ops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 写入 / 覆盖 String 类型 Key。
 */
public class RedisSetStringRequest {
    /**
     * Key 名称，必填。
     */
    @NotBlank(message = "Key 不能为空")
    @Size(max = 512, message = "Key 长度不能超过 512")
    private String key;
    /**
     * 值，必填。
     */
    @NotBlank(message = "值不能为空")
    @Size(max = 4000, message = "值长度不能超过 4000")
    private String value;
    /**
     * 过期秒数；空或 &lt;=0 表示不过期。
     */
    private Long ttlSeconds;

    /** 无参构造，供反序列化使用。 */
    public RedisSetStringRequest() {
    }

    /**
     * Key 名称，必填。
     */
    public String getKey() {
        return this.key;
    }

    /**
     * 值，必填。
     */
    public String getValue() {
        return this.value;
    }

    /**
     * 过期秒数；空或 &lt;=0 表示不过期。
     */
    public Long getTtlSeconds() {
        return this.ttlSeconds;
    }

    /**
     * Key 名称，必填。
     */
    public void setKey(final String key) {
        this.key = key;
    }

    /**
     * 值，必填。
     */
    public void setValue(final String value) {
        this.value = value;
    }

    /**
     * 过期秒数；空或 &lt;=0 表示不过期。
     */
    public void setTtlSeconds(final Long ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RedisSetStringRequest)) return false;
        final RedisSetStringRequest other = (RedisSetStringRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$ttlSeconds = this.getTtlSeconds();
        final java.lang.Object other$ttlSeconds = other.getTtlSeconds();
        if (this$ttlSeconds == null ? other$ttlSeconds != null : !this$ttlSeconds.equals(other$ttlSeconds)) return false;
        final java.lang.Object this$key = this.getKey();
        final java.lang.Object other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
        final java.lang.Object this$value = this.getValue();
        final java.lang.Object other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RedisSetStringRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $ttlSeconds = this.getTtlSeconds();
        result = result * PRIME + ($ttlSeconds == null ? 43 : $ttlSeconds.hashCode());
        final java.lang.Object $key = this.getKey();
        result = result * PRIME + ($key == null ? 43 : $key.hashCode());
        final java.lang.Object $value = this.getValue();
        result = result * PRIME + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RedisSetStringRequest(key=" + this.getKey() + ", value=" + this.getValue() + ", ttlSeconds=" + this.getTtlSeconds() + ")";
    }
}
