package com.omni.scaffolding.modules.system.dto.dept;

import java.util.ArrayList;
import java.util.List;

/**
 * 部门树节点读模型。
 */
public class DeptView {
    /**
     * 部门 ID。
     */
    private Long id;
    /**
     * 父部门 ID，根为 0。
     */
    private Long parentId;
    /**
     * 部门名称。
     */
    private String name;
    /**
     * 排序。
     */
    private Integer sort;
    /**
     * 祖先路径，如 0,1。
     */
    private String ancestors;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 直属该部门的用户数（未删除用户）。
     */
    private Long userCount;
    /**
     * 子部门。
     */
    private List<DeptView> children = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public DeptView() {
    }

    /**
     * 部门 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 父部门 ID，根为 0。
     */
    public Long getParentId() {
        return this.parentId;
    }

    /**
     * 部门名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 排序。
     */
    public Integer getSort() {
        return this.sort;
    }

    /**
     * 祖先路径，如 0,1。
     */
    public String getAncestors() {
        return this.ancestors;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 直属该部门的用户数（未删除用户）。
     */
    public Long getUserCount() {
        return this.userCount;
    }

    /**
     * 子部门。
     */
    public List<DeptView> getChildren() {
        return this.children;
    }

    /**
     * 部门 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 父部门 ID，根为 0。
     */
    public void setParentId(final Long parentId) {
        this.parentId = parentId;
    }

    /**
     * 部门名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 排序。
     */
    public void setSort(final Integer sort) {
        this.sort = sort;
    }

    /**
     * 祖先路径，如 0,1。
     */
    public void setAncestors(final String ancestors) {
        this.ancestors = ancestors;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 直属该部门的用户数（未删除用户）。
     */
    public void setUserCount(final Long userCount) {
        this.userCount = userCount;
    }

    /**
     * 子部门。
     */
    public void setChildren(final List<DeptView> children) {
        this.children = children;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DeptView)) return false;
        final DeptView other = (DeptView) o;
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
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$userCount = this.getUserCount();
        final java.lang.Object other$userCount = other.getUserCount();
        if (this$userCount == null ? other$userCount != null : !this$userCount.equals(other$userCount)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$ancestors = this.getAncestors();
        final java.lang.Object other$ancestors = other.getAncestors();
        if (this$ancestors == null ? other$ancestors != null : !this$ancestors.equals(other$ancestors)) return false;
        final java.lang.Object this$children = this.getChildren();
        final java.lang.Object other$children = other.getChildren();
        if (this$children == null ? other$children != null : !this$children.equals(other$children)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DeptView;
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
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $userCount = this.getUserCount();
        result = result * PRIME + ($userCount == null ? 43 : $userCount.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $ancestors = this.getAncestors();
        result = result * PRIME + ($ancestors == null ? 43 : $ancestors.hashCode());
        final java.lang.Object $children = this.getChildren();
        result = result * PRIME + ($children == null ? 43 : $children.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DeptView(id=" + this.getId() + ", parentId=" + this.getParentId() + ", name=" + this.getName() + ", sort=" + this.getSort() + ", ancestors=" + this.getAncestors() + ", status=" + this.getStatus() + ", userCount=" + this.getUserCount() + ", children=" + this.getChildren() + ")";
    }
}
