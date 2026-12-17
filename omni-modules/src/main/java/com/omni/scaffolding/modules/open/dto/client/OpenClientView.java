package com.omni.scaffolding.modules.open.dto.client;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * 开放 API 客户端读模型（不含明文密钥）。
 */
public class OpenClientView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 客户端名称。
     */
    private String name;
    /**
     * 公开 AccessKey（可展示）。
     */
    private String accessKey;
    /**
     * 日调用上限；空表示不限。
     */
    private Integer dailyLimit;
    /**
     * QPS 上限；空表示不限。
     */
    private Integer qpsLimit;
    /**
     * 过期时间；空表示不过期。
     */
    private Instant expireAt;
    /**
     * 备注。
     */
    private String remark;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * IP 白名单；空列表表示不限制 IP。
     */
    private List<String> ipList = new ArrayList<>();
    /**
     * 已绑定的开放接口 ID 列表。
     */
    private List<Long> endpointIds = new ArrayList<>();
    /**
     * 当日已调用次数（来自 Redis）。
     */
    private Long todayUsed;

    /** 无参构造，供反序列化使用。 */
    public OpenClientView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 客户端名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 公开 AccessKey（可展示）。
     */
    public String getAccessKey() {
        return this.accessKey;
    }

    /**
     * 日调用上限；空表示不限。
     */
    public Integer getDailyLimit() {
        return this.dailyLimit;
    }

    /**
     * QPS 上限；空表示不限。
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
     * IP 白名单；空列表表示不限制 IP。
     */
    public List<String> getIpList() {
        return this.ipList;
    }

    /**
     * 已绑定的开放接口 ID 列表。
     */
    public List<Long> getEndpointIds() {
        return this.endpointIds;
    }

    /**
     * 当日已调用次数（来自 Redis）。
     */
    public Long getTodayUsed() {
        return this.todayUsed;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 客户端名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 公开 AccessKey（可展示）。
     */
    public void setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
    }

    /**
     * 日调用上限；空表示不限。
     */
    public void setDailyLimit(final Integer dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    /**
     * QPS 上限；空表示不限。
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
     * IP 白名单；空列表表示不限制 IP。
     */
    public void setIpList(final List<String> ipList) {
        this.ipList = ipList;
    }

    /**
     * 已绑定的开放接口 ID 列表。
     */
    public void setEndpointIds(final List<Long> endpointIds) {
        this.endpointIds = endpointIds;
    }

    /**
     * 当日已调用次数（来自 Redis）。
     */
    public void setTodayUsed(final Long todayUsed) {
        this.todayUsed = todayUsed;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OpenClientView)) return false;
        final OpenClientView other = (OpenClientView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$dailyLimit = this.getDailyLimit();
        final java.lang.Object other$dailyLimit = other.getDailyLimit();
        if (this$dailyLimit == null ? other$dailyLimit != null : !this$dailyLimit.equals(other$dailyLimit)) return false;
        final java.lang.Object this$qpsLimit = this.getQpsLimit();
        final java.lang.Object other$qpsLimit = other.getQpsLimit();
        if (this$qpsLimit == null ? other$qpsLimit != null : !this$qpsLimit.equals(other$qpsLimit)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$todayUsed = this.getTodayUsed();
        final java.lang.Object other$todayUsed = other.getTodayUsed();
        if (this$todayUsed == null ? other$todayUsed != null : !this$todayUsed.equals(other$todayUsed)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$accessKey = this.getAccessKey();
        final java.lang.Object other$accessKey = other.getAccessKey();
        if (this$accessKey == null ? other$accessKey != null : !this$accessKey.equals(other$accessKey)) return false;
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
        return other instanceof OpenClientView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $dailyLimit = this.getDailyLimit();
        result = result * PRIME + ($dailyLimit == null ? 43 : $dailyLimit.hashCode());
        final java.lang.Object $qpsLimit = this.getQpsLimit();
        result = result * PRIME + ($qpsLimit == null ? 43 : $qpsLimit.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $todayUsed = this.getTodayUsed();
        result = result * PRIME + ($todayUsed == null ? 43 : $todayUsed.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $accessKey = this.getAccessKey();
        result = result * PRIME + ($accessKey == null ? 43 : $accessKey.hashCode());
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
        return "OpenClientView(id=" + this.getId() + ", name=" + this.getName() + ", accessKey=" + this.getAccessKey() + ", dailyLimit=" + this.getDailyLimit() + ", qpsLimit=" + this.getQpsLimit() + ", expireAt=" + this.getExpireAt() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ", ipList=" + this.getIpList() + ", endpointIds=" + this.getEndpointIds() + ", todayUsed=" + this.getTodayUsed() + ")";
    }
}
