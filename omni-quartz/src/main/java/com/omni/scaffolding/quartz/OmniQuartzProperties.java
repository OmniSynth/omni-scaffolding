package com.omni.scaffolding.quartz;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Quartz 开关与演示任务配置。
 *
 * <p>默认 {@code enabled=true}（集群 JDBC 模式）；不需要定时任务时设为 {@code false}。
 */
@Component
@ConfigurationProperties(prefix = "omni.quartz")
public class OmniQuartzProperties {
    /**
     * 是否启用 Quartz。
     * <p>false 时由 {@link QuartzEnableEnvironmentPostProcessor} 排除自动配置。
     */
    private boolean enabled = true;
    /**
     * 是否注册脚手架演示心跳任务。
     */
    private boolean demoJobEnabled = true;
    /**
     * 演示任务 Cron（默认每分钟整点）。
     */
    private String demoCron = "0 * * * * ?";

    public OmniQuartzProperties() {
    }

    /**
     * 是否启用 Quartz。
     * <p>false 时由 {@link QuartzEnableEnvironmentPostProcessor} 排除自动配置。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 是否注册脚手架演示心跳任务。
     */
    public boolean isDemoJobEnabled() {
        return this.demoJobEnabled;
    }

    /**
     * 演示任务 Cron（默认每分钟整点）。
     */
    public String getDemoCron() {
        return this.demoCron;
    }

    /**
     * 是否启用 Quartz。
     * <p>false 时由 {@link QuartzEnableEnvironmentPostProcessor} 排除自动配置。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 是否注册脚手架演示心跳任务。
     */
    public void setDemoJobEnabled(final boolean demoJobEnabled) {
        this.demoJobEnabled = demoJobEnabled;
    }

    /**
     * 演示任务 Cron（默认每分钟整点）。
     */
    public void setDemoCron(final String demoCron) {
        this.demoCron = demoCron;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OmniQuartzProperties)) return false;
        final OmniQuartzProperties other = (OmniQuartzProperties) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        if (this.isDemoJobEnabled() != other.isDemoJobEnabled()) return false;
        final java.lang.Object this$demoCron = this.getDemoCron();
        final java.lang.Object other$demoCron = other.getDemoCron();
        if (this$demoCron == null ? other$demoCron != null : !this$demoCron.equals(other$demoCron)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OmniQuartzProperties;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        result = result * PRIME + (this.isDemoJobEnabled() ? 79 : 97);
        final java.lang.Object $demoCron = this.getDemoCron();
        result = result * PRIME + ($demoCron == null ? 43 : $demoCron.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OmniQuartzProperties(enabled=" + this.isEnabled() + ", demoJobEnabled=" + this.isDemoJobEnabled() + ", demoCron=" + this.getDemoCron() + ")";
    }
}
