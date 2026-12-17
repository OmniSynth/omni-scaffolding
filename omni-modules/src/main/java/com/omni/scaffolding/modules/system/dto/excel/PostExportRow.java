package com.omni.scaffolding.modules.system.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;

/**
 * 岗位导出行。
 */
@ExcelSheet("岗位数据")
public class PostExportRow {
    /**
     * 岗位ID
     */
    @ExcelColumn(name = "岗位ID", order = 1, width = 12)
    private Long id;
    /**
     * 编码
     */
    @ExcelColumn(name = "编码", order = 2, width = 16)
    private String code;
    /**
     * 名称
     */
    @ExcelColumn(name = "名称", order = 3, width = 16)
    private String name;
    /**
     * 排序
     */
    @ExcelColumn(name = "排序", order = 4, width = 8)
    private Integer sort;
    /**
     * 状态
     */
    @ExcelColumn(name = "状态", order = 5, width = 8)
    private String status;

    /** 无参构造，供反序列化使用。 */
    public PostExportRow() {
    }

    /**
     * 岗位ID
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 编码
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 名称
     */
    public String getName() {
        return this.name;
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
     * 岗位ID
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 编码
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 名称
     */
    public void setName(final String name) {
        this.name = name;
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof PostExportRow)) return false;
        final PostExportRow other = (PostExportRow) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$code = this.getCode();
        final java.lang.Object other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof PostExportRow;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $code = this.getCode();
        result = result * PRIME + ($code == null ? 43 : $code.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "PostExportRow(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", sort=" + this.getSort() + ", status=" + this.getStatus() + ")";
    }
}
