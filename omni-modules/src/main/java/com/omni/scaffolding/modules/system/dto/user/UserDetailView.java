package com.omni.scaffolding.modules.system.dto.user;

import com.omni.scaffolding.common.desensitize.Desensitize;
import com.omni.scaffolding.common.desensitize.DesensitizeType;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户读模型：含部门、岗位、角色、权限，由 MyBatis 组装，非 JPA Entity。
 *
 * <p>姓名/手机/邮箱在 JSON 输出时默认脱敏；详情编辑接口可通过 {@code @WithoutDesensitize} 返回明文。
 */
public class UserDetailView {
    /**
     * 用户 ID。
     */
    private Long id;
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
    @Desensitize(type = DesensitizeType.NAME)
    private String realName;
    /**
     * 手机号。
     */
    @Desensitize(type = DesensitizeType.MOBILE)
    private String mobile;
    /**
     * 邮箱。
     */
    @Desensitize(type = DesensitizeType.EMAIL)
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
     * 所属部门名称（联查）。
     */
    private String deptName;
    /**
     * 是否启用。
     */
    private Boolean enabled;
    /**
     * 岗位 ID 列表。
     */
    private List<Long> postIds = new ArrayList<>();
    /**
     * 岗位名称列表。
     */
    private List<String> posts = new ArrayList<>();
    /**
     * 角色 ID 列表。
     */
    private List<Long> roleIds = new ArrayList<>();
    /**
     * 角色名称列表（展示用）。
     */
    private List<String> roles = new ArrayList<>();
    /**
     * 权限编码列表。
     */
    private List<String> permissions = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public UserDetailView() {
    }

    /**
     * 用户 ID。
     */
    public Long getId() {
        return this.id;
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
     * 所属部门名称（联查）。
     */
    public String getDeptName() {
        return this.deptName;
    }

    /**
     * 是否启用。
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * 岗位 ID 列表。
     */
    public List<Long> getPostIds() {
        return this.postIds;
    }

    /**
     * 岗位名称列表。
     */
    public List<String> getPosts() {
        return this.posts;
    }

    /**
     * 角色 ID 列表。
     */
    public List<Long> getRoleIds() {
        return this.roleIds;
    }

    /**
     * 角色名称列表（展示用）。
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
     * 用户 ID。
     */
    public void setId(final Long id) {
        this.id = id;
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
     * 所属部门名称（联查）。
     */
    public void setDeptName(final String deptName) {
        this.deptName = deptName;
    }

    /**
     * 是否启用。
     */
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 岗位 ID 列表。
     */
    public void setPostIds(final List<Long> postIds) {
        this.postIds = postIds;
    }

    /**
     * 岗位名称列表。
     */
    public void setPosts(final List<String> posts) {
        this.posts = posts;
    }

    /**
     * 角色 ID 列表。
     */
    public void setRoleIds(final List<Long> roleIds) {
        this.roleIds = roleIds;
    }

    /**
     * 角色名称列表（展示用）。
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof UserDetailView)) return false;
        final UserDetailView other = (UserDetailView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$avatarFileId = this.getAvatarFileId();
        final java.lang.Object other$avatarFileId = other.getAvatarFileId();
        if (this$avatarFileId == null ? other$avatarFileId != null : !this$avatarFileId.equals(other$avatarFileId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$enabled = this.getEnabled();
        final java.lang.Object other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !this$enabled.equals(other$enabled)) return false;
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
        final java.lang.Object this$postIds = this.getPostIds();
        final java.lang.Object other$postIds = other.getPostIds();
        if (this$postIds == null ? other$postIds != null : !this$postIds.equals(other$postIds)) return false;
        final java.lang.Object this$posts = this.getPosts();
        final java.lang.Object other$posts = other.getPosts();
        if (this$posts == null ? other$posts != null : !this$posts.equals(other$posts)) return false;
        final java.lang.Object this$roleIds = this.getRoleIds();
        final java.lang.Object other$roleIds = other.getRoleIds();
        if (this$roleIds == null ? other$roleIds != null : !this$roleIds.equals(other$roleIds)) return false;
        final java.lang.Object this$roles = this.getRoles();
        final java.lang.Object other$roles = other.getRoles();
        if (this$roles == null ? other$roles != null : !this$roles.equals(other$roles)) return false;
        final java.lang.Object this$permissions = this.getPermissions();
        final java.lang.Object other$permissions = other.getPermissions();
        if (this$permissions == null ? other$permissions != null : !this$permissions.equals(other$permissions)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof UserDetailView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $avatarFileId = this.getAvatarFileId();
        result = result * PRIME + ($avatarFileId == null ? 43 : $avatarFileId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $enabled = this.getEnabled();
        result = result * PRIME + ($enabled == null ? 43 : $enabled.hashCode());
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
        final java.lang.Object $postIds = this.getPostIds();
        result = result * PRIME + ($postIds == null ? 43 : $postIds.hashCode());
        final java.lang.Object $posts = this.getPosts();
        result = result * PRIME + ($posts == null ? 43 : $posts.hashCode());
        final java.lang.Object $roleIds = this.getRoleIds();
        result = result * PRIME + ($roleIds == null ? 43 : $roleIds.hashCode());
        final java.lang.Object $roles = this.getRoles();
        result = result * PRIME + ($roles == null ? 43 : $roles.hashCode());
        final java.lang.Object $permissions = this.getPermissions();
        result = result * PRIME + ($permissions == null ? 43 : $permissions.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "UserDetailView(id=" + this.getId() + ", username=" + this.getUsername() + ", nickname=" + this.getNickname() + ", realName=" + this.getRealName() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", avatarFileId=" + this.getAvatarFileId() + ", avatarUrl=" + this.getAvatarUrl() + ", deptId=" + this.getDeptId() + ", deptName=" + this.getDeptName() + ", enabled=" + this.getEnabled() + ", postIds=" + this.getPostIds() + ", posts=" + this.getPosts() + ", roleIds=" + this.getRoleIds() + ", roles=" + this.getRoles() + ", permissions=" + this.getPermissions() + ")";
    }
}
