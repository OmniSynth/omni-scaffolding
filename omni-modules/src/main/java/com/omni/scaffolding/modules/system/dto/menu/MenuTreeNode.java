package com.omni.scaffolding.modules.system.dto.menu;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单树节点（管理端完整树或侧栏 DIR/MENU）。
 */
public class MenuTreeNode {
    /**
     * 菜单 ID。
     */
    private Long id;
    /**
     * 父节点 ID。
     */
    private Long parentId;
    /**
     * DIR / MENU / BUTTON。
     */
    private String type;
    /**
     * 显示名称。
     */
    private String name;
    /**
     * 路由 path。
     */
    private String path;
    /**
     * 前端组件路径（可选）。
     */
    private String component;
    /**
     * 图标（可选）。
     */
    private String icon;
    /**
     * 权限码（按钮/菜单可见性）。
     */
    private String perms;
    /**
     * 排序。
     */
    private Integer sort;
    /**
     * 是否侧栏可见。
     */
    private Boolean visible;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 子节点。
     */
    private List<MenuTreeNode> children = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public MenuTreeNode() {
    }

    /**
     * 菜单 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 父节点 ID。
     */
    public Long getParentId() {
        return this.parentId;
    }

    /**
     * DIR / MENU / BUTTON。
     */
    public String getType() {
        return this.type;
    }

    /**
     * 显示名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 路由 path。
     */
    public String getPath() {
        return this.path;
    }

    /**
     * 前端组件路径（可选）。
     */
    public String getComponent() {
        return this.component;
    }

    /**
     * 图标（可选）。
     */
    public String getIcon() {
        return this.icon;
    }

    /**
     * 权限码（按钮/菜单可见性）。
     */
    public String getPerms() {
        return this.perms;
    }

    /**
     * 排序。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 是否侧栏可见。
     */
    public Boolean getVisible() {
        return this.visible;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 子节点。
     */
    public List<MenuTreeNode> getChildren() {
        return this.children;
    }

    /**
     * 菜单 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 父节点 ID。
     */
    public void setParentId(final Long parentId) {
        this.parentId = parentId;
    }

    /**
     * DIR / MENU / BUTTON。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 显示名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 路由 path。
     */
    public void setPath(final String path) {
        this.path = path;
    }

    /**
     * 前端组件路径（可选）。
     */
    public void setComponent(final String component) {
        this.component = component;
    }

    /**
     * 图标（可选）。
     */
    public void setIcon(final String icon) {
        this.icon = icon;
    }

    /**
     * 权限码（按钮/菜单可见性）。
     */
    public void setPerms(final String perms) {
        this.perms = perms;
    }

    /**
     * 排序。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 是否侧栏可见。
     */
    public void setVisible(final Boolean visible) {
        this.visible = visible;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 子节点。
     */
    public void setChildren(final List<MenuTreeNode> children) {
        this.children = children;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MenuTreeNode)) return false;
        final MenuTreeNode other = (MenuTreeNode) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$parentId = this.getParentId();
        final java.lang.Object other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !this$parentId.equals(other$parentId)) return false;
        final java.lang.Object this$sort = this.getSort();
        final java.lang.Object other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !this$sort.equals(other$sort)) return false;
        final java.lang.Object this$visible = this.getVisible();
        final java.lang.Object other$visible = other.getVisible();
        if (this$visible == null ? other$visible != null : !this$visible.equals(other$visible)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$path = this.getPath();
        final java.lang.Object other$path = other.getPath();
        if (this$path == null ? other$path != null : !this$path.equals(other$path)) return false;
        final java.lang.Object this$component = this.getComponent();
        final java.lang.Object other$component = other.getComponent();
        if (this$component == null ? other$component != null : !this$component.equals(other$component)) return false;
        final java.lang.Object this$icon = this.getIcon();
        final java.lang.Object other$icon = other.getIcon();
        if (this$icon == null ? other$icon != null : !this$icon.equals(other$icon)) return false;
        final java.lang.Object this$perms = this.getPerms();
        final java.lang.Object other$perms = other.getPerms();
        if (this$perms == null ? other$perms != null : !this$perms.equals(other$perms)) return false;
        final java.lang.Object this$children = this.getChildren();
        final java.lang.Object other$children = other.getChildren();
        if (this$children == null ? other$children != null : !this$children.equals(other$children)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MenuTreeNode;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $parentId = this.getParentId();
        result = result * PRIME + ($parentId == null ? 43 : $parentId.hashCode());
        final java.lang.Object $sort = this.getSort();
        result = result * PRIME + ($sort == null ? 43 : $sort.hashCode());
        final java.lang.Object $visible = this.getVisible();
        result = result * PRIME + ($visible == null ? 43 : $visible.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $path = this.getPath();
        result = result * PRIME + ($path == null ? 43 : $path.hashCode());
        final java.lang.Object $component = this.getComponent();
        result = result * PRIME + ($component == null ? 43 : $component.hashCode());
        final java.lang.Object $icon = this.getIcon();
        result = result * PRIME + ($icon == null ? 43 : $icon.hashCode());
        final java.lang.Object $perms = this.getPerms();
        result = result * PRIME + ($perms == null ? 43 : $perms.hashCode());
        final java.lang.Object $children = this.getChildren();
        result = result * PRIME + ($children == null ? 43 : $children.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MenuTreeNode(id=" + this.getId() + ", parentId=" + this.getParentId() + ", type=" + this.getType() + ", name=" + this.getName() + ", path=" + this.getPath() + ", component=" + this.getComponent() + ", icon=" + this.getIcon() + ", perms=" + this.getPerms() + ", sort=" + this.getSort() + ", visible=" + this.getVisible() + ", status=" + this.getStatus() + ", children=" + this.getChildren() + ")";
    }
}
