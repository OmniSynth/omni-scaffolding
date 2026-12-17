package com.omni.scaffolding.modules.open.dto.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * 创建 / 修改开放 API 客户端请求。
 */
public class OpenClientSaveRequest {
    /**
     * 客户端名称。
     */
    @NotBlank(message = "客户端名称不能为空")
    @Size(max = 128, message = "客户端名称长度不能超过 128")
    private String name;
    /**
     * 日调用上限；{@code null}/≤0 表示不限制。
     */
    private Integer dailyLimit;
    /**
     * QPS；{@code null}/≤0 表示不限制。
     */
    private Integer qpsLimit;
    /**
     * 过期时间；空表示不过期。
     */
    private Instant expireAt;
    /**
     * 备注。
     */
    @Size(max = 255, message = "备注长度不能超过 255")
    private String remark;
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status;
    /**
     * IP 白名单；空表示不限制。
     */
    private List<String> ipList = new ArrayList<>();
    /**
     * 可访问的开放接口 ID 列表。
     */
    private List<Long> endpointIds = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public OpenClientSaveRequest() {
    }

    /**
     * 客户端名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 日调用上限；{@code null}/≤0 表示不限制。
     */
    public Integer getDailyLimit() {
        return this.dailyLimit;
    }

    /**
     * QPS；{@code null}/≤0 表示不限制。
     */
    public Integer getQpsLimit() {
        return this.qpsLimit;
    }

    /**
     * 过期时间；空表示不过期。
     */
    public Instant getExpireAt() {
        return this.expireAt;
    }

    /**
     * 备注。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * IP 白名单；空表示不限制。
     */
    public List<String> getIpList() {
        return this.ipList;
    }

    /**
     * 可访问的开放接口 ID 列表。
     */
    public List<Long> getEndpointIds() {
        return this.endpointIds;
    }

    /**
     * 客户端名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 日调用上限；{@code null}/≤0 表示不限制。
     */
    public void setDailyLimit(final Integer dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    /**
     * QPS；{@code null}/≤0 表示不限制。
     */
    public void setQpsLimit(final Integer qpsLimit) {
        this.qpsLimit = qpsLimit;
    }

    /**
     * 过期时间；空表示不过期。
     */
    public void setExpireAt(final Instant expireAt) {
        this.expireAt = expireAt;
    }

    /**
     * 备注。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * IP 白名单；空表示不限制。
     */
    public void setIpList(final List<String> ipList) {
        this.ipList = ipList;
    }

    /**
     * 可访问的开放接口 ID 列表。
     */
    public void setEndpointIds(final List<Long> endpointIds) {
        this.endpointIds = endpointIds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OpenClientSaveRequest)) return false;
        final OpenClientSaveRequest other = (OpenClientSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$dailyLimit = this.getDailyLimit();
        final java.lang.Object other$dailyLimit = other.getDailyLimit();
        if (this$dailyLimit == null ? other$dailyLimit != null : !this$dailyLimit.equals(other$dailyLimit)) return false;
        final java.lang.Object this$qpsLimit = this.getQpsLimit();
        final java.lang.Object other$qpsLimit = other.getQpsLimit();
        if (this$qpsLimit == null ? other$qpsLimit != null : !this$qpsLimit.equals(other$qpsLimit)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$expireAt = this.getExpireAt();
        final java.lang.Object other$expireAt = other.getExpireAt();
        if (this$expireAt == null ? other$expireAt != null : !this$expireAt.equals(other$expireAt)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        final java.lang.Object this$ipList = this.getIpList();
        final java.lang.Object other$ipList = other.getIpList();
        if (this$ipList == null ? other$ipList != null : !this$ipList.equals(other$ipList)) return false;
        final java.lang.Object this$endpointIds = this.getEndpointIds();
        final java.lang.Object other$endpointIds = other.getEndpointIds();
        if (this$endpointIds == null ? other$endpointIds != null : !this$endpointIds.equals(other$endpointIds)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OpenClientSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $dailyLimit = this.getDailyLimit();
        result = result * PRIME + ($dailyLimit == null ? 43 : $dailyLimit.hashCode());
        final java.lang.Object $qpsLimit = this.getQpsLimit();
        result = result * PRIME + ($qpsLimit == null ? 43 : $qpsLimit.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $expireAt = this.getExpireAt();
        result = result * PRIME + ($expireAt == null ? 43 : $expireAt.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        final java.lang.Object $ipList = this.getIpList();
        result = result * PRIME + ($ipList == null ? 43 : $ipList.hashCode());
        final java.lang.Object $endpointIds = this.getEndpointIds();
        result = result * PRIME + ($endpointIds == null ? 43 : $endpointIds.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OpenClientSaveRequest(name=" + this.getName() + ", dailyLimit=" + this.getDailyLimit() + ", qpsLimit=" + this.getQpsLimit() + ", expireAt=" + this.getExpireAt() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ", ipList=" + this.getIpList() + ", endpointIds=" + this.getEndpointIds() + ")";
    }
}
