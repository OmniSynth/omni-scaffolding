package com.omni.scaffolding.modules.open.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 开放接口目录实体（JPA 写模型）。
 *
 * <p>对应表 {@code open_api_endpoint}；供第三方可访问接口登记与按客户端授权绑定。
 */
@Entity
@Table(name = "open_api_endpoint")
public class OpenApiEndpoint extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 接口编码，未删除范围内唯一，如 {@code open.demo.ping}。
     */
    @Column(nullable = false, length = 64)
    private String code;
    /**
     * 接口显示名称。
     */
    @Column(nullable = false, length = 128)
    private String name;
    /**
     * HTTP 方法：{@code GET}/{@code POST}/…，{@code *} 表示任意方法。
     */
    @Column(name = "http_method", nullable = false, length = 16)
    private String httpMethod;
    /**
     * Ant 风格路径，如 {@code /api/open/demo/ping} 或 {@code /api/open/demo/**}。
     */
    @Column(name = "path_pattern", nullable = false, length = 255)
    private String pathPattern;
    /**
     * 备注说明。
     */
    @Column(length = 255)
    private String remark;
    /**
     * 是否启用：停用后不可再被授权匹配。
     */
    @Column(nullable = false)
    private Boolean status = true;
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
     * 接口编码，未删除范围内唯一，如 {@code open.demo.ping}。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 接口显示名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * HTTP 方法：{@code GET}/{@code POST}/…，{@code *} 表示任意方法。
     */
    public String getHttpMethod() {
        return this.httpMethod;
    }

    /**
     * Ant 风格路径，如 {@code /api/open/demo/ping} 或 {@code /api/open/demo/**}。
     */
    public String getPathPattern() {
        return this.pathPattern;
    }

    /**
     * 备注说明。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 是否启用：停用后不可再被授权匹配。
     */
    public Boolean getStatus() {
        return this.status;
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
     * 接口编码，未删除范围内唯一，如 {@code open.demo.ping}。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 接口显示名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * HTTP 方法：{@code GET}/{@code POST}/…，{@code *} 表示任意方法。
     */
    public void setHttpMethod(final String httpMethod) {
        this.httpMethod = httpMethod;
    }

    /**
     * Ant 风格路径，如 {@code /api/open/demo/ping} 或 {@code /api/open/demo/**}。
     */
    public void setPathPattern(final String pathPattern) {
        this.pathPattern = pathPattern;
    }

    /**
     * 备注说明。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 是否启用：停用后不可再被授权匹配。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
