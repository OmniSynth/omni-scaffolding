package com.omni.scaffolding.security;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 动态权限快照：用户身份已由 JWT 证明后，从库/缓存加载的有效权限。
 */
public class DynamicPermissionSnapshot implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 用户 ID。
     */
    private Long userId;
    /**
     * 登录用户名。
     */
    private String username;
    /**
     * 所属部门 ID。
     */
    private Long deptId;
    /**
     * 有效数据范围（多角色合并后）。
     */
    private String dataScope;
    /**
     * 账号是否启用；禁用时不应建立鉴权上下文。
     */
    private boolean enabled;
    /**
     * 角色码列表。
     */
    private List<String> roles = new ArrayList<>();
    /**
     * 权限码列表。
     */
    private List<String> permissions = new ArrayList<>();

    /**
     * 构造已禁用用户的空权限快照。
     *
     * @param userId   用户 ID
     * @param username 用户名
     * @return {@code enabled=false}、数据范围为 {@code SELF} 的快照
     */
    public static DynamicPermissionSnapshot disabled(Long userId, String username) {
        return new DynamicPermissionSnapshot(userId, username, null, "SELF", false, List.of(), List.of());
    }

    /**
     * 用户 ID。
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * 登录用户名。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 所属部门 ID。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 有效数据范围（多角色合并后）。
     */
    public String getDataScope() {
        return this.dataScope;
    }

    /**
     * 账号是否启用；禁用时不应建立鉴权上下文。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 角色码列表。
     */
    public List<String> getRoles() {
        return this.roles;
    }

    /**
     * 权限码列表。
     */
    public List<String> getPermissions() {
        return this.permissions;
    }

    /**
     * 用户 ID。
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * 登录用户名。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 所属部门 ID。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 有效数据范围（多角色合并后）。
     */
    public void setDataScope(final String dataScope) {
        this.dataScope = dataScope;
    }

    /**
     * 账号是否启用；禁用时不应建立鉴权上下文。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 角色码列表。
     */
    public void setRoles(final List<String> roles) {
        this.roles = roles;
    }

    /**
     * 权限码列表。
     */
    public void setPermissions(final List<String> permissions) {
        this.permissions = permissions;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DynamicPermissionSnapshot)) return false;
        final DynamicPermissionSnapshot other = (DynamicPermissionSnapshot) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$dataScope = this.getDataScope();
        final java.lang.Object other$dataScope = other.getDataScope();
        if (this$dataScope == null ? other$dataScope != null : !this$dataScope.equals(other$dataScope)) return false;
        final java.lang.Object this$roles = this.getRoles();
        final java.lang.Object other$roles = other.getRoles();
        if (this$roles == null ? other$roles != null : !this$roles.equals(other$roles)) return false;
        final java.lang.Object this$permissions = this.getPermissions();
        final java.lang.Object other$permissions = other.getPermissions();
        if (this$permissions == null ? other$permissions != null : !this$permissions.equals(other$permissions)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DynamicPermissionSnapshot;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $dataScope = this.getDataScope();
        result = result * PRIME + ($dataScope == null ? 43 : $dataScope.hashCode());
        final java.lang.Object $roles = this.getRoles();
        result = result * PRIME + ($roles == null ? 43 : $roles.hashCode());
        final java.lang.Object $permissions = this.getPermissions();
        result = result * PRIME + ($permissions == null ? 43 : $permissions.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DynamicPermissionSnapshot(userId=" + this.getUserId() + ", username=" + this.getUsername() + ", deptId=" + this.getDeptId() + ", dataScope=" + this.getDataScope() + ", enabled=" + this.isEnabled() + ", roles=" + this.getRoles() + ", permissions=" + this.getPermissions() + ")";
    }

    public DynamicPermissionSnapshot() {
    }

    /**
     * Creates a new {@code DynamicPermissionSnapshot} instance.
     *
     * @param userId 用户 ID。
     * @param username 登录用户名。
     * @param deptId 所属部门 ID。
     * @param dataScope 有效数据范围（多角色合并后）。
     * @param enabled 账号是否启用；禁用时不应建立鉴权上下文。
     * @param roles 角色码列表。
     * @param permissions 权限码列表。
     */
    public DynamicPermissionSnapshot(final Long userId, final String username, final Long deptId, final String dataScope, final boolean enabled, final List<String> roles, final List<String> permissions) {
        this.userId = userId;
        this.username = username;
        this.deptId = deptId;
        this.dataScope = dataScope;
        this.enabled = enabled;
        this.roles = roles;
        this.permissions = permissions;
    }
}
