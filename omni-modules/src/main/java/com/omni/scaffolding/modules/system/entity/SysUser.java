package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 系统用户实体（JPA 写模型）。
 *
 * <p>复杂读（含角色权限、部门名称、岗位）请用 {@code SysUserQueryMapper} + {@code UserDetailView}，不要在此硬拼关联。
 */
@Entity
@Table(name = "sys_user")
public class SysUser extends BaseAuditableEntity {
    /**
     * 主键 ID（脚手架演示用应用侧发号，生产可换雪花 / 号段）。
     */
    @Id
    private Long id;
    /**
     * 登录用户名，全局唯一。
     */
    @Column(nullable = false, unique = true, length = 64)
    private String username;
    /**
     * 密码哈希（BCrypt），禁止存明文。
     */
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;
    /**
     * 显示昵称。
     */
    @Column(nullable = false, length = 64)
    private String nickname;
    /**
     * 真实姓名。
     */
    @Column(name = "real_name", length = 64)
    private String realName;
    /**
     * 手机号，唯一（可空）。
     */
    @Column(length = 32)
    private String mobile;
    /**
     * 邮箱，唯一（可空）。
     */
    @Column(length = 128)
    private String email;
    /**
     * 性别：UNKNOWN / MALE / FEMALE。
     */
    @Column(nullable = false, length = 16)
    private String gender = "UNKNOWN";
    /**
     * 头像文件 ID，关联 {@code sys_file.id}。
     */
    @Column(name = "avatar_file_id")
    private Long avatarFileId;
    /**
     * 所属部门 ID，关联 {@code sys_dept.id}；数据范围过滤依赖此字段。
     */
    @Column(name = "dept_id", nullable = false)
    private Long deptId;
    /**
     * 是否启用；false 时禁止登录。
     */
    @Column(nullable = false)
    private Boolean enabled = true;
    /**
     * 是否强制改密（新建 / 管理员重置后）。
     */
    @Column(name = "must_change_pwd", nullable = false)
    private Boolean mustChangePwd = false;
    /**
     * 最近修改密码时间。
     */
    @Column(name = "pwd_changed_at")
    private Instant pwdChangedAt;
    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

    /**
     * 主键 ID（脚手架演示用应用侧发号，生产可换雪花 / 号段）。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 登录用户名，全局唯一。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 密码哈希（BCrypt），禁止存明文。
     */
    public String getPasswordHash() {
        return this.passwordHash;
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
     * 手机号，唯一（可空）。
     */
    public String getMobile() {
        return this.mobile;
    }

    /**
     * 邮箱，唯一（可空）。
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
     * 头像文件 ID，关联 {@code sys_file.id}。
     */
    public Long getAvatarFileId() {
        return this.avatarFileId;
    }

    /**
     * 所属部门 ID，关联 {@code sys_dept.id}；数据范围过滤依赖此字段。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 是否启用；false 时禁止登录。
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * 是否强制改密（新建 / 管理员重置后）。
     */
    public Boolean getMustChangePwd() {
        return this.mustChangePwd;
    }

    /**
     * 最近修改密码时间。
     */
    public Instant getPwdChangedAt() {
        return this.pwdChangedAt;
    }

    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键 ID（脚手架演示用应用侧发号，生产可换雪花 / 号段）。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 登录用户名，全局唯一。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 密码哈希（BCrypt），禁止存明文。
     */
    public void setPasswordHash(final String passwordHash) {
        this.passwordHash = passwordHash;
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
     * 手机号，唯一（可空）。
     */
    public void setMobile(final String mobile) {
        this.mobile = mobile;
    }

    /**
     * 邮箱，唯一（可空）。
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
     * 头像文件 ID，关联 {@code sys_file.id}。
     */
    public void setAvatarFileId(final Long avatarFileId) {
        this.avatarFileId = avatarFileId;
    }

    /**
     * 所属部门 ID，关联 {@code sys_dept.id}；数据范围过滤依赖此字段。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 是否启用；false 时禁止登录。
     */
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 是否强制改密（新建 / 管理员重置后）。
     */
    public void setMustChangePwd(final Boolean mustChangePwd) {
        this.mustChangePwd = mustChangePwd;
    }

    /**
     * 最近修改密码时间。
     */
    public void setPwdChangedAt(final Instant pwdChangedAt) {
        this.pwdChangedAt = pwdChangedAt;
    }

    /**
     * 逻辑删除标记：0=正常，1=已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
