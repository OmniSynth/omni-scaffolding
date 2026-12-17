package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 角色实体（JPA）。
 *
 * <p>与用户的多对多关系表 {@code sys_user_role}、与菜单的多对多 {@code sys_role_menu}
 * 由轻量 Entity + JPA ddl-auto 建表，关联写路径走 MyBatis；
 * 数据范围挂在角色上，用户多角色时取最宽松范围。
 */
@Entity
@Table(name = "sys_role")
public class SysRole extends BaseAuditableEntity {
    /**
     * 主键 ID。
     */
    @Id
    private Long id;
    /**
     * 角色编码，如 ADMIN；JWT 中 roles 使用该值，过滤器会加 ROLE_ 前缀。
     */
    @Column(nullable = false, unique = true, length = 64)
    private String code;
    /**
     * 角色显示名称。
     */
    @Column(nullable = false, length = 64)
    private String name;
    /**
     * 数据范围：{@code ALL} / {@code DEPT_AND_CHILD} / {@code DEPT} / {@code SELF}。
     */
    @Column(name = "data_scope", nullable = false, length = 32)
    private String dataScope = "SELF";
    /**
     * 是否启用；停用后不再参与登录鉴权与权限汇总。
     */
    @Column(nullable = false)
    private Boolean status = true;
    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

    /**
     * 主键 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 角色编码，如 ADMIN；JWT 中 roles 使用该值，过滤器会加 ROLE_ 前缀。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 角色显示名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 数据范围：{@code ALL} / {@code DEPT_AND_CHILD} / {@code DEPT} / {@code SELF}。
     */
    public String getDataScope() {
        return this.dataScope;
    }

    /**
     * 是否启用；停用后不再参与登录鉴权与权限汇总。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 角色编码，如 ADMIN；JWT 中 roles 使用该值，过滤器会加 ROLE_ 前缀。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 角色显示名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 数据范围：{@code ALL} / {@code DEPT_AND_CHILD} / {@code DEPT} / {@code SELF}。
     */
    public void setDataScope(final String dataScope) {
        this.dataScope = dataScope;
    }

    /**
     * 是否启用；停用后不再参与登录鉴权与权限汇总。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
