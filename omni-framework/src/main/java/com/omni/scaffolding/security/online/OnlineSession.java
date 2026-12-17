package com.omni.scaffolding.security.online;

/**
 * 在线会话快照（存 Redis）。
 */
public class OnlineSession {
    /**
     * JWT jti，会话主键。
     */
    private String jti;
    /**
     * 用户 ID。
     */
    private Long userId;
    /**
     * 登录用户名。
     */
    private String username;
    /**
     * 部门 ID。
     */
    private Long deptId;
    /**
     * 登录 IP。
     */
    private String ip;
    /**
     * User-Agent。
     */
    private String userAgent;
    /**
     * 登录时间（毫秒时间戳）。
     */
    private Long loginTime;
    /**
     * 令牌过期时间（毫秒时间戳）。
     */
    private Long expireAt;

    public OnlineSession() {
    }

    /**
     * JWT jti，会话主键。
     */
    public String getJti() {
        return this.jti;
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
     * 部门 ID。
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 登录 IP。
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * User-Agent。
     */
    public String getUserAgent() {
        return this.userAgent;
    }

    /**
     * 登录时间（毫秒时间戳）。
     */
    public Long getLoginTime() {
        return this.loginTime;
    }

    /**
     * 令牌过期时间（毫秒时间戳）。
     */
    public Long getExpireAt() {
        return this.expireAt;
    }

    /**
     * JWT jti，会话主键。
     */
    public void setJti(final String jti) {
        this.jti = jti;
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
     * 部门 ID。
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 登录 IP。
     */
    public void setIp(final String ip) {
        this.ip = ip;
    }

    /**
     * User-Agent。
     */
    public void setUserAgent(final String userAgent) {
        this.userAgent = userAgent;
    }

    /**
     * 登录时间（毫秒时间戳）。
     */
    public void setLoginTime(final Long loginTime) {
        this.loginTime = loginTime;
    }

    /**
     * 令牌过期时间（毫秒时间戳）。
     */
    public void setExpireAt(final Long expireAt) {
        this.expireAt = expireAt;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OnlineSession)) return false;
        final OnlineSession other = (OnlineSession) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$loginTime = this.getLoginTime();
        final java.lang.Object other$loginTime = other.getLoginTime();
        if (this$loginTime == null ? other$loginTime != null : !this$loginTime.equals(other$loginTime)) return false;
        final java.lang.Object this$expireAt = this.getExpireAt();
        final java.lang.Object other$expireAt = other.getExpireAt();
        if (this$expireAt == null ? other$expireAt != null : !this$expireAt.equals(other$expireAt)) return false;
        final java.lang.Object this$jti = this.getJti();
        final java.lang.Object other$jti = other.getJti();
        if (this$jti == null ? other$jti != null : !this$jti.equals(other$jti)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$ip = this.getIp();
        final java.lang.Object other$ip = other.getIp();
        if (this$ip == null ? other$ip != null : !this$ip.equals(other$ip)) return false;
        final java.lang.Object this$userAgent = this.getUserAgent();
        final java.lang.Object other$userAgent = other.getUserAgent();
        if (this$userAgent == null ? other$userAgent != null : !this$userAgent.equals(other$userAgent)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OnlineSession;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $loginTime = this.getLoginTime();
        result = result * PRIME + ($loginTime == null ? 43 : $loginTime.hashCode());
        final java.lang.Object $expireAt = this.getExpireAt();
        result = result * PRIME + ($expireAt == null ? 43 : $expireAt.hashCode());
        final java.lang.Object $jti = this.getJti();
        result = result * PRIME + ($jti == null ? 43 : $jti.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $ip = this.getIp();
        result = result * PRIME + ($ip == null ? 43 : $ip.hashCode());
        final java.lang.Object $userAgent = this.getUserAgent();
        result = result * PRIME + ($userAgent == null ? 43 : $userAgent.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OnlineSession(jti=" + this.getJti() + ", userId=" + this.getUserId() + ", username=" + this.getUsername() + ", deptId=" + this.getDeptId() + ", ip=" + this.getIp() + ", userAgent=" + this.getUserAgent() + ", loginTime=" + this.getLoginTime() + ", expireAt=" + this.getExpireAt() + ")";
    }
}
