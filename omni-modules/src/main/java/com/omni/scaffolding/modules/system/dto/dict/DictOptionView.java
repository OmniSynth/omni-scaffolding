package com.omni.scaffolding.modules.system.dto.dict;

/**
 * 字典下拉选项（业务复用）。
 */
public class DictOptionView {
    /**
     * 显示标签。
     */
    private String label;
    /**
     * 键值。
     */
    private String value;
    /**
     * 是否默认项。
     */
    private Boolean defaultFlag;
    /**
     * 样式类。
     */
    private String cssClass;

    /** 无参构造，供反序列化使用。 */
    public DictOptionView() {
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
     * 是否默认项。
     */
    public Boolean getDefaultFlag() {
        return this.defaultFlag;
    }

    /**
     * 样式类。
     */
    public String getCssClass() {
        return this.cssClass;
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
     * 是否默认项。
     */
    public void setDefaultFlag(final Boolean defaultFlag) {
        this.defaultFlag = defaultFlag;
    }

    /**
     * 样式类。
     */
    public void setCssClass(final String cssClass) {
        this.cssClass = cssClass;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DictOptionView)) return false;
        final DictOptionView other = (DictOptionView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$defaultFlag = this.getDefaultFlag();
        final java.lang.Object other$defaultFlag = other.getDefaultFlag();
        if (this$defaultFlag == null ? other$defaultFlag != null : !this$defaultFlag.equals(other$defaultFlag)) return false;
        final java.lang.Object this$label = this.getLabel();
        final java.lang.Object other$label = other.getLabel();
        if (this$label == null ? other$label != null : !this$label.equals(other$label)) return false;
        final java.lang.Object this$value = this.getValue();
        final java.lang.Object other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) return false;
        final java.lang.Object this$cssClass = this.getCssClass();
        final java.lang.Object other$cssClass = other.getCssClass();
        if (this$cssClass == null ? other$cssClass != null : !this$cssClass.equals(other$cssClass)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DictOptionView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $defaultFlag = this.getDefaultFlag();
        result = result * PRIME + ($defaultFlag == null ? 43 : $defaultFlag.hashCode());
        final java.lang.Object $label = this.getLabel();
        result = result * PRIME + ($label == null ? 43 : $label.hashCode());
        final java.lang.Object $value = this.getValue();
        result = result * PRIME + ($value == null ? 43 : $value.hashCode());
        final java.lang.Object $cssClass = this.getCssClass();
        result = result * PRIME + ($cssClass == null ? 43 : $cssClass.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DictOptionView(label=" + this.getLabel() + ", value=" + this.getValue() + ", defaultFlag=" + this.getDefaultFlag() + ", cssClass=" + this.getCssClass() + ")";
    }
}
