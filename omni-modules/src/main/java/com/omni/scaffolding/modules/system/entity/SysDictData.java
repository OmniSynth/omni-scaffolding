package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 字典数据实体（JPA 写模型）。
 */
@Entity
@Table(name = "sys_dict_data")
public class SysDictData extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 所属字典类型编码。
     */
    @Column(name = "type_code", nullable = false, length = 64)
    private String typeCode;
    /**
     * 显示标签。
     */
    @Column(nullable = false, length = 128)
    private String label;
    /**
     * 存储值（列名 value 为保留字，须引号包裹以便 H2/MySQL ddl-auto）。
     */
    @Column(name = "`value`", nullable = false, length = 128)
    private String value;
    /**
     * 排序。
     */
    @Column(nullable = false)
    private Integer sort = 0;
    /**
     * 前端样式类。
     */
    @Column(name = "css_class", length = 64)
    private String cssClass;
    /**
     * 是否默认项。
     */
    @Column(name = "default_flag", nullable = false)
    private Boolean defaultFlag = false;
    /**
     * 是否启用。
     */
    @Column(nullable = false)
    private Boolean status = true;
    /**
     * 备注。
     */
    @Column(length = 255)
    private String remark;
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
     * 所属字典类型编码。
     */
    public String getTypeCode() {
        return this.typeCode;
    }

    /**
     * 显示标签。
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * 存储值（列名 value 为保留字，须引号包裹以便 H2/MySQL ddl-auto）。
     */
    public String getValue() {
        return this.value;
    }

    /**
     * 排序。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 前端样式类。
     */
    public String getCssClass() {
        return this.cssClass;
    }

    /**
     * 是否默认项。
     */
    public Boolean getDefaultFlag() {
        return this.defaultFlag;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 备注。
     */
    public String getRemark() {
        return this.remark;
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
     * 所属字典类型编码。
     */
    public void setTypeCode(final String typeCode) {
        this.typeCode = typeCode;
    }

    /**
     * 显示标签。
     */
    public void setLabel(final String label) {
        this.label = label;
    }

    /**
     * 存储值（列名 value 为保留字，须引号包裹以便 H2/MySQL ddl-auto）。
     */
    public void setValue(final String value) {
        this.value = value;
    }

    /**
     * 排序。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 前端样式类。
     */
    public void setCssClass(final String cssClass) {
        this.cssClass = cssClass;
    }

    /**
     * 是否默认项。
     */
    public void setDefaultFlag(final Boolean defaultFlag) {
        this.defaultFlag = defaultFlag;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 备注。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
