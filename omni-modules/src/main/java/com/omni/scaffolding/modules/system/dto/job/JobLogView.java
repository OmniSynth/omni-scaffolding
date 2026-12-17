package com.omni.scaffolding.modules.system.dto.job;

import java.time.Instant;

/**
 * 定时任务执行日志读模型。
 */
public class JobLogView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 关联任务主键。
     */
    private Long jobId;
    /**
     * 任务名称（执行快照）。
     */
    private String jobName;
    /**
     * 调用目标（执行快照）。
     */
    private String invokeTarget;
    /**
     * 任务参数（执行快照）。
     */
    private String jobParams;
    /**
     * 是否执行成功。
     */
    private Boolean status;
    /**
     * 执行结果消息。
     */
    private String message;
    /**
     * 开始时间。
     */
    private Instant startTime;
    /**
     * 结束时间。
     */
    private Instant endTime;
    /**
     * 耗时（毫秒）。
     */
    private Long costMs;

    /** 无参构造，供反序列化使用。 */
    public JobLogView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 关联任务主键。
     */
    public Long getJobId() {
        return this.jobId;
    }

    /**
     * 任务名称（执行快照）。
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * 调用目标（执行快照）。
     */
    public String getInvokeTarget() {
        return this.invokeTarget;
    }

    /**
     * 任务参数（执行快照）。
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * 是否执行成功。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 执行结果消息。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 开始时间。
     */
    public Instant getStartTime() {
        return this.startTime;
    }

    /**
     * 结束时间。
     */
    public Instant getEndTime() {
        return this.endTime;
    }

    /**
     * 耗时（毫秒）。
     */
    public Long getCostMs() {
        return this.costMs;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 关联任务主键。
     */
    public void setJobId(final Long jobId) {
        this.jobId = jobId;
    }

    /**
     * 任务名称（执行快照）。
     */
    public void setJobName(final String jobName) {
        this.jobName = jobName;
    }

    /**
     * 调用目标（执行快照）。
     */
    public void setInvokeTarget(final String invokeTarget) {
        this.invokeTarget = invokeTarget;
    }

    /**
     * 任务参数（执行快照）。
     */
    public void setJobParams(final String jobParams) {
        this.jobParams = jobParams;
    }

    /**
     * 是否执行成功。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 执行结果消息。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 开始时间。
     */
    public void setStartTime(final Instant startTime) {
        this.startTime = startTime;
    }

    /**
     * 结束时间。
     */
    public void setEndTime(final Instant endTime) {
        this.endTime = endTime;
    }

    /**
     * 耗时（毫秒）。
     */
    public void setCostMs(final Long costMs) {
        this.costMs = costMs;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof JobLogView)) return false;
        final JobLogView other = (JobLogView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$jobId = this.getJobId();
        final java.lang.Object other$jobId = other.getJobId();
        if (this$jobId == null ? other$jobId != null : !this$jobId.equals(other$jobId)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$costMs = this.getCostMs();
        final java.lang.Object other$costMs = other.getCostMs();
        if (this$costMs == null ? other$costMs != null : !this$costMs.equals(other$costMs)) return false;
        final java.lang.Object this$jobName = this.getJobName();
        final java.lang.Object other$jobName = other.getJobName();
        if (this$jobName == null ? other$jobName != null : !this$jobName.equals(other$jobName)) return false;
        final java.lang.Object this$invokeTarget = this.getInvokeTarget();
        final java.lang.Object other$invokeTarget = other.getInvokeTarget();
        if (this$invokeTarget == null ? other$invokeTarget != null : !this$invokeTarget.equals(other$invokeTarget)) return false;
        final java.lang.Object this$jobParams = this.getJobParams();
        final java.lang.Object other$jobParams = other.getJobParams();
        if (this$jobParams == null ? other$jobParams != null : !this$jobParams.equals(other$jobParams)) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        final java.lang.Object this$startTime = this.getStartTime();
        final java.lang.Object other$startTime = other.getStartTime();
        if (this$startTime == null ? other$startTime != null : !this$startTime.equals(other$startTime)) return false;
        final java.lang.Object this$endTime = this.getEndTime();
        final java.lang.Object other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof JobLogView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $jobId = this.getJobId();
        result = result * PRIME + ($jobId == null ? 43 : $jobId.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $costMs = this.getCostMs();
        result = result * PRIME + ($costMs == null ? 43 : $costMs.hashCode());
        final java.lang.Object $jobName = this.getJobName();
        result = result * PRIME + ($jobName == null ? 43 : $jobName.hashCode());
        final java.lang.Object $invokeTarget = this.getInvokeTarget();
        result = result * PRIME + ($invokeTarget == null ? 43 : $invokeTarget.hashCode());
        final java.lang.Object $jobParams = this.getJobParams();
        result = result * PRIME + ($jobParams == null ? 43 : $jobParams.hashCode());
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        final java.lang.Object $startTime = this.getStartTime();
        result = result * PRIME + ($startTime == null ? 43 : $startTime.hashCode());
        final java.lang.Object $endTime = this.getEndTime();
        result = result * PRIME + ($endTime == null ? 43 : $endTime.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "JobLogView(id=" + this.getId() + ", jobId=" + this.getJobId() + ", jobName=" + this.getJobName() + ", invokeTarget=" + this.getInvokeTarget() + ", jobParams=" + this.getJobParams() + ", status=" + this.getStatus() + ", message=" + this.getMessage() + ", startTime=" + this.getStartTime() + ", endTime=" + this.getEndTime() + ", costMs=" + this.getCostMs() + ")";
    }
}
