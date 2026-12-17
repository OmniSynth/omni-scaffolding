package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 系统参数实体（JPA 写模型）。
 */
@Entity
@Table(name = "sys_config")
public class SysConfig extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 参数键，业务引用。
     */
    @Column(name = "config_key", nullable = false, length = 128)
    private String configKey;
    /**
     * 参数名称。
     */
    @Column(name = "config_name", nullable = false, length = 128)
    private String configName;
    /**
     * 参数值。
     */
    @Column(name = "config_value", length = 2000)
    private String configValue;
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
     * 内置参数不可删除。
     */
    @Column(nullable = false)
    private Boolean builtin = false;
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
     * 参数键，业务引用。
     */
    public String getConfigKey() {
        return this.configKey;
    }

    /**
     * 参数名称。
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * 参数值。
     */
    public String getConfigValue() {
        return this.configValue;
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
     * 内置参数不可删除。
     */
    public Boolean getBuiltin() {
        return this.builtin;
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
     * 参数键，业务引用。
     */
    public void setConfigKey(final String configKey) {
        this.configKey = configKey;
    }

    /**
     * 参数名称。
     */
    public void setConfigName(final String configName) {
        this.configName = configName;
    }

    /**
     * 参数值。
     */
    public void setConfigValue(final String configValue) {
        this.configValue = configValue;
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
     * 内置参数不可删除。
     */
    public void setBuiltin(final Boolean builtin) {
        this.builtin = builtin;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
