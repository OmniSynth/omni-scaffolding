package com.omni.scaffolding.modules.ops.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * 批量删除 Key。
 */
public class RedisDeleteKeysRequest {
    /**
     * 待删除 Key 列表，必填。
     */
    @NotEmpty(message = "keys 不能为空")
    @Size(max = 100, message = "单次最多删除 100 个 Key")
    private List<@Size(max = 512, message = "Key 长度不能超过 512") String> keys;

    /** 无参构造，供反序列化使用。 */
    public RedisDeleteKeysRequest() {
    }

    /**
     * 待删除 Key 列表，必填。
     */
    public List<@Size(max = 512, message = "Key 长度不能超过 512") String> getKeys() {
        return this.keys;
    }

    /**
     * 待删除 Key 列表，必填。
     */
    public void setKeys(final List<@Size(max = 512, message = "Key 长度不能超过 512") String> keys) {
        this.keys = keys;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RedisDeleteKeysRequest)) return false;
        final RedisDeleteKeysRequest other = (RedisDeleteKeysRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$keys = this.getKeys();
        final java.lang.Object other$keys = other.getKeys();
        if (this$keys == null ? other$keys != null : !this$keys.equals(other$keys)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RedisDeleteKeysRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $keys = this.getKeys();
        result = result * PRIME + ($keys == null ? 43 : $keys.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RedisDeleteKeysRequest(keys=" + this.getKeys() + ")";
    }
}
