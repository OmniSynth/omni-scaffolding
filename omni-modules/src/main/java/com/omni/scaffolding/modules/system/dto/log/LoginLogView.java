package com.omni.scaffolding.modules.system.dto.log;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;

/**
 * 登录日志读模型。
 */
public class LoginLogView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 用户主键。
     */
    private Long userId;
    /**
     * 登录用户名。
     */
    private String username;
    /**
     * 客户端 IP。
     */
    private String ip;
    /**
     * 浏览器 User-Agent。
     */
    private String userAgent;
    /**
     * 登录结果：SUCCESS / FAIL。
     */
    private String status;
    /**
     * 结果说明。
     */
    private String message;
    /**
     * 链路追踪 ID。
     */
    private String traceId;
    /**
     * 登录时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Instant loginTime;

    /** 无参构造，供反序列化使用。 */
    public LoginLogView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 用户主键。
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
     * 客户端 IP。
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * 浏览器 User-Agent。
     */
    public String getUserAgent() {
        return this.userAgent;
    }

    /**
     * 登录结果：SUCCESS / FAIL。
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 结果说明。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 链路追踪 ID。
     */
    public String getTraceId() {
        return this.traceId;
    }

    /**
     * 登录时间。
     */
    public Instant getLoginTime() {
        return this.loginTime;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 用户主键。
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
     * 客户端 IP。
     */
    public void setIp(final String ip) {
        this.ip = ip;
    }

    /**
     * 浏览器 User-Agent。
     */
    public void setUserAgent(final String userAgent) {
        this.userAgent = userAgent;
    }

    /**
     * 登录结果：SUCCESS / FAIL。
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    /**
     * 结果说明。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 链路追踪 ID。
     */
    public void setTraceId(final String traceId) {
        this.traceId = traceId;
    }

    /**
     * 登录时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    public void setLoginTime(final Instant loginTime) {
        this.loginTime = loginTime;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof LoginLogView)) return false;
        final LoginLogView other = (LoginLogView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$ip = this.getIp();
        final java.lang.Object other$ip = other.getIp();
        if (this$ip == null ? other$ip != null : !this$ip.equals(other$ip)) return false;
        final java.lang.Object this$userAgent = this.getUserAgent();
        final java.lang.Object other$userAgent = other.getUserAgent();
        if (this$userAgent == null ? other$userAgent != null : !this$userAgent.equals(other$userAgent)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        final java.lang.Object this$traceId = this.getTraceId();
        final java.lang.Object other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) return false;
        final java.lang.Object this$loginTime = this.getLoginTime();
        final java.lang.Object other$loginTime = other.getLoginTime();
        if (this$loginTime == null ? other$loginTime != null : !this$loginTime.equals(other$loginTime)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof LoginLogView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $ip = this.getIp();
        result = result * PRIME + ($ip == null ? 43 : $ip.hashCode());
        final java.lang.Object $userAgent = this.getUserAgent();
        result = result * PRIME + ($userAgent == null ? 43 : $userAgent.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        final java.lang.Object $traceId = this.getTraceId();
        result = result * PRIME + ($traceId == null ? 43 : $traceId.hashCode());
        final java.lang.Object $loginTime = this.getLoginTime();
        result = result * PRIME + ($loginTime == null ? 43 : $loginTime.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "LoginLogView(id=" + this.getId() + ", userId=" + this.getUserId() + ", username=" + this.getUsername() + ", ip=" + this.getIp() + ", userAgent=" + this.getUserAgent() + ", status=" + this.getStatus() + ", message=" + this.getMessage() + ", traceId=" + this.getTraceId() + ", loginTime=" + this.getLoginTime() + ")";
    }
}
