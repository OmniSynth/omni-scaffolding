package com.omni.scaffolding.modules.system.dto.auth;

/**
 * 登录认证读模型（MyBatis），只承载鉴权必要字段。
 */
public class UserAuthView {
    /**
     * 用户 ID。
     */
    private Long id;
    /**
     * 登录用户名。
     */
    private String username;
    /**
     * 密码哈希，仅用于 passwordEncoder.matches。
     */
    private String passwordHash;
    /**
     * 昵称。
     */
    private String nickname;
    /**
     * 所属部门 ID，写入 JWT claim {@code deptId}。
     */
    private Long deptId;
    /**
     * 是否启用。
     */
    private Boolean enabled;
    /**
     * 是否强制改密。
     */
    private Boolean mustChangePwd;

    /** 无参构造，供反序列化使用。 */
    public UserAuthView() {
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
     * 密码哈希，仅用于 passwordEncoder.matches。
     */
    public String getPasswordHash() {
        return this.passwordHash;
    }

    /**
     * 昵称。
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * 所属部门 ID，写入 JWT claim {@code deptId}。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 是否启用。
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * 是否强制改密。
     */
    public Boolean getMustChangePwd() {
        return this.mustChangePwd;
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
     * 密码哈希，仅用于 passwordEncoder.matches。
     */
    public void setPasswordHash(final String passwordHash) {
        this.passwordHash = passwordHash;
    }

    /**
     * 昵称。
     */
    public void setNickname(final String nickname) {
        this.nickname = nickname;
    }

    /**
     * 所属部门 ID，写入 JWT claim {@code deptId}。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 是否启用。
     */
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 是否强制改密。
     */
    public void setMustChangePwd(final Boolean mustChangePwd) {
        this.mustChangePwd = mustChangePwd;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof UserAuthView)) return false;
        final UserAuthView other = (UserAuthView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$enabled = this.getEnabled();
        final java.lang.Object other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !this$enabled.equals(other$enabled)) return false;
        final java.lang.Object this$mustChangePwd = this.getMustChangePwd();
        final java.lang.Object other$mustChangePwd = other.getMustChangePwd();
        if (this$mustChangePwd == null ? other$mustChangePwd != null : !this$mustChangePwd.equals(other$mustChangePwd)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$passwordHash = this.getPasswordHash();
        final java.lang.Object other$passwordHash = other.getPasswordHash();
        if (this$passwordHash == null ? other$passwordHash != null : !this$passwordHash.equals(other$passwordHash)) return false;
        final java.lang.Object this$nickname = this.getNickname();
        final java.lang.Object other$nickname = other.getNickname();
        if (this$nickname == null ? other$nickname != null : !this$nickname.equals(other$nickname)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof UserAuthView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $enabled = this.getEnabled();
        result = result * PRIME + ($enabled == null ? 43 : $enabled.hashCode());
        final java.lang.Object $mustChangePwd = this.getMustChangePwd();
        result = result * PRIME + ($mustChangePwd == null ? 43 : $mustChangePwd.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $passwordHash = this.getPasswordHash();
        result = result * PRIME + ($passwordHash == null ? 43 : $passwordHash.hashCode());
        final java.lang.Object $nickname = this.getNickname();
        result = result * PRIME + ($nickname == null ? 43 : $nickname.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "UserAuthView(id=" + this.getId() + ", username=" + this.getUsername() + ", passwordHash=" + this.getPasswordHash() + ", nickname=" + this.getNickname() + ", deptId=" + this.getDeptId() + ", enabled=" + this.getEnabled() + ", mustChangePwd=" + this.getMustChangePwd() + ")";
    }
}
