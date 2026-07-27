package com.omni.scaffolding.modules.analytics.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 埋点应用环境实体（JPA 写模型）。
 *
 * <p>对应表 {@code analytics_app_env}，如 dev / staging / prod；
 * 数据隔离键为 {@code id}（envId），指标与明细均按环境维度划分。
 */
@Getter
@Setter
@Entity
@Table(name = "analytics_app_env")
public class AnalyticsAppEnv extends BaseAuditableEntity {

    /**
     * 主键 ID（即 envId，上报与聚合隔离键）。
     */
    @Id
    private Long id;

    /**
     * 所属应用 ID。
     */
    @Column(name = "app_id", nullable = false)
    private Long appId;

    /**
     * 环境编码，同一应用内唯一，如 dev、prod。
     */
    @Column(name = "env_code", nullable = false, length = 32)
    private String envCode;

    /**
     * 环境显示名称。
     */
    @Column(nullable = false, length = 128)
    private String name;

    /**
     * 备注说明。
     */
    @Column(length = 255)
    private String remark;

    /**
     * 是否启用。
     */
    @Column(nullable = false)
    private Boolean status = true;

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;
}
