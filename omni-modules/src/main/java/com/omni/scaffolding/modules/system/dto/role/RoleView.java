package com.omni.scaffolding.modules.system.dto.role;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色读模型（含已分配菜单 ID）。
 */
public class RoleView {
    /**
     * 角色 ID。
     */
    private Long id;
    /**
     * 角色编码，如 ADMIN。
     */
    private String code;
    /**
     * 显示名称。
     */
    private String name;
    /**
     * 数据范围：ALL / DEPT_AND_CHILD / DEPT / SELF。
     */
    private String dataScope;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 已绑定该角色的用户数（未删除用户）。
     */
    private Long userCount;
    /**
     * 已分配菜单（含按钮）ID 列表。
     */
    private List<Long> menuIds = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public RoleView() {
    }

    /**
     * 角色 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 角色编码，如 ADMIN。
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
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 已绑定该角色的用户数（未删除用户）。
     */
    public Long getUserCount() {
        return this.userCount;
    }

    /**
     * 已分配菜单（含按钮）ID 列表。
     */
    public List<Long> getMenuIds() {
        return this.menuIds;
    }

    /**
     * 角色 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 角色编码，如 ADMIN。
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
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 已绑定该角色的用户数（未删除用户）。
     */
    public void setUserCount(final Long userCount) {
        this.userCount = userCount;
    }

    /**
     * 已分配菜单（含按钮）ID 列表。
     */
    public void setMenuIds(final List<Long> menuIds) {
        this.menuIds = menuIds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof RoleView)) return false;
        final RoleView other = (RoleView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$userCount = this.getUserCount();
        final java.lang.Object other$userCount = other.getUserCount();
        if (this$userCount == null ? other$userCount != null : !this$userCount.equals(other$userCount)) return false;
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
        return other instanceof RoleView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $userCount = this.getUserCount();
        result = result * PRIME + ($userCount == null ? 43 : $userCount.hashCode());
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
        return "RoleView(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", dataScope=" + this.getDataScope() + ", status=" + this.getStatus() + ", userCount=" + this.getUserCount() + ", menuIds=" + this.getMenuIds() + ")";
    }
}
