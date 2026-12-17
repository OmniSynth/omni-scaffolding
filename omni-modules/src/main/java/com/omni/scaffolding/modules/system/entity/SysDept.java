package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 组织部门实体（JPA 写模型）。
 *
 * <p>树形结构：{@code parentId=0} 为根；{@code ancestors} 存祖先路径（如 {@code 0,1}），
 * 用于「本部门及以下」数据范围的子树查询（兼容 MySQL / H2）。
 */
@Entity
@Table(name = "sys_dept")
public class SysDept extends BaseAuditableEntity {
    /**
     * 主键 ID。
     */
    @Id
    private Long id;
    /**
     * 父部门 ID；根部门为 0。
     */
    @Column(name = "parent_id", nullable = false)
    private Long parentId = 0L;
    /**
     * 部门名称。
     */
    @Column(nullable = false, length = 64)
    private String name;
    /**
     * 同级排序，越小越靠前。
     */
    @Column(nullable = false)
    private Integer sort = 0;
    /**
     * 祖先路径，逗号分隔，如 {@code 0,1}；不含自身 ID。
     */
    @Column(nullable = false, length = 512)
    private String ancestors = "0";
    /**
     * 是否启用；停用后一般不再出现在可选部门树中。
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
     * 父部门 ID；根部门为 0。
     */
    public Long getParentId() {
        return this.parentId;
    }

    /**
     * 部门名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 同级排序，越小越靠前。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 祖先路径，逗号分隔，如 {@code 0,1}；不含自身 ID。
     */
    public String getAncestors() {
        return this.ancestors;
    }

    /**
     * 是否启用；停用后一般不再出现在可选部门树中。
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
     * 父部门 ID；根部门为 0。
     */
    public void setParentId(final Long parentId) {
        this.parentId = parentId;
    }

    /**
     * 部门名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 同级排序，越小越靠前。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 祖先路径，逗号分隔，如 {@code 0,1}；不含自身 ID。
     */
    public void setAncestors(final String ancestors) {
        this.ancestors = ancestors;
    }

    /**
     * 是否启用；停用后一般不再出现在可选部门树中。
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
