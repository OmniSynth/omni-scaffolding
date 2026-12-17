package com.omni.scaffolding.modules.system.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;

/**
 * 角色导出行。
 */
@ExcelSheet("角色数据")
public class RoleExportRow {
    /**
     * 角色ID
     */
    @ExcelColumn(name = "角色ID", order = 1, width = 12)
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
     * 数据范围
     */
    @ExcelColumn(name = "数据范围", order = 4, width = 16)
    private String dataScope;
    /**
     * 状态
     */
    @ExcelColumn(name = "状态", order = 5, width = 8)
    private String status;
    /**
     * 用户数
     */
    @ExcelColumn(name = "用户数", order = 6, width = 10)
    private Long userCount;
    /**
     * 菜单数
     */
    @ExcelColumn(name = "菜单数", order = 7, width = 10)
    private Integer menuCount;

    /** 无参构造，供反序列化使用。 */
    public RoleExportRow() {
    }

    /**
     * 角色ID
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
     * 数据范围
     */
    public String getDataScope() {
        return this.dataScope;
    }

    /**
     * 状态
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 用户数
     */
    public Long getUserCount() {
        return this.userCount;
    }

    /**
     * 菜单数
     */
    public Integer getMenuCount() {
        return this.menuCount;
    }

    /**
     * 角色ID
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
     * 数据范围
     */
    public void setDataScope(final String dataScope) {
        this.dataScope = dataScope;
    }

    /**
     * 状态
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    /**
     * 用户数
     */
    public void setUserCount(final Long userCount) {
        this.userCount = userCount;
    }

    /**
     * 菜单数
     */
    public void setMenuCount(final Integer menuCount) {
        this.menuCount = menuCount;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RoleExportRow)) return false;
        final RoleExportRow other = (RoleExportRow) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$userCount = this.getUserCount();
        final java.lang.Object other$userCount = other.getUserCount();
        if (this$userCount == null ? other$userCount != null : !this$userCount.equals(other$userCount)) return false;
        final java.lang.Object this$menuCount = this.getMenuCount();
        final java.lang.Object other$menuCount = other.getMenuCount();
        if (this$menuCount == null ? other$menuCount != null : !this$menuCount.equals(other$menuCount)) return false;
        final java.lang.Object this$code = this.getCode();
        final java.lang.Object other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$dataScope = this.getDataScope();
        final java.lang.Object other$dataScope = other.getDataScope();
        if (this$dataScope == null ? other$dataScope != null : !this$dataScope.equals(other$dataScope)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RoleExportRow;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $userCount = this.getUserCount();
        result = result * PRIME + ($userCount == null ? 43 : $userCount.hashCode());
        final java.lang.Object $menuCount = this.getMenuCount();
        result = result * PRIME + ($menuCount == null ? 43 : $menuCount.hashCode());
        final java.lang.Object $code = this.getCode();
        result = result * PRIME + ($code == null ? 43 : $code.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $dataScope = this.getDataScope();
        result = result * PRIME + ($dataScope == null ? 43 : $dataScope.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RoleExportRow(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", dataScope=" + this.getDataScope() + ", status=" + this.getStatus() + ", userCount=" + this.getUserCount() + ", menuCount=" + this.getMenuCount() + ")";
    }
}
