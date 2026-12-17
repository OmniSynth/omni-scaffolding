package com.omni.scaffolding.modules.system.dto.dict;

/**
 * 字典数据读模型（管理端列表 / 详情）。
 */
public class DictDataView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 所属类型编码。
     */
    private String typeCode;
    /**
     * 显示标签。
     */
    private String label;
    /**
     * 键值。
     */
    private String value;
    /**
     * 排序。
     */
    private Integer sort;
    /**
     * 样式类。
     */
    private String cssClass;
    /**
     * 是否默认项。
     */
    private Boolean defaultFlag;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 备注。
     */
    private String remark;

    /** 无参构造，供反序列化使用。 */
    public DictDataView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 所属类型编码。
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
     * 键值。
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
     * 样式类。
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
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 所属类型编码。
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
     * 键值。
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
     * 样式类。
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DictDataView)) return false;
        final DictDataView other = (DictDataView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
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
        return other instanceof DictDataView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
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
        return "DictDataView(id=" + this.getId() + ", typeCode=" + this.getTypeCode() + ", label=" + this.getLabel() + ", value=" + this.getValue() + ", sort=" + this.getSort() + ", cssClass=" + this.getCssClass() + ", defaultFlag=" + this.getDefaultFlag() + ", status=" + this.getStatus() + ", remark=" + this.getRemark() + ")";
    }
}
