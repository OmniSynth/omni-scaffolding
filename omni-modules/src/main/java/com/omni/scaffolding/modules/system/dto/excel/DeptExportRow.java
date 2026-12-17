package com.omni.scaffolding.modules.system.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;

/**
 * 部门导出行（树扁平化）。
 */
@ExcelSheet("部门数据")
public class DeptExportRow {
    /**
     * 部门ID
     */
    @ExcelColumn(name = "部门ID", order = 1, width = 12)
    private Long id;
    /**
     * 上级部门
     */
    @ExcelColumn(name = "上级部门", order = 2, width = 16)
    private String parentName;
    /**
     * 部门名称
     */
    @ExcelColumn(name = "部门名称", order = 3, width = 18)
    private String name;
    /**
     * 排序
     */
    @ExcelColumn(name = "排序", order = 4, width = 8)
    private Integer sort;
    /**
     * 用户数
     */
    @ExcelColumn(name = "用户数", order = 5, width = 10)
    private Long userCount;
    /**
     * 状态
     */
    @ExcelColumn(name = "状态", order = 6, width = 8)
    private String status;

    /** 无参构造，供反序列化使用。 */
    public DeptExportRow() {
    }

    /**
     * 部门ID
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 上级部门
     */
    public String getParentName() {
        return this.parentName;
    }

    /**
     * 部门名称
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
     * 用户数
     */
    public Long getUserCount() {
        return this.userCount;
    }

    /**
     * 状态
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 部门ID
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 上级部门
     */
    public void setParentName(final String parentName) {
        this.parentName = parentName;
    }

    /**
     * 部门名称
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
     * 用户数
     */
    public void setUserCount(final Long userCount) {
        this.userCount = userCount;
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
        if (!(o instanceof DeptExportRow)) return false;
        final DeptExportRow other = (DeptExportRow) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$userCount = this.getUserCount();
        final java.lang.Object other$userCount = other.getUserCount();
        if (this$userCount == null ? other$userCount != null : !this$userCount.equals(other$userCount)) return false;
        final java.lang.Object this$parentName = this.getParentName();
        final java.lang.Object other$parentName = other.getParentName();
        if (this$parentName == null ? other$parentName != null : !this$parentName.equals(other$parentName)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DeptExportRow;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $userCount = this.getUserCount();
        result = result * PRIME + ($userCount == null ? 43 : $userCount.hashCode());
        final java.lang.Object $parentName = this.getParentName();
        result = result * PRIME + ($parentName == null ? 43 : $parentName.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DeptExportRow(id=" + this.getId() + ", parentName=" + this.getParentName() + ", name=" + this.getName() + ", sort=" + this.getSort() + ", userCount=" + this.getUserCount() + ", status=" + this.getStatus() + ")";
    }
}
