package com.omni.scaffolding.modules.system.dto.user;

import jakarta.validation.constraints.NotNull;

/**
 * 用户启用 / 停用请求。
 */
public class UserEnabledRequest {
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean enabled;

    /** 无参构造，供反序列化使用。 */
    public UserEnabledRequest() {
    }

    /**
     * 是否启用。
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * 是否启用。
     */
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof UserEnabledRequest)) return false;
        final UserEnabledRequest other = (UserEnabledRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$enabled = this.getEnabled();
        final java.lang.Object other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !this$enabled.equals(other$enabled)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof UserEnabledRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $enabled = this.getEnabled();
        result = result * PRIME + ($enabled == null ? 43 : $enabled.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "UserEnabledRequest(enabled=" + this.getEnabled() + ")";
    }
}
