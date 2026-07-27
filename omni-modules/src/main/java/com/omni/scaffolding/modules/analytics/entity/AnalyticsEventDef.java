package com.omni.scaffolding.modules.analytics.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 事件字典实体（JPA 写模型）。
 *
 * <p>对应表 {@code analytics_event_def}，按环境登记可上报的事件名与展示名。
 */
@Getter
@Setter
@Entity
@Table(name = "analytics_event_def")
public class AnalyticsEventDef extends BaseAuditableEntity {

    /**
     * 主键 ID。
     */
    @Id
    private Long id;

    /**
     * 所属环境 ID。
     */
    @Column(name = "env_id", nullable = false)
    private Long envId;

    /**
     * 事件名（上报字段 {@code eventName}），环境内唯一。
     */
    @Column(name = "event_name", nullable = false, length = 128)
    private String eventName;

    /**
     * 事件显示名称（管理端展示）。
     */
    @Column(name = "display_name", nullable = false, length = 128)
    private String displayName;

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
