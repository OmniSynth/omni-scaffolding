package com.omni.scaffolding.modules.system.dto.job;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改定时任务请求。
 */
public class JobSaveRequest {
    /**
     * 任务名称。
     */
    @NotBlank(message = "任务名称不能为空")
    @Size(max = 128)
    private String jobName;
    /**
     * 任务分组，默认 omni-job。
     */
    @Size(max = 64)
    private String jobGroup;
    /**
     * 调用目标（Bean 方法表达式）。
     */
    @NotBlank(message = "调用目标不能为空")
    @Size(max = 255)
    private String invokeTarget;
    /**
     * 任务参数（可选 JSON）。
     */
    @Size(max = 2000)
    private String jobParams;
    /**
     * Cron 表达式。
     */
    @NotBlank(message = "Cron 表达式不能为空")
    @Size(max = 64)
    private String cronExpression;
    /**
     * 错失执行策略：0 忽略，1 立即触发一次，2 触发所有错过。
     */
    @NotNull
    private Integer misfirePolicy = 0;
    /**
     * 是否允许并发执行。
     */
    @NotNull
    private Boolean concurrent = false;
    /**
     * 是否启用。
     */
    @NotNull
    private Boolean status = true;
    /**
     * 备注。
     */
    @Size(max = 255)
    private String remark;

    /** 无参构造，供反序列化使用。 */
    public JobSaveRequest() {
    }

    /**
     * 任务名称。
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * 任务分组，默认 omni-job。
     */
    public String getJobGroup() {
        return this.jobGroup;
    }

    /**
     * 调用目标（Bean 方法表达式）。
     */
    public String getInvokeTarget() {
        return this.invokeTarget;
    }

    /**
     * 任务参数（可选 JSON）。
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * Cron 表达式。
     */
    public String getCronExpression() {
        return this.cronExpression;
    }

    /**
     * 错失执行策略：0 忽略，1 立即触发一次，2 触发所有错过。
     */
    public Integer getMisfirePolicy() {
        return this.misfirePolicy;
    }

    /**
     * 是否允许并发执行。
     */
    public Boolean getConcurrent() {
        return this.concurrent;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 备注。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 任务名称。
     */
    public void setJobName(final String jobName) {
        this.jobName = jobName;
    }

    /**
     * 任务分组，默认 omni-job。
     */
    public void setJobGroup(final String jobGroup) {
        this.jobGroup = jobGroup;
    }

    /**
     * 调用目标（Bean 方法表达式）。
     */
    public void setInvokeTarget(final String invokeTarget) {
        this.invokeTarget = invokeTarget;
    }

    /**
     * 任务参数（可选 JSON）。
     */
    public void setJobParams(final String jobParams) {
        this.jobParams = jobParams;
    }

    /**
     * Cron 表达式。
     */
    public void setCronExpression(final String cronExpression) {
        this.cronExpression = cronExpression;
    }

    /**
     * 错失执行策略：0 忽略，1 立即触发一次，2 触发所有错过。
     */
    public void setMisfirePolicy(final Integer misfirePolicy) {
        this.misfirePolicy = misfirePolicy;
    }

    /**
     * 是否允许并发执行。
     */
    public void setConcurrent(final Boolean concurrent) {
        this.concurrent = concurrent;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 备注。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof JobSaveRequest)) return false;
        final JobSaveRequest other = (JobSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$misfirePolicy = this.getMisfirePolicy();
        final java.lang.Object other$misfirePolicy = other.getMisfirePolicy();
        if (this$misfirePolicy == null ? other$misfirePolicy != null : !this$misfirePolicy.equals(other$misfirePolicy)) return false;
        final java.lang.Object this$concurrent = this.getConcurrent();
        final java.lang.Object other$concurrent = other.getConcurrent();
        if (this$concurrent == null ? other$concurrent != null : !this$concurrent.equals(other$concurrent)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$jobName = this.getJobName();
        final java.lang.Object other$jobName = other.getJobName();
        if (this$jobName == null ? other$jobName != null : !this$jobName.equals(other$jobName)) return false;
        final java.lang.Object this$jobGroup = this.getJobGroup();
        final java.lang.Object other$jobGroup = other.getJobGroup();
        if (this$jobGroup == null ? other$jobGroup != null : !this$jobGroup.equals(other$jobGroup)) return false;
        final java.lang.Object this$invokeTarget = this.getInvokeTarget();
        final java.lang.Object other$invokeTarget = other.getInvokeTarget();
        if (this$invokeTarget == null ? other$invokeTarget != null : !this$invokeTarget.equals(other$invokeTarget)) return false;
        final java.lang.Object this$jobParams = this.getJobParams();
        final java.lang.Object other$jobParams = other.getJobParams();
        if (this$jobParams == null ? other$jobParams != null : !this$jobParams.equals(other$jobParams)) return false;
        final java.lang.Object this$cronExpression = this.getCronExpression();
        final java.lang.Object other$cronExpression = other.getCronExpression();
        if (this$cronExpression == null ? other$cronExpression != null : !this$cronExpression.equals(other$cronExpression)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof JobSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $misfirePolicy = this.getMisfirePolicy();
        result = result * PRIME + ($misfirePolicy == null ? 43 : $misfirePolicy.hashCode());
        final java.lang.Object $concurrent = this.getConcurrent();
        result = result * PRIME + ($concurrent == null ? 43 : $concurrent.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $jobName = this.getJobName();
        result = result * PRIME + ($jobName == null ? 43 : $jobName.hashCode());
        final java.lang.Object $jobGroup = this.getJobGroup();
        result = result * PRIME + ($jobGroup == null ? 43 : $jobGroup.hashCode());
        final java.lang.Object $invokeTarget = this.getInvokeTarget();
        result = result * PRIME + ($invokeTarget == null ? 43 : $invokeTarget.hashCode());
        final java.lang.Object $jobParams = this.getJobParams();
        result = result * PRIME + ($jobParams == null ? 43 : $jobParams.hashCode());
        final java.lang.Object $cronExpression = this.getCronExpression();
        result = result * PRIME + ($cronExpression == null ? 43 : $cronExpression.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "JobSaveRequest(jobName=" + this.getJobName() + ", jobGroup=" + this.getJobGroup() + ", invokeTarget=" + this.getInvokeTarget() + ", jobParams=" + this.getJobParams() + ", cronExpression=" + this.getCronExpression() + ", misfirePolicy=" + this.getMisfirePolicy() + ", concurrent=" + this.getConcurrent() + ", status=" + this.getStatus() + ", remark=" + this.getRemark() + ")";
    }
}
