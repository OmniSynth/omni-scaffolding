package com.omni.scaffolding.modules.analytics.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 受控维度字典实体（JPA 写模型）。
 *
 * <p>对应表 {@code analytics_dim_def}，按环境登记参与预聚合的维度键；
 * 仅已登记维度会进入小时/日 rollup。
 */
@Getter
@Setter
@Entity
@Table(name = "analytics_dim_def")
public class AnalyticsDimDef extends BaseAuditableEntity {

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
     * 维度键（对应上报 {@code props} 中的 key），环境内唯一。
     */
    @Column(name = "dim_key", nullable = false, length = 64)
    private String dimKey;

    /**
     * 维度显示名称（管理端展示）。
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
