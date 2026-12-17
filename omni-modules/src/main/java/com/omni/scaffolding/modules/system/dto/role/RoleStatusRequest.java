package com.omni.scaffolding.modules.system.dto.role;

import jakarta.validation.constraints.NotNull;

/**
 * 角色启用 / 停用请求。
 */
public class RoleStatusRequest {
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status;

    /** 无参构造，供反序列化使用。 */
    public RoleStatusRequest() {
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RoleStatusRequest)) return false;
        final RoleStatusRequest other = (RoleStatusRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RoleStatusRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RoleStatusRequest(status=" + this.getStatus() + ")";
    }
}
