package com.omni.scaffolding.modules.system.dto.dict;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改字典数据请求。
 */
public class DictDataSaveRequest {
    /**
     * 所属类型编码，必填。
     */
    @NotBlank(message = "字典类型不能为空")
    @Size(max = 64, message = "字典类型编码长度不能超过 64")
    private String typeCode;
    /**
     * 显示标签，必填。
     */
    @NotBlank(message = "字典标签不能为空")
    @Size(max = 128, message = "字典标签长度不能超过 128")
    private String label;
    /**
     * 键值，必填。
     */
    @NotBlank(message = "字典键值不能为空")
    @Size(max = 128, message = "字典键值长度不能超过 128")
    private String value;
    /**
     * 排序，必填。
     */
    @NotNull(message = "排序不能为空")
    private Integer sort;
    /**
     * 样式类，可空。
     */
    @Size(max = 64, message = "样式类长度不能超过 64")
    private String cssClass;
    /**
     * 是否默认项，默认否。
     */
    @NotNull(message = "默认标记不能为空")
    private Boolean defaultFlag = false;
    /**
     * 是否启用，默认启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status = true;
    /**
     * 备注，可空。
     */
    @Size(max = 255, message = "备注长度不能超过 255")
    private String remark;

    /** 无参构造，供反序列化使用。 */
    public DictDataSaveRequest() {
    }

    /**
     * 所属类型编码，必填。
     */
    public String getTypeCode() {
        return this.typeCode;
    }

    /**
     * 显示标签，必填。
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * 键值，必填。
     */
    public String getValue() {
        return this.value;
    }

    /**
     * 排序，必填。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 样式类，可空。
     */
    public String getCssClass() {
        return this.cssClass;
    }

    /**
     * 是否默认项，默认否。
     */
    public Boolean getDefaultFlag() {
        return this.defaultFlag;
    }

    /**
     * 是否启用，默认启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 备注，可空。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 所属类型编码，必填。
     */
    public void setTypeCode(final String typeCode) {
        this.typeCode = typeCode;
    }

    /**
     * 显示标签，必填。
     */
    public void setLabel(final String label) {
        this.label = label;
    }

    /**
     * 键值，必填。
     */
    public void setValue(final String value) {
        this.value = value;
    }

    /**
     * 排序，必填。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 样式类，可空。
     */
    public void setCssClass(final String cssClass) {
        this.cssClass = cssClass;
    }

    /**
     * 是否默认项，默认否。
     */
    public void setDefaultFlag(final Boolean defaultFlag) {
        this.defaultFlag = defaultFlag;
    }

    /**
     * 是否启用，默认启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 备注，可空。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DictDataSaveRequest)) return false;
        final DictDataSaveRequest other = (DictDataSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$defaultFlag = this.getDefaultFlag();
        final java.lang.Object other$defaultFlag = other.getDefaultFlag();
        if (this$defaultFlag == null ? other$defaultFlag != null : !this$defaultFlag.equals(other$defaultFlag)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$typeCode = this.getTypeCode();
        final java.lang.Object other$typeCode = other.getTypeCode();
        if (this$typeCode == null ? other$typeCode != null : !this$typeCode.equals(other$typeCode)) return false;
        final java.lang.Object this$label = this.getLabel();
        final java.lang.Object other$label = other.getLabel();
        if (this$label == null ? other$label != null : !this$label.equals(other$label)) return false;
        final java.lang.Object this$value = this.getValue();
        final java.lang.Object other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) return false;
        final java.lang.Object this$cssClass = this.getCssClass();
        final java.lang.Object other$cssClass = other.getCssClass();
        if (this$cssClass == null ? other$cssClass != null : !this$cssClass.equals(other$cssClass)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DictDataSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $defaultFlag = this.getDefaultFlag();
        result = result * PRIME + ($defaultFlag == null ? 43 : $defaultFlag.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $typeCode = this.getTypeCode();
        result = result * PRIME + ($typeCode == null ? 43 : $typeCode.hashCode());
        final java.lang.Object $label = this.getLabel();
        result = result * PRIME + ($label == null ? 43 : $label.hashCode());
        final java.lang.Object $value = this.getValue();
        result = result * PRIME + ($value == null ? 43 : $value.hashCode());
        final java.lang.Object $cssClass = this.getCssClass();
        result = result * PRIME + ($cssClass == null ? 43 : $cssClass.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DictDataSaveRequest(typeCode=" + this.getTypeCode() + ", label=" + this.getLabel() + ", value=" + this.getValue() + ", sort=" + this.getSort() + ", cssClass=" + this.getCssClass() + ", defaultFlag=" + this.getDefaultFlag() + ", status=" + this.getStatus() + ", remark=" + this.getRemark() + ")";
    }
}
