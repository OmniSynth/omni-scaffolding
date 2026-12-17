package com.omni.scaffolding.modules.system.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

/**
 * 创建 / 修改角色请求体。
 */
public class RoleSaveRequest {
    /**
     * 角色编码，全局唯一。
     */
    @NotBlank(message = "角色编码不能为空")
    @Size(max = 64, message = "角色编码长度不能超过 64")
    private String code;
    /**
     * 显示名称。
     */
    @NotBlank(message = "角色名称不能为空")
    @Size(max = 64, message = "角色名称长度不能超过 64")
    private String name;
    /**
     * 数据范围：ALL / DEPT_AND_CHILD / DEPT / SELF。
     */
    @NotBlank(message = "数据范围不能为空")
    private String dataScope;
    /**
     * 是否启用，默认 true。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status = true;
    /**
     * 菜单 ID 列表（含半选父节点，前端一并提交）。
     */
    @NotNull(message = "菜单不能为空")
    private List<Long> menuIds = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public RoleSaveRequest() {
    }

    /**
     * 角色编码，全局唯一。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 显示名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 数据范围：ALL / DEPT_AND_CHILD / DEPT / SELF。
     */
    public String getDataScope() {
        return this.dataScope;
    }

    /**
     * 是否启用，默认 true。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 菜单 ID 列表（含半选父节点，前端一并提交）。
     */
    public List<Long> getMenuIds() {
        return this.menuIds;
    }

    /**
     * 角色编码，全局唯一。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 显示名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 数据范围：ALL / DEPT_AND_CHILD / DEPT / SELF。
     */
    public void setDataScope(final String dataScope) {
        this.dataScope = dataScope;
    }

    /**
     * 是否启用，默认 true。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 菜单 ID 列表（含半选父节点，前端一并提交）。
     */
    public void setMenuIds(final List<Long> menuIds) {
        this.menuIds = menuIds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RoleSaveRequest)) return false;
        final RoleSaveRequest other = (RoleSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$code = this.getCode();
        final java.lang.Object other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$dataScope = this.getDataScope();
        final java.lang.Object other$dataScope = other.getDataScope();
        if (this$dataScope == null ? other$dataScope != null : !this$dataScope.equals(other$dataScope)) return false;
        final java.lang.Object this$menuIds = this.getMenuIds();
        final java.lang.Object other$menuIds = other.getMenuIds();
        if (this$menuIds == null ? other$menuIds != null : !this$menuIds.equals(other$menuIds)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof RoleSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $code = this.getCode();
        result = result * PRIME + ($code == null ? 43 : $code.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $dataScope = this.getDataScope();
        result = result * PRIME + ($dataScope == null ? 43 : $dataScope.hashCode());
        final java.lang.Object $menuIds = this.getMenuIds();
        result = result * PRIME + ($menuIds == null ? 43 : $menuIds.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "RoleSaveRequest(code=" + this.getCode() + ", name=" + this.getName() + ", dataScope=" + this.getDataScope() + ", status=" + this.getStatus() + ", menuIds=" + this.getMenuIds() + ")";
    }
}
