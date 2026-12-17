package com.omni.scaffolding.modules.system.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;

/**
 * 系统参数导出行。
 */
@ExcelSheet("系统参数")
public class ConfigExportRow {
    /**
     * 参数ID
     */
    @ExcelColumn(name = "参数ID", order = 1, width = 12)
    private Long id;
    /**
     * 参数键
     */
    @ExcelColumn(name = "参数键", order = 2, width = 28)
    private String configKey;
    /**
     * 参数名称
     */
    @ExcelColumn(name = "参数名称", order = 3, width = 18)
    private String configName;
    /**
     * 参数值
     */
    @ExcelColumn(name = "参数值", order = 4, width = 28)
    private String configValue;
    /**
     * 排序
     */
    @ExcelColumn(name = "排序", order = 5, width = 8)
    private Integer sort;
    /**
     * 状态
     */
    @ExcelColumn(name = "状态", order = 6, width = 8)
    private String status;
    /**
     * 内置
     */
    @ExcelColumn(name = "内置", order = 7, width = 8)
    private String builtin;
    /**
     * 备注
     */
    @ExcelColumn(name = "备注", order = 8, width = 24)
    private String remark;

    /** 无参构造，供反序列化使用。 */
    public ConfigExportRow() {
    }

    /**
     * 参数ID
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 参数键
     */
    public String getConfigKey() {
        return this.configKey;
    }

    /**
     * 参数名称
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * 参数值
     */
    public String getConfigValue() {
        return this.configValue;
    }

    /**
     * 排序
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 状态
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 内置
     */
    public String getBuiltin() {
        return this.builtin;
    }

    /**
     * 备注
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 参数ID
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 参数键
     */
    public void setConfigKey(final String configKey) {
        this.configKey = configKey;
    }

    /**
     * 参数名称
     */
    public void setConfigName(final String configName) {
        this.configName = configName;
    }

    /**
     * 参数值
     */
    public void setConfigValue(final String configValue) {
        this.configValue = configValue;
    }

    /**
     * 排序
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 状态
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    /**
     * 内置
     */
    public void setBuiltin(final String builtin) {
        this.builtin = builtin;
    }

    /**
     * 备注
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ConfigExportRow)) return false;
        final ConfigExportRow other = (ConfigExportRow) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$configKey = this.getConfigKey();
        final java.lang.Object other$configKey = other.getConfigKey();
        if (this$configKey == null ? other$configKey != null : !this$configKey.equals(other$configKey)) return false;
        final java.lang.Object this$configName = this.getConfigName();
        final java.lang.Object other$configName = other.getConfigName();
        if (this$configName == null ? other$configName != null : !this$configName.equals(other$configName)) return false;
        final java.lang.Object this$configValue = this.getConfigValue();
        final java.lang.Object other$configValue = other.getConfigValue();
        if (this$configValue == null ? other$configValue != null : !this$configValue.equals(other$configValue)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$builtin = this.getBuiltin();
        final java.lang.Object other$builtin = other.getBuiltin();
        if (this$builtin == null ? other$builtin != null : !this$builtin.equals(other$builtin)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ConfigExportRow;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $configKey = this.getConfigKey();
        result = result * PRIME + ($configKey == null ? 43 : $configKey.hashCode());
        final java.lang.Object $configName = this.getConfigName();
        result = result * PRIME + ($configName == null ? 43 : $configName.hashCode());
        final java.lang.Object $configValue = this.getConfigValue();
        result = result * PRIME + ($configValue == null ? 43 : $configValue.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $builtin = this.getBuiltin();
        result = result * PRIME + ($builtin == null ? 43 : $builtin.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ConfigExportRow(id=" + this.getId() + ", configKey=" + this.getConfigKey() + ", configName=" + this.getConfigName() + ", configValue=" + this.getConfigValue() + ", sort=" + this.getSort() + ", status=" + this.getStatus() + ", builtin=" + this.getBuiltin() + ", remark=" + this.getRemark() + ")";
    }
}
