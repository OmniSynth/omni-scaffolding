package com.omni.scaffolding.modules.analytics.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 埋点应用实体（JPA 写模型）。
 *
 * <p>对应表 {@code analytics_app}，代表接入埋点的第三方业务系统；
 * 其下可配置多个环境（{@link AnalyticsAppEnv}）做数据隔离。
 */
@Getter
@Setter
@Entity
@Table(name = "analytics_app")
public class AnalyticsApp extends BaseAuditableEntity {

    /**
     * 主键 ID。
     */
    @Id
    private Long id;

    /**
     * 应用编码，全局唯一。
     */
    @Column(nullable = false, unique = true, length = 64)
    private String code;

    /**
     * 应用显示名称。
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
