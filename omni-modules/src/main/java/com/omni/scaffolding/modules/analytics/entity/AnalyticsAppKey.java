package com.omni.scaffolding.modules.analytics.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 环境与开放 API 客户端绑定实体（JPA 写模型）。
 *
 * <p>对应表 {@code analytics_app_key}。上报时由开放客户端 ID 反查 envId，
 * 实现埋点鉴权与多租户隔离。
 */
@Getter
@Setter
@Entity
@Table(name = "analytics_app_key")
public class AnalyticsAppKey extends BaseAuditableEntity {

    /**
     * 主键 ID。
     */
    @Id
    private Long id;

    /**
     * 绑定的环境 ID。
     */
    @Column(name = "env_id", nullable = false)
    private Long envId;

    /**
     * 开放 API 客户端 ID（{@code open_api_client.id}）。
     */
    @Column(name = "open_client_id", nullable = false)
    private Long openClientId;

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
