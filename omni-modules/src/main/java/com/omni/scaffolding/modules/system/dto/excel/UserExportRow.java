package com.omni.scaffolding.modules.system.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;

/**
 * 用户导出行。
 */
@ExcelSheet("用户数据")
public class UserExportRow {
    /**
     * 用户ID
     */
    @ExcelColumn(name = "用户ID", order = 1, width = 14)
    private Long id;
    /**
     * 用户名
     */
    @ExcelColumn(name = "用户名", order = 2, width = 16)
    private String username;
    /**
     * 姓名
     */
    @ExcelColumn(name = "姓名", order = 3, width = 12)
    private String realName;
    /**
     * 昵称
     */
    @ExcelColumn(name = "昵称", order = 4, width = 12)
    private String nickname;
    /**
     * 手机号
     */
    @ExcelColumn(name = "手机号", order = 5, width = 14)
    private String mobile;
    /**
     * 邮箱
     */
    @ExcelColumn(name = "邮箱", order = 6, width = 22)
    private String email;
    /**
     * 性别
     */
    @ExcelColumn(name = "性别", order = 7, width = 8)
    private String gender;
    /**
     * 部门
     */
    @ExcelColumn(name = "部门", order = 8, width = 16)
    private String deptName;
    /**
     * 岗位
     */
    @ExcelColumn(name = "岗位", order = 9, width = 20)
    private String posts;
    /**
     * 角色
     */
    @ExcelColumn(name = "角色", order = 10, width = 20)
    private String roles;
    /**
     * 状态
     */
    @ExcelColumn(name = "状态", order = 11, width = 8)
    private String enabled;

    /** 无参构造，供反序列化使用。 */
    public UserExportRow() {
    }

    /**
     * 用户ID
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 用户名
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 姓名
     */
    public String getRealName() {
        return this.realName;
    }

    /**
     * 昵称
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * 手机号
     */
    public String getMobile() {
        return this.mobile;
    }

    /**
     * 邮箱
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * 性别
     */
    public String getGender() {
        return this.gender;
    }

    /**
     * 部门
     */
    public String getDeptName() {
        return this.deptName;
    }

    /**
     * 岗位
     */
    public String getPosts() {
        return this.posts;
    }

    /**
     * 角色
     */
    public String getRoles() {
        return this.roles;
    }

    /**
     * 状态
     */
    public String getEnabled() {
        return this.enabled;
    }

    /**
     * 用户ID
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 用户名
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 姓名
     */
    public void setRealName(final String realName) {
        this.realName = realName;
    }

    /**
     * 昵称
     */
    public void setNickname(final String nickname) {
        this.nickname = nickname;
    }

    /**
     * 手机号
     */
    public void setMobile(final String mobile) {
        this.mobile = mobile;
    }

    /**
     * 邮箱
     */
    public void setEmail(final String email) {
        this.email = email;
    }

    /**
     * 性别
     */
    public void setGender(final String gender) {
        this.gender = gender;
    }

    /**
     * 部门
     */
    public void setDeptName(final String deptName) {
        this.deptName = deptName;
    }

    /**
     * 岗位
     */
    public void setPosts(final String posts) {
        this.posts = posts;
    }

    /**
     * 角色
     */
    public void setRoles(final String roles) {
        this.roles = roles;
    }

    /**
     * 状态
     */
    public void setEnabled(final String enabled) {
        this.enabled = enabled;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof UserExportRow)) return false;
        final UserExportRow other = (UserExportRow) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$realName = this.getRealName();
        final java.lang.Object other$realName = other.getRealName();
        if (this$realName == null ? other$realName != null : !this$realName.equals(other$realName)) return false;
        final java.lang.Object this$nickname = this.getNickname();
        final java.lang.Object other$nickname = other.getNickname();
        if (this$nickname == null ? other$nickname != null : !this$nickname.equals(other$nickname)) return false;
        final java.lang.Object this$mobile = this.getMobile();
        final java.lang.Object other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) return false;
        final java.lang.Object this$email = this.getEmail();
        final java.lang.Object other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) return false;
        final java.lang.Object this$gender = this.getGender();
        final java.lang.Object other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !this$gender.equals(other$gender)) return false;
        final java.lang.Object this$deptName = this.getDeptName();
        final java.lang.Object other$deptName = other.getDeptName();
        if (this$deptName == null ? other$deptName != null : !this$deptName.equals(other$deptName)) return false;
        final java.lang.Object this$posts = this.getPosts();
        final java.lang.Object other$posts = other.getPosts();
        if (this$posts == null ? other$posts != null : !this$posts.equals(other$posts)) return false;
        final java.lang.Object this$roles = this.getRoles();
        final java.lang.Object other$roles = other.getRoles();
        if (this$roles == null ? other$roles != null : !this$roles.equals(other$roles)) return false;
        final java.lang.Object this$enabled = this.getEnabled();
        final java.lang.Object other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !this$enabled.equals(other$enabled)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof UserExportRow;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $realName = this.getRealName();
        result = result * PRIME + ($realName == null ? 43 : $realName.hashCode());
        final java.lang.Object $nickname = this.getNickname();
        result = result * PRIME + ($nickname == null ? 43 : $nickname.hashCode());
        final java.lang.Object $mobile = this.getMobile();
        result = result * PRIME + ($mobile == null ? 43 : $mobile.hashCode());
        final java.lang.Object $email = this.getEmail();
        result = result * PRIME + ($email == null ? 43 : $email.hashCode());
        final java.lang.Object $gender = this.getGender();
        result = result * PRIME + ($gender == null ? 43 : $gender.hashCode());
        final java.lang.Object $deptName = this.getDeptName();
        result = result * PRIME + ($deptName == null ? 43 : $deptName.hashCode());
        final java.lang.Object $posts = this.getPosts();
        result = result * PRIME + ($posts == null ? 43 : $posts.hashCode());
        final java.lang.Object $roles = this.getRoles();
        result = result * PRIME + ($roles == null ? 43 : $roles.hashCode());
        final java.lang.Object $enabled = this.getEnabled();
        result = result * PRIME + ($enabled == null ? 43 : $enabled.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "UserExportRow(id=" + this.getId() + ", username=" + this.getUsername() + ", realName=" + this.getRealName() + ", nickname=" + this.getNickname() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", deptName=" + this.getDeptName() + ", posts=" + this.getPosts() + ", roles=" + this.getRoles() + ", enabled=" + this.getEnabled() + ")";
    }
}
