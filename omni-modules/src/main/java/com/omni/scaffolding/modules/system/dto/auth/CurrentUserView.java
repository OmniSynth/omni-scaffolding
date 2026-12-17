package com.omni.scaffolding.modules.system.dto.auth;

import com.omni.scaffolding.modules.system.dto.menu.MenuTreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * 当前登录用户资料 + 侧栏菜单树（{@code GET /api/auth/me}）。
 *
 * <p>供顶栏头像、个人中心与动态路由权限使用；本人资料接口返回明文（不脱敏）。
 */
public class CurrentUserView {
    /**
     * 用户 ID。
     */
    private Long userId;
    /**
     * 当前访问令牌 jti（用于在线用户页识别本会话）。
     */
    private String jti;
    /**
     * 登录用户名。
     */
    private String username;
    /**
     * 显示昵称。
     */
    private String nickname;
    /**
     * 真实姓名。
     */
    private String realName;
    /**
     * 手机号。
     */
    private String mobile;
    /**
     * 邮箱。
     */
    private String email;
    /**
     * 性别：UNKNOWN / MALE / FEMALE。
     */
    private String gender;
    /**
     * 头像文件 ID。
     */
    private Long avatarFileId;
    /**
     * 短时头像预览 URL（服务端签发，可直接用于 img src）。
     */
    private String avatarUrl;
    /**
     * 所属部门 ID。
     */
    private Long deptId;
    /**
     * 所属部门名称。
     */
    private String deptName;
    /**
     * 岗位名称列表。
     */
    private List<String> posts = new ArrayList<>();
    /**
     * 有效数据范围。
     */
    private String dataScope;
    /**
     * 角色编码列表。
     */
    private List<String> roles = new ArrayList<>();
    /**
     * 权限编码列表。
     */
    private List<String> permissions = new ArrayList<>();
    /**
     * 是否开启动态权限（前端据此决定是否在路由切换时刷新 /me）。
     */
    private boolean dynamicPermission;
    /**
     * 是否需要强制修改密码。
     */
    private boolean mustChangePwd;
    /**
     * 侧栏菜单树（仅 DIR/MENU 且可见启用），不含 BUTTON。
     */
    private List<MenuTreeNode> menus = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public CurrentUserView() {
    }

    /**
     * 用户 ID。
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * 当前访问令牌 jti（用于在线用户页识别本会话）。
     */
    public String getJti() {
        return this.jti;
    }

    /**
     * 登录用户名。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 显示昵称。
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * 真实姓名。
     */
    public String getRealName() {
        return this.realName;
    }

    /**
     * 手机号。
     */
    public String getMobile() {
        return this.mobile;
    }

    /**
     * 邮箱。
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * 性别：UNKNOWN / MALE / FEMALE。
     */
    public String getGender() {
        return this.gender;
    }

    /**
     * 头像文件 ID。
     */
    public Long getAvatarFileId() {
        return this.avatarFileId;
    }

    /**
     * 短时头像预览 URL（服务端签发，可直接用于 img src）。
     */
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    /**
     * 所属部门 ID。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 所属部门名称。
     */
    public String getDeptName() {
        return this.deptName;
    }

    /**
     * 岗位名称列表。
     */
    public List<String> getPosts() {
        return this.posts;
    }

    /**
     * 有效数据范围。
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
     * 权限编码列表。
     */
    public List<String> getPermissions() {
        return this.permissions;
    }

    /**
     * 是否开启动态权限（前端据此决定是否在路由切换时刷新 /me）。
     */
    public boolean isDynamicPermission() {
        return this.dynamicPermission;
    }

    /**
     * 是否需要强制修改密码。
     */
    public boolean isMustChangePwd() {
        return this.mustChangePwd;
    }

    /**
     * 侧栏菜单树（仅 DIR/MENU 且可见启用），不含 BUTTON。
     */
    public List<MenuTreeNode> getMenus() {
        return this.menus;
    }

    /**
     * 用户 ID。
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * 当前访问令牌 jti（用于在线用户页识别本会话）。
     */
    public void setJti(final String jti) {
        this.jti = jti;
    }

    /**
     * 登录用户名。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 显示昵称。
     */
    public void setNickname(final String nickname) {
        this.nickname = nickname;
    }

    /**
     * 真实姓名。
     */
    public void setRealName(final String realName) {
        this.realName = realName;
    }

    /**
     * 手机号。
     */
    public void setMobile(final String mobile) {
        this.mobile = mobile;
    }

    /**
     * 邮箱。
     */
    public void setEmail(final String email) {
        this.email = email;
    }

    /**
     * 性别：UNKNOWN / MALE / FEMALE。
     */
    public void setGender(final String gender) {
        this.gender = gender;
    }

    /**
     * 头像文件 ID。
     */
    public void setAvatarFileId(final Long avatarFileId) {
        this.avatarFileId = avatarFileId;
    }

    /**
     * 短时头像预览 URL（服务端签发，可直接用于 img src）。
     */
    public void setAvatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    /**
     * 所属部门 ID。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 所属部门名称。
     */
    public void setDeptName(final String deptName) {
        this.deptName = deptName;
    }

    /**
     * 岗位名称列表。
     */
    public void setPosts(final List<String> posts) {
        this.posts = posts;
    }

    /**
     * 有效数据范围。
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
     * 权限编码列表。
     */
    public void setPermissions(final List<String> permissions) {
        this.permissions = permissions;
    }

    /**
     * 是否开启动态权限（前端据此决定是否在路由切换时刷新 /me）。
     */
    public void setDynamicPermission(final boolean dynamicPermission) {
        this.dynamicPermission = dynamicPermission;
    }

    /**
     * 是否需要强制修改密码。
     */
    public void setMustChangePwd(final boolean mustChangePwd) {
        this.mustChangePwd = mustChangePwd;
    }

    /**
     * 侧栏菜单树（仅 DIR/MENU 且可见启用），不含 BUTTON。
     */
    public void setMenus(final List<MenuTreeNode> menus) {
        this.menus = menus;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof CurrentUserView)) return false;
        final CurrentUserView other = (CurrentUserView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isDynamicPermission() != other.isDynamicPermission()) return false;
        if (this.isMustChangePwd() != other.isMustChangePwd()) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$avatarFileId = this.getAvatarFileId();
        final java.lang.Object other$avatarFileId = other.getAvatarFileId();
        if (this$avatarFileId == null ? other$avatarFileId != null : !this$avatarFileId.equals(other$avatarFileId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$jti = this.getJti();
        final java.lang.Object other$jti = other.getJti();
        if (this$jti == null ? other$jti != null : !this$jti.equals(other$jti)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$nickname = this.getNickname();
        final java.lang.Object other$nickname = other.getNickname();
        if (this$nickname == null ? other$nickname != null : !this$nickname.equals(other$nickname)) return false;
        final java.lang.Object this$realName = this.getRealName();
        final java.lang.Object other$realName = other.getRealName();
        if (this$realName == null ? other$realName != null : !this$realName.equals(other$realName)) return false;
        final java.lang.Object this$mobile = this.getMobile();
        final java.lang.Object other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) return false;
        final java.lang.Object this$email = this.getEmail();
        final java.lang.Object other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) return false;
        final java.lang.Object this$gender = this.getGender();
        final java.lang.Object other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !this$gender.equals(other$gender)) return false;
        final java.lang.Object this$avatarUrl = this.getAvatarUrl();
        final java.lang.Object other$avatarUrl = other.getAvatarUrl();
        if (this$avatarUrl == null ? other$avatarUrl != null : !this$avatarUrl.equals(other$avatarUrl)) return false;
        final java.lang.Object this$deptName = this.getDeptName();
        final java.lang.Object other$deptName = other.getDeptName();
        if (this$deptName == null ? other$deptName != null : !this$deptName.equals(other$deptName)) return false;
        final java.lang.Object this$posts = this.getPosts();
        final java.lang.Object other$posts = other.getPosts();
        if (this$posts == null ? other$posts != null : !this$posts.equals(other$posts)) return false;
        final java.lang.Object this$dataScope = this.getDataScope();
        final java.lang.Object other$dataScope = other.getDataScope();
        if (this$dataScope == null ? other$dataScope != null : !this$dataScope.equals(other$dataScope)) return false;
        final java.lang.Object this$roles = this.getRoles();
        final java.lang.Object other$roles = other.getRoles();
        if (this$roles == null ? other$roles != null : !this$roles.equals(other$roles)) return false;
        final java.lang.Object this$permissions = this.getPermissions();
        final java.lang.Object other$permissions = other.getPermissions();
        if (this$permissions == null ? other$permissions != null : !this$permissions.equals(other$permissions)) return false;
        final java.lang.Object this$menus = this.getMenus();
        final java.lang.Object other$menus = other.getMenus();
        if (this$menus == null ? other$menus != null : !this$menus.equals(other$menus)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof CurrentUserView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isDynamicPermission() ? 79 : 97);
        result = result * PRIME + (this.isMustChangePwd() ? 79 : 97);
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $avatarFileId = this.getAvatarFileId();
        result = result * PRIME + ($avatarFileId == null ? 43 : $avatarFileId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $jti = this.getJti();
        result = result * PRIME + ($jti == null ? 43 : $jti.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $nickname = this.getNickname();
        result = result * PRIME + ($nickname == null ? 43 : $nickname.hashCode());
        final java.lang.Object $realName = this.getRealName();
        result = result * PRIME + ($realName == null ? 43 : $realName.hashCode());
        final java.lang.Object $mobile = this.getMobile();
        result = result * PRIME + ($mobile == null ? 43 : $mobile.hashCode());
        final java.lang.Object $email = this.getEmail();
        result = result * PRIME + ($email == null ? 43 : $email.hashCode());
        final java.lang.Object $gender = this.getGender();
        result = result * PRIME + ($gender == null ? 43 : $gender.hashCode());
        final java.lang.Object $avatarUrl = this.getAvatarUrl();
        result = result * PRIME + ($avatarUrl == null ? 43 : $avatarUrl.hashCode());
        final java.lang.Object $deptName = this.getDeptName();
        result = result * PRIME + ($deptName == null ? 43 : $deptName.hashCode());
        final java.lang.Object $posts = this.getPosts();
        result = result * PRIME + ($posts == null ? 43 : $posts.hashCode());
        final java.lang.Object $dataScope = this.getDataScope();
        result = result * PRIME + ($dataScope == null ? 43 : $dataScope.hashCode());
        final java.lang.Object $roles = this.getRoles();
        result = result * PRIME + ($roles == null ? 43 : $roles.hashCode());
        final java.lang.Object $permissions = this.getPermissions();
        result = result * PRIME + ($permissions == null ? 43 : $permissions.hashCode());
        final java.lang.Object $menus = this.getMenus();
        result = result * PRIME + ($menus == null ? 43 : $menus.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CurrentUserView(userId=" + this.getUserId() + ", jti=" + this.getJti() + ", username=" + this.getUsername() + ", nickname=" + this.getNickname() + ", realName=" + this.getRealName() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", avatarFileId=" + this.getAvatarFileId() + ", avatarUrl=" + this.getAvatarUrl() + ", deptId=" + this.getDeptId() + ", deptName=" + this.getDeptName() + ", posts=" + this.getPosts() + ", dataScope=" + this.getDataScope() + ", roles=" + this.getRoles() + ", permissions=" + this.getPermissions() + ", dynamicPermission=" + this.isDynamicPermission() + ", mustChangePwd=" + this.isMustChangePwd() + ", menus=" + this.getMenus() + ")";
    }
}
