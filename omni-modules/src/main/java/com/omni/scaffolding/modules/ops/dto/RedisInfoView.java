package com.omni.scaffolding.modules.ops.dto;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Redis 运行概览。
 */
public class RedisInfoView {
    /**
     * Redis 版本。
     */
    private String redisVersion;
    /**
     * 运行模式（standalone / cluster 等）。
     */
    private String mode;
    /**
     * 操作系统。
     */
    private String os;
    /**
     * 运行时长（秒）。
     */
    private Long uptimeInSeconds;
    /**
     * 已连接客户端数。
     */
    private Long connectedClients;
    /**
     * 已用内存（字节）。
     */
    private Long usedMemory;
    /**
     * 已用内存（人类可读）。
     */
    private String usedMemoryHuman;
    /**
     * 最大内存限制（字节）。
     */
    private Long maxMemory;
    /**
     * 最大内存限制（人类可读）。
     */
    private String maxMemoryHuman;
    /**
     * 当前库 Key 总数。
     */
    private Long totalKeys;
    /**
     * 瞬时 OPS。
     */
    private Long instantaneousOpsPerSec;
    /**
     * 角色（master / slave）。
     */
    private String role;
    /**
     * 额外关键指标，便于排查。
     */
    private Map<String, String> extras = new LinkedHashMap<>();

    /** 无参构造，供反序列化使用。 */
    public RedisInfoView() {
    }

    /**
     * Redis 版本。
     */
    public String getRedisVersion() {
        return this.redisVersion;
    }

    /**
     * 运行模式（standalone / cluster 等）。
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * 操作系统。
     */
    public String getOs() {
        return this.os;
    }

    /**
     * 运行时长（秒）。
     */
    public Long getUptimeInSeconds() {
        return this.uptimeInSeconds;
    }

    /**
     * 已连接客户端数。
     */
    public Long getConnectedClients() {
        return this.connectedClients;
    }

    /**
     * 已用内存（字节）。
     */
    public Long getUsedMemory() {
        return this.usedMemory;
    }

    /**
     * 已用内存（人类可读）。
     */
    public String getUsedMemoryHuman() {
        return this.usedMemoryHuman;
    }

    /**
     * 最大内存限制（字节）。
     */
    public Long getMaxMemory() {
        return this.maxMemory;
    }

    /**
     * 最大内存限制（人类可读）。
     */
    public String getMaxMemoryHuman() {
        return this.maxMemoryHuman;
    }

    /**
     * 当前库 Key 总数。
     */
    public Long getTotalKeys() {
        return this.totalKeys;
    }

    /**
     * 瞬时 OPS。
     */
    public Long getInstantaneousOpsPerSec() {
        return this.instantaneousOpsPerSec;
    }

    /**
     * 角色（master / slave）。
     */
    public String getRole() {
        return this.role;
    }

    /**
     * 额外关键指标，便于排查。
     */
    public Map<String, String> getExtras() {
        return this.extras;
    }

    /**
     * Redis 版本。
     */
    public void setRedisVersion(final String redisVersion) {
        this.redisVersion = redisVersion;
    }

    /**
     * 运行模式（standalone / cluster 等）。
     */
    public void setMode(final String mode) {
        this.mode = mode;
    }

    /**
     * 操作系统。
     */
    public void setOs(final String os) {
        this.os = os;
    }

    /**
     * 运行时长（秒）。
     */
    public void setUptimeInSeconds(final Long uptimeInSeconds) {
        this.uptimeInSeconds = uptimeInSeconds;
    }

    /**
     * 已连接客户端数。
     */
    public void setConnectedClients(final Long connectedClients) {
        this.connectedClients = connectedClients;
    }

    /**
     * 已用内存（字节）。
     */
    public void setUsedMemory(final Long usedMemory) {
        this.usedMemory = usedMemory;
    }

    /**
     * 已用内存（人类可读）。
     */
    public void setUsedMemoryHuman(final String usedMemoryHuman) {
        this.usedMemoryHuman = usedMemoryHuman;
    }

    /**
     * 最大内存限制（字节）。
     */
    public void setMaxMemory(final Long maxMemory) {
        this.maxMemory = maxMemory;
    }

    /**
     * 最大内存限制（人类可读）。
     */
    public void setMaxMemoryHuman(final String maxMemoryHuman) {
        this.maxMemoryHuman = maxMemoryHuman;
    }

    /**
     * 当前库 Key 总数。
     */
    public void setTotalKeys(final Long totalKeys) {
        this.totalKeys = totalKeys;
    }

    /**
     * 瞬时 OPS。
     */
    public void setInstantaneousOpsPerSec(final Long instantaneousOpsPerSec) {
        this.instantaneousOpsPerSec = instantaneousOpsPerSec;
    }

    /**
     * 角色（master / slave）。
     */
    public void setRole(final String role) {
        this.role = role;
    }

    /**
     * 额外关键指标，便于排查。
     */
    public void setExtras(final Map<String, String> extras) {
        this.extras = extras;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RedisInfoView)) return false;
        final RedisInfoView other = (RedisInfoView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$uptimeInSeconds = this.getUptimeInSeconds();
        final java.lang.Object other$uptimeInSeconds = other.getUptimeInSeconds();
        if (this$uptimeInSeconds == null ? other$uptimeInSeconds != null : !this$uptimeInSeconds.equals(other$uptimeInSeconds)) return false;
        final java.lang.Object this$connectedClients = this.getConnectedClients();
        final java.lang.Object other$connectedClients = other.getConnectedClients();
        if (this$connectedClients == null ? other$connectedClients != null : !this$connectedClients.equals(other$connectedClients)) return false;
        final java.lang.Object this$usedMemory = this.getUsedMemory();
        final java.lang.Object other$usedMemory = other.getUsedMemory();
        if (this$usedMemory == null ? other$usedMemory != null : !this$usedMemory.equals(other$usedMemory)) return false;
        final java.lang.Object this$maxMemory = this.getMaxMemory();
        final java.lang.Object other$maxMemory = other.getMaxMemory();
        if (this$maxMemory == null ? other$maxMemory != null : !this$maxMemory.equals(other$maxMemory)) return false;
        final java.lang.Object this$totalKeys = this.getTotalKeys();
        final java.lang.Object other$totalKeys = other.getTotalKeys();
        if (this$totalKeys == null ? other$totalKeys != null : !this$totalKeys.equals(other$totalKeys)) return false;
        final java.lang.Object this$instantaneousOpsPerSec = this.getInstantaneousOpsPerSec();
        final java.lang.Object other$instantaneousOpsPerSec = other.getInstantaneousOpsPerSec();
        if (this$instantaneousOpsPerSec == null ? other$instantaneousOpsPerSec != null : !this$instantaneousOpsPerSec.equals(other$instantaneousOpsPerSec)) return false;
        final java.lang.Object this$redisVersion = this.getRedisVersion();
        final java.lang.Object other$redisVersion = other.getRedisVersion();
        if (this$redisVersion == null ? other$redisVersion != null : !this$redisVersion.equals(other$redisVersion)) return false;
        final java.lang.Object this$mode = this.getMode();
        final java.lang.Object other$mode = other.getMode();
        if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) return false;
        final java.lang.Object this$os = this.getOs();
        final java.lang.Object other$os = other.getOs();
        if (this$os == null ? other$os != null : !this$os.equals(other$os)) return false;
        final java.lang.Object this$usedMemoryHuman = this.getUsedMemoryHuman();
        final java.lang.Object other$usedMemoryHuman = other.getUsedMemoryHuman();
        if (this$usedMemoryHuman == null ? other$usedMemoryHuman != null : !this$usedMemoryHuman.equals(other$usedMemoryHuman)) return false;
        final java.lang.Object this$maxMemoryHuman = this.getMaxMemoryHuman();
        final java.lang.Object other$maxMemoryHuman = other.getMaxMemoryHuman();
        if (this$maxMemoryHuman == null ? other$maxMemoryHuman != null : !this$maxMemoryHuman.equals(other$maxMemoryHuman)) return false;
        final java.lang.Object this$role = this.getRole();
        final java.lang.Object other$role = other.getRole();
        if (this$role == null ? other$role != null : !this$role.equals(other$role)) return false;
        final java.lang.Object this$extras = this.getExtras();
        final java.lang.Object other$extras = other.getExtras();
        if (this$extras == null ? other$extras != null : !this$extras.equals(other$extras)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RedisInfoView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $uptimeInSeconds = this.getUptimeInSeconds();
        result = result * PRIME + ($uptimeInSeconds == null ? 43 : $uptimeInSeconds.hashCode());
        final java.lang.Object $connectedClients = this.getConnectedClients();
        result = result * PRIME + ($connectedClients == null ? 43 : $connectedClients.hashCode());
        final java.lang.Object $usedMemory = this.getUsedMemory();
        result = result * PRIME + ($usedMemory == null ? 43 : $usedMemory.hashCode());
        final java.lang.Object $maxMemory = this.getMaxMemory();
        result = result * PRIME + ($maxMemory == null ? 43 : $maxMemory.hashCode());
        final java.lang.Object $totalKeys = this.getTotalKeys();
        result = result * PRIME + ($totalKeys == null ? 43 : $totalKeys.hashCode());
        final java.lang.Object $instantaneousOpsPerSec = this.getInstantaneousOpsPerSec();
        result = result * PRIME + ($instantaneousOpsPerSec == null ? 43 : $instantaneousOpsPerSec.hashCode());
        final java.lang.Object $redisVersion = this.getRedisVersion();
        result = result * PRIME + ($redisVersion == null ? 43 : $redisVersion.hashCode());
        final java.lang.Object $mode = this.getMode();
        result = result * PRIME + ($mode == null ? 43 : $mode.hashCode());
        final java.lang.Object $os = this.getOs();
        result = result * PRIME + ($os == null ? 43 : $os.hashCode());
        final java.lang.Object $usedMemoryHuman = this.getUsedMemoryHuman();
        result = result * PRIME + ($usedMemoryHuman == null ? 43 : $usedMemoryHuman.hashCode());
        final java.lang.Object $maxMemoryHuman = this.getMaxMemoryHuman();
        result = result * PRIME + ($maxMemoryHuman == null ? 43 : $maxMemoryHuman.hashCode());
        final java.lang.Object $role = this.getRole();
        result = result * PRIME + ($role == null ? 43 : $role.hashCode());
        final java.lang.Object $extras = this.getExtras();
        result = result * PRIME + ($extras == null ? 43 : $extras.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RedisInfoView(redisVersion=" + this.getRedisVersion() + ", mode=" + this.getMode() + ", os=" + this.getOs() + ", uptimeInSeconds=" + this.getUptimeInSeconds() + ", connectedClients=" + this.getConnectedClients() + ", usedMemory=" + this.getUsedMemory() + ", usedMemoryHuman=" + this.getUsedMemoryHuman() + ", maxMemory=" + this.getMaxMemory() + ", maxMemoryHuman=" + this.getMaxMemoryHuman() + ", totalKeys=" + this.getTotalKeys() + ", instantaneousOpsPerSec=" + this.getInstantaneousOpsPerSec() + ", role=" + this.getRole() + ", extras=" + this.getExtras() + ")";
    }
}
