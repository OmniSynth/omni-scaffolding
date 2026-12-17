package com.omni.scaffolding.modules.system.dto.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改系统参数请求。
 */
public class ConfigSaveRequest {
    /**
     * 参数键。
     */
    @NotBlank(message = "参数键不能为空")
    @Size(max = 128, message = "参数键长度不能超过 128")
    private String configKey;
    /**
     * 参数名称。
     */
    @NotBlank(message = "参数名称不能为空")
    @Size(max = 128, message = "参数名称长度不能超过 128")
    private String configName;
    /**
     * 参数值。
     */
    @Size(max = 2000, message = "参数值长度不能超过 2000")
    private String configValue;
    /**
     * 备注。
     */
    @Size(max = 255, message = "备注长度不能超过 255")
    private String remark;
    /**
     * 排序。
     */
    @NotNull(message = "排序不能为空")
    private Integer sort;
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status = true;

    /** 无参构造，供反序列化使用。 */
    public ConfigSaveRequest() {
    }

    /**
     * 参数键。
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
     * 参数键。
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ConfigSaveRequest)) return false;
        final ConfigSaveRequest other = (ConfigSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$configKey = this.getConfigKey();
        final java.lang.Object other$configKey = other.getConfigKey();
        if (this$configKey == null ? other$configKey != null : !this$configKey.equals(other$configKey)) return false;
        final java.lang.Object this$configName = this.getConfigName();
        final java.lang.Object other$configName = other.getConfigName();
        if (this$configName == null ? other$configName != null : !this$configName.equals(other$configName)) return false;
        final java.lang.Object this$configValue = this.getConfigValue();
        final java.lang.Object other$configValue = other.getConfigValue();
        if (this$configValue == null ? other$configValue != null : !this$configValue.equals(other$configValue)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ConfigSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $configKey = this.getConfigKey();
        result = result * PRIME + ($configKey == null ? 43 : $configKey.hashCode());
        final java.lang.Object $configName = this.getConfigName();
        result = result * PRIME + ($configName == null ? 43 : $configName.hashCode());
        final java.lang.Object $configValue = this.getConfigValue();
        result = result * PRIME + ($configValue == null ? 43 : $configValue.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ConfigSaveRequest(configKey=" + this.getConfigKey() + ", configName=" + this.getConfigName() + ", configValue=" + this.getConfigValue() + ", remark=" + this.getRemark() + ", sort=" + this.getSort() + ", status=" + this.getStatus() + ")";
    }
}
