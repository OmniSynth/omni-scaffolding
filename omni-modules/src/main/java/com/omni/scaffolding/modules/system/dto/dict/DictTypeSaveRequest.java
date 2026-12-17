package com.omni.scaffolding.modules.system.dto.dict;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改字典类型请求。
 */
public class DictTypeSaveRequest {
    /**
     * 类型编码，必填。
     */
    @NotBlank(message = "字典编码不能为空")
    @Size(max = 64, message = "字典编码长度不能超过 64")
    private String code;
    /**
     * 类型名称，必填。
     */
    @NotBlank(message = "字典名称不能为空")
    @Size(max = 64, message = "字典名称长度不能超过 64")
    private String name;
    /**
     * 备注，可空。
     */
    @Size(max = 255, message = "备注长度不能超过 255")
    private String remark;
    /**
     * 排序，必填。
     */
    @NotNull(message = "排序不能为空")
    private Integer sort;
    /**
     * 是否启用，默认启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status = true;

    /** 无参构造，供反序列化使用。 */
    public DictTypeSaveRequest() {
    }

    /**
     * 类型编码，必填。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 类型名称，必填。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 备注，可空。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 排序，必填。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 是否启用，默认启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 类型编码，必填。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 类型名称，必填。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 备注，可空。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 排序，必填。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 是否启用，默认启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DictTypeSaveRequest)) return false;
        final DictTypeSaveRequest other = (DictTypeSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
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
        return other instanceof DictTypeSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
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
        return "DictTypeSaveRequest(code=" + this.getCode() + ", name=" + this.getName() + ", remark=" + this.getRemark() + ", sort=" + this.getSort() + ", status=" + this.getStatus() + ")";
    }
}
