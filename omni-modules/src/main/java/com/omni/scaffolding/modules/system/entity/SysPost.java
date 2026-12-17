package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 岗位实体（JPA 写模型）。
 *
 * <p>与用户多对多关系表 {@code sys_user_post} 由轻量 Entity + JPA ddl-auto 建表，关联写路径走 MyBatis。
 */
@Entity
@Table(name = "sys_post")
public class SysPost extends BaseAuditableEntity {
    /**
     * 主键 ID。
     */
    @Id
    private Long id;
    /**
     * 岗位编码，全局唯一，如 ENGINEER。
     */
    @Column(nullable = false, unique = true, length = 64)
    private String code;
    /**
     * 岗位显示名称。
     */
    @Column(nullable = false, length = 64)
    private String name;
    /**
     * 排序，越小越靠前。
     */
    @Column(nullable = false)
    private Integer sort = 0;
    /**
     * 是否启用。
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
     * 岗位编码，全局唯一，如 ENGINEER。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 岗位显示名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 排序，越小越靠前。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 是否启用。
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
     * 岗位编码，全局唯一，如 ENGINEER。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 岗位显示名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 排序，越小越靠前。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 是否启用。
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
