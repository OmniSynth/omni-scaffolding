package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 字典类型实体（JPA 写模型）。
 */
@Entity
@Table(name = "sys_dict_type")
public class SysDictType extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 类型编码，全局唯一，业务引用键。
     */
    @Column(nullable = false, unique = true, length = 64)
    private String code;
    /**
     * 类型名称。
     */
    @Column(nullable = false, length = 64)
    private String name;
    /**
     * 备注。
     */
    @Column(length = 255)
    private String remark;
    /**
     * 排序。
     */
    @Column(nullable = false)
    private Integer sort = 0;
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

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 类型编码，全局唯一，业务引用键。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 类型名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 备注。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 排序。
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
     * 类型编码，全局唯一，业务引用键。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 类型名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 备注。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 排序。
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
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
