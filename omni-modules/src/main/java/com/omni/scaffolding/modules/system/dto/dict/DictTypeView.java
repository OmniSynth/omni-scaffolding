package com.omni.scaffolding.modules.system.dto.dict;

/**
 * 字典类型读模型（管理端列表 / 详情）。
 */
public class DictTypeView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 类型编码。
     */
    private String code;
    /**
     * 类型名称。
     */
    private String name;
    /**
     * 备注。
     */
    private String remark;
    /**
     * 排序。
     */
    private Integer sort;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 该类型下未删除的数据条数。
     */
    private Long dataCount;

    /** 无参构造，供反序列化使用。 */
    public DictTypeView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 类型编码。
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
     * 该类型下未删除的数据条数。
     */
    public Long getDataCount() {
        return this.dataCount;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 类型编码。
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
     * 该类型下未删除的数据条数。
     */
    public void setDataCount(final Long dataCount) {
        this.dataCount = dataCount;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DictTypeView)) return false;
        final DictTypeView other = (DictTypeView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$dataCount = this.getDataCount();
        final java.lang.Object other$dataCount = other.getDataCount();
        if (this$dataCount == null ? other$dataCount != null : !this$dataCount.equals(other$dataCount)) return false;
        final java.lang.Object this$code = this.getCode();
        final java.lang.Object other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DictTypeView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $dataCount = this.getDataCount();
        result = result * PRIME + ($dataCount == null ? 43 : $dataCount.hashCode());
        final java.lang.Object $code = this.getCode();
        result = result * PRIME + ($code == null ? 43 : $code.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DictTypeView(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", remark=" + this.getRemark() + ", sort=" + this.getSort() + ", status=" + this.getStatus() + ", dataCount=" + this.getDataCount() + ")";
    }
}
