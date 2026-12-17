package com.omni.scaffolding.modules.system.dto.auth;

import java.util.List;

/**
 * 登录成功响应。
 */
public class LoginResponse {
    /**
     * JWT 访问令牌。
     */
    private String accessToken;
    /**
     * Token 类型，固定 Bearer。
     */
    private String tokenType;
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
     * 有效数据范围（多角色合并后），如 ALL / SELF。
     */
    private String dataScope;
    /**
     * 角色编码列表。
     */
    private List<String> roles;
    /**
     * 权限编码列表（来自菜单 perms）。
     */
    private List<String> permissions;
    /**
     * 是否需要强制修改密码。
     */
    private boolean mustChangePwd;

    /**
     * JWT 访问令牌。
     */
    public String getAccessToken() {
        return this.accessToken;
    }

    /**
     * Token 类型，固定 Bearer。
     */
    public String getTokenType() {
        return this.tokenType;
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
     * 有效数据范围（多角色合并后），如 ALL / SELF。
     */
    public String getDataScope() {
        return this.dataScope;
    }

    /**
     * 角色编码列表。
     */
    public List<String> getRoles() {
        return this.roles;
    }

    /**
     * 权限编码列表（来自菜单 perms）。
     */
    public List<String> getPermissions() {
        return this.permissions;
    }

    /**
     * 是否需要强制修改密码。
     */
    public boolean isMustChangePwd() {
        return this.mustChangePwd;
    }

    /**
     * JWT 访问令牌。
     */
    public void setAccessToken(final String accessToken) {
        this.accessToken = accessToken;
    }

    /**
     * Token 类型，固定 Bearer。
     */
    public void setTokenType(final String tokenType) {
        this.tokenType = tokenType;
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
     * 有效数据范围（多角色合并后），如 ALL / SELF。
     */
    public void setDataScope(final String dataScope) {
        this.dataScope = dataScope;
    }

    /**
     * 角色编码列表。
     */
    public void setRoles(final List<String> roles) {
        this.roles = roles;
    }

    /**
     * 权限编码列表（来自菜单 perms）。
     */
    public void setPermissions(final List<String> permissions) {
        this.permissions = permissions;
    }

    /**
     * 是否需要强制修改密码。
     */
    public void setMustChangePwd(final boolean mustChangePwd) {
        this.mustChangePwd = mustChangePwd;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof LoginResponse)) return false;
        final LoginResponse other = (LoginResponse) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isMustChangePwd() != other.isMustChangePwd()) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$accessToken = this.getAccessToken();
        final java.lang.Object other$accessToken = other.getAccessToken();
        if (this$accessToken == null ? other$accessToken != null : !this$accessToken.equals(other$accessToken)) return false;
        final java.lang.Object this$tokenType = this.getTokenType();
        final java.lang.Object other$tokenType = other.getTokenType();
        if (this$tokenType == null ? other$tokenType != null : !this$tokenType.equals(other$tokenType)) return false;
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
        return other instanceof LoginResponse;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isMustChangePwd() ? 79 : 97);
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $accessToken = this.getAccessToken();
        result = result * PRIME + ($accessToken == null ? 43 : $accessToken.hashCode());
        final java.lang.Object $tokenType = this.getTokenType();
        result = result * PRIME + ($tokenType == null ? 43 : $tokenType.hashCode());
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
        return "LoginResponse(accessToken=" + this.getAccessToken() + ", tokenType=" + this.getTokenType() + ", userId=" + this.getUserId() + ", username=" + this.getUsername() + ", deptId=" + this.getDeptId() + ", dataScope=" + this.getDataScope() + ", roles=" + this.getRoles() + ", permissions=" + this.getPermissions() + ", mustChangePwd=" + this.isMustChangePwd() + ")";
    }

    /**
     * Creates a new {@code LoginResponse} instance.
     *
     * @param accessToken JWT 访问令牌。
     * @param tokenType Token 类型，固定 Bearer。
     * @param userId 用户 ID。
     * @param username 登录用户名。
     * @param deptId 所属部门 ID。
     * @param dataScope 有效数据范围（多角色合并后），如 ALL / SELF。
     * @param roles 角色编码列表。
     * @param permissions 权限编码列表（来自菜单 perms）。
     * @param mustChangePwd 是否需要强制修改密码。
     */
    public LoginResponse(final String accessToken, final String tokenType, final Long userId, final String username, final Long deptId, final String dataScope, final List<String> roles, final List<String> permissions, final boolean mustChangePwd) {
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.userId = userId;
        this.username = username;
        this.deptId = deptId;
        this.dataScope = dataScope;
        this.roles = roles;
        this.permissions = permissions;
        this.mustChangePwd = mustChangePwd;
    }
}
