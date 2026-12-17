package com.omni.scaffolding.modules.system.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

/**
 * 修改用户请求体（不含用户名与密码；密码走独立重置接口）。
 */
public class UpdateUserRequest {
    /**
     * 显示昵称。
     */
    @NotBlank(message = "昵称不能为空")
    @Size(max = 64, message = "昵称长度不能超过 64")
    private String nickname;
    /**
     * 真实姓名。
     */
    @Size(max = 64, message = "真实姓名长度不能超过 64")
    private String realName;
    /**
     * 手机号（可空）。
     */
    @Pattern(regexp = "^$|^1\\d{10}$", message = "手机号格式不正确")
    private String mobile;
    /**
     * 邮箱（可空）。
     */
    @Pattern(regexp = "^$|^[\\w.+-]+@[\\w.-]+\\.[A-Za-z]{2,}$", message = "邮箱格式不正确")
    @Size(max = 128, message = "邮箱长度不能超过 128")
    private String email;
    /**
     * 性别：UNKNOWN / MALE / FEMALE。
     */
    @NotBlank(message = "性别不能为空")
    @Size(max = 16, message = "性别取值过长")
    private String gender;
    /**
     * 头像文件 ID。
     */
    private Long avatarFileId;
    /**
     * 所属部门 ID。
     */
    @NotNull(message = "部门不能为空")
    private Long deptId;
    /**
     * 岗位 ID 列表。
     */
    private List<Long> postIds = new ArrayList<>();
    /**
     * 角色 ID 列表。
     */
    @NotEmpty(message = "请至少选择一个角色")
    private List<Long> roleIds;
    /**
     * 是否启用。
     */
    @NotNull(message = "启用状态不能为空")
    private Boolean enabled;

    /** 无参构造，供反序列化使用。 */
    public UpdateUserRequest() {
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
     * 手机号（可空）。
     */
    public String getMobile() {
        return this.mobile;
    }

    /**
     * 邮箱（可空）。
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
     * 所属部门 ID。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 岗位 ID 列表。
     */
    public List<Long> getPostIds() {
        return this.postIds;
    }

    /**
     * 角色 ID 列表。
     */
    public List<Long> getRoleIds() {
        return this.roleIds;
    }

    /**
     * 是否启用。
     */
    public Boolean getEnabled() {
        return this.enabled;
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
     * 手机号（可空）。
     */
    public void setMobile(final String mobile) {
        this.mobile = mobile;
    }

    /**
     * 邮箱（可空）。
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
     * 所属部门 ID。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 岗位 ID 列表。
     */
    public void setPostIds(final List<Long> postIds) {
        this.postIds = postIds;
    }

    /**
     * 角色 ID 列表。
     */
    public void setRoleIds(final List<Long> roleIds) {
        this.roleIds = roleIds;
    }

    /**
     * 是否启用。
     */
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof UpdateUserRequest)) return false;
        final UpdateUserRequest other = (UpdateUserRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$avatarFileId = this.getAvatarFileId();
        final java.lang.Object other$avatarFileId = other.getAvatarFileId();
        if (this$avatarFileId == null ? other$avatarFileId != null : !this$avatarFileId.equals(other$avatarFileId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$enabled = this.getEnabled();
        final java.lang.Object other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !this$enabled.equals(other$enabled)) return false;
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
        final java.lang.Object this$postIds = this.getPostIds();
        final java.lang.Object other$postIds = other.getPostIds();
        if (this$postIds == null ? other$postIds != null : !this$postIds.equals(other$postIds)) return false;
        final java.lang.Object this$roleIds = this.getRoleIds();
        final java.lang.Object other$roleIds = other.getRoleIds();
        if (this$roleIds == null ? other$roleIds != null : !this$roleIds.equals(other$roleIds)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof UpdateUserRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $avatarFileId = this.getAvatarFileId();
        result = result * PRIME + ($avatarFileId == null ? 43 : $avatarFileId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $enabled = this.getEnabled();
        result = result * PRIME + ($enabled == null ? 43 : $enabled.hashCode());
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
        final java.lang.Object $postIds = this.getPostIds();
        result = result * PRIME + ($postIds == null ? 43 : $postIds.hashCode());
        final java.lang.Object $roleIds = this.getRoleIds();
        result = result * PRIME + ($roleIds == null ? 43 : $roleIds.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "UpdateUserRequest(nickname=" + this.getNickname() + ", realName=" + this.getRealName() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", avatarFileId=" + this.getAvatarFileId() + ", deptId=" + this.getDeptId() + ", postIds=" + this.getPostIds() + ", roleIds=" + this.getRoleIds() + ", enabled=" + this.getEnabled() + ")";
    }
}
