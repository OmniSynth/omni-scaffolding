package com.omni.scaffolding.modules.system.dto.job;

import jakarta.validation.constraints.NotBlank;

/**
 * Cron 表达式校验请求。
 */
public class CronValidateRequest {
    /**
     * Cron 表达式。
     */
    @NotBlank(message = "Cron 表达式不能为空")
    private String cronExpression;

    /** 无参构造，供反序列化使用。 */
    public CronValidateRequest() {
    }

    /**
     * Cron 表达式。
     */
    public String getCronExpression() {
        return this.cronExpression;
    }

    /**
     * Cron 表达式。
     */
    public void setCronExpression(final String cronExpression) {
        this.cronExpression = cronExpression;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof CronValidateRequest)) return false;
        final CronValidateRequest other = (CronValidateRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$cronExpression = this.getCronExpression();
        final java.lang.Object other$cronExpression = other.getCronExpression();
        if (this$cronExpression == null ? other$cronExpression != null : !this$cronExpression.equals(other$cronExpression)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof CronValidateRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $cronExpression = this.getCronExpression();
        result = result * PRIME + ($cronExpression == null ? 43 : $cronExpression.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CronValidateRequest(cronExpression=" + this.getCronExpression() + ")";
    }
}
