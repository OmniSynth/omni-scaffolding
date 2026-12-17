package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 登录日志实体（追加写，不走逻辑删除）。
 */
@Entity
@Table(name = "sys_login_log")
public class SysLoginLog {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 用户主键（登录成功时有值）。
     */
    @Column(name = "user_id")
    private Long userId;
    /**
     * 登录用户名。
     */
    @Column(nullable = false, length = 64)
    private String username;
    /**
     * 客户端 IP。
     */
    @Column(length = 64)
    private String ip;
    /**
     * 浏览器 User-Agent。
     */
    @Column(name = "user_agent", length = 512)
    private String userAgent;
    /**
     * 登录结果：SUCCESS / FAIL。
     */
    @Column(nullable = false, length = 16)
    private String status;
    /**
     * 结果说明（失败原因等）。
     */
    @Column(length = 255)
    private String message;
    /**
     * 链路追踪 ID。
     */
    @Column(name = "trace_id", length = 64)
    private String traceId;
    /**
     * 登录时间。
     */
    @Column(name = "login_time", nullable = false)
    private Instant loginTime;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 用户主键（登录成功时有值）。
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
     * 结果说明（失败原因等）。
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
     * 用户主键（登录成功时有值）。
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
     * 结果说明（失败原因等）。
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
    public void setLoginTime(final Instant loginTime) {
        this.loginTime = loginTime;
    }
}
