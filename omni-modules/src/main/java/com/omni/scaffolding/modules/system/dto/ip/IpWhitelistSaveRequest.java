package com.omni.scaffolding.modules.system.dto.ip;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * IP 白名单新增 / 修改请求体。
 */
public class IpWhitelistSaveRequest {
    /**
     * IP 地址（IPv4 / IPv6），必填。
     */
    @NotBlank(message = "IP 不能为空")
    @Size(max = 64)
    private String ipAddr;
    /**
     * 备注，可空。
     */
    @Size(max = 255)
    private String remark;
    /**
     * 是否启用，默认启用。
     */
    @NotNull
    private Boolean status = true;

    /** 无参构造，供反序列化使用。 */
    public IpWhitelistSaveRequest() {
    }

    /**
     * IP 地址（IPv4 / IPv6），必填。
     */
    public String getIpAddr() {
        return this.ipAddr;
    }

    /**
     * 备注，可空。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 是否启用，默认启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * IP 地址（IPv4 / IPv6），必填。
     */
    public void setIpAddr(final String ipAddr) {
        this.ipAddr = ipAddr;
    }

    /**
     * 备注，可空。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 是否启用，默认启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof IpWhitelistSaveRequest)) return false;
        final IpWhitelistSaveRequest other = (IpWhitelistSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$ipAddr = this.getIpAddr();
        final java.lang.Object other$ipAddr = other.getIpAddr();
        if (this$ipAddr == null ? other$ipAddr != null : !this$ipAddr.equals(other$ipAddr)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof IpWhitelistSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $ipAddr = this.getIpAddr();
        result = result * PRIME + ($ipAddr == null ? 43 : $ipAddr.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "IpWhitelistSaveRequest(ipAddr=" + this.getIpAddr() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ")";
    }
}
