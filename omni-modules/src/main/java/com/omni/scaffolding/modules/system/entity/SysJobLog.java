package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 定时任务执行日志。
 */
@Entity
@Table(name = "sys_job_log")
public class SysJobLog {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 关联任务主键。
     */
    @Column(name = "job_id", nullable = false)
    private Long jobId;
    /**
     * 任务名称（执行快照）。
     */
    @Column(name = "job_name", nullable = false, length = 128)
    private String jobName;
    /**
     * 调用目标（执行快照）。
     */
    @Column(name = "invoke_target", nullable = false, length = 255)
    private String invokeTarget;
    /**
     * 任务参数（执行快照）。
     */
    @Column(name = "job_params", length = 2000)
    private String jobParams;
    /**
     * 是否执行成功。
     */
    @Column(nullable = false)
    private Boolean status;
    /**
     * 执行结果消息。
     */
    @Column(length = 2000)
    private String message;
    /**
     * 开始时间。
     */
    @Column(name = "start_time", nullable = false)
    private Instant startTime;
    /**
     * 结束时间。
     */
    @Column(name = "end_time")
    private Instant endTime;
    /**
     * 耗时（毫秒）。
     */
    @Column(name = "cost_ms")
    private Long costMs;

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
}
