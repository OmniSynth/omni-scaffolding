package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * 定时任务元数据（JPA 写模型）。
 */
@Entity
@Table(name = "sys_job")
public class SysJob extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 任务名称，未删除范围内唯一。
     */
    @Column(name = "job_name", nullable = false, length = 128)
    private String jobName;
    /**
     * 任务分组，Quartz 调度键之一。
     */
    @Column(name = "job_group", nullable = false, length = 64)
    private String jobGroup = "omni-job";
    /**
     * 调用目标（Bean 方法表达式）。
     */
    @Column(name = "invoke_target", nullable = false, length = 255)
    private String invokeTarget;
    /**
     * 任务参数（可选 JSON）。
     */
    @Column(name = "job_params", length = 2000)
    private String jobParams;
    /**
     * Cron 表达式。
     */
    @Column(name = "cron_expression", nullable = false, length = 64)
    private String cronExpression;
    /**
     * 错失执行策略：0 忽略，1 立即触发一次，2 触发所有错过。
     */
    @JdbcTypeCode(SqlTypes.TINYINT)
    @Column(name = "misfire_policy", nullable = false)
    private Integer misfirePolicy = 0;
    /**
     * 是否允许并发执行。
     */
    @Column(nullable = false)
    private Boolean concurrent = false;
    /**
     * 是否启用。
     */
    @Column(nullable = false)
    private Boolean status = true;
    /**
     * 备注。
     */
    @Column(length = 255)
    private String remark;
    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 任务名称，未删除范围内唯一。
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * 任务分组，Quartz 调度键之一。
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
     * 逻辑删除：0 正常，1 已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 任务名称，未删除范围内唯一。
     */
    public void setJobName(final String jobName) {
        this.jobName = jobName;
    }

    /**
     * 任务分组，Quartz 调度键之一。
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

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
