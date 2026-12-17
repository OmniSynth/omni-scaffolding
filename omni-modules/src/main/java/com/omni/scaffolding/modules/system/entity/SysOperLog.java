package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 操作日志实体（追加写，不走逻辑删除）。
 */
@Entity
@Table(name = "sys_oper_log")
public class SysOperLog {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 操作用户主键。
     */
    @Column(name = "user_id")
    private Long userId;
    /**
     * 操作用户名。
     */
    @Column(length = 64)
    private String username;
    /**
     * 业务模块。
     */
    @Column(length = 64)
    private String module;
    /**
     * 操作动作。
     */
    @Column(length = 64)
    private String action;
    /**
     * 后端方法签名。
     */
    @Column(length = 200)
    private String method;
    /**
     * 请求 URI。
     */
    @Column(name = "request_uri", length = 255)
    private String requestUri;
    /**
     * HTTP 方法。
     */
    @Column(name = "request_method", length = 16)
    private String requestMethod;
    /**
     * 客户端 IP。
     */
    @Column(length = 64)
    private String ip;
    /**
     * 执行结果：SUCCESS / FAIL。
     */
    @Column(nullable = false, length = 16)
    private String status;
    /**
     * 失败时的错误信息。
     */
    @Column(name = "error_msg", length = 1000)
    private String errorMsg;
    /**
     * 耗时（毫秒）。
     */
    @Column(name = "cost_ms")
    private Integer costMs;
    /**
     * 请求参数摘要。
     */
    @Column(length = 2000)
    private String params;
    /**
     * 链路追踪 ID。
     */
    @Column(name = "trace_id", length = 64)
    private String traceId;
    /**
     * 操作时间。
     */
    @Column(name = "oper_time", nullable = false)
    private Instant operTime;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 操作用户主键。
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * 操作用户名。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 业务模块。
     */
    public String getModule() {
        return this.module;
    }

    /**
     * 操作动作。
     */
    public String getAction() {
        return this.action;
    }

    /**
     * 后端方法签名。
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * 请求 URI。
     */
    public String getRequestUri() {
        return this.requestUri;
    }

    /**
     * HTTP 方法。
     */
    public String getRequestMethod() {
        return this.requestMethod;
    }

    /**
     * 客户端 IP。
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * 执行结果：SUCCESS / FAIL。
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 失败时的错误信息。
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * 耗时（毫秒）。
     */
    public Integer getCostMs() {
        return this.costMs;
    }

    /**
     * 请求参数摘要。
     */
    public String getParams() {
        return this.params;
    }

    /**
     * 链路追踪 ID。
     */
    public String getTraceId() {
        return this.traceId;
    }

    /**
     * 操作时间。
     */
    public Instant getOperTime() {
        return this.operTime;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 操作用户主键。
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * 操作用户名。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 业务模块。
     */
    public void setModule(final String module) {
        this.module = module;
    }

    /**
     * 操作动作。
     */
    public void setAction(final String action) {
        this.action = action;
    }

    /**
     * 后端方法签名。
     */
    public void setMethod(final String method) {
        this.method = method;
    }

    /**
     * 请求 URI。
     */
    public void setRequestUri(final String requestUri) {
        this.requestUri = requestUri;
    }

    /**
     * HTTP 方法。
     */
    public void setRequestMethod(final String requestMethod) {
        this.requestMethod = requestMethod;
    }

    /**
     * 客户端 IP。
     */
    public void setIp(final String ip) {
        this.ip = ip;
    }

    /**
     * 执行结果：SUCCESS / FAIL。
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    /**
     * 失败时的错误信息。
     */
    public void setErrorMsg(final String errorMsg) {
        this.errorMsg = errorMsg;
    }

    /**
     * 耗时（毫秒）。
     */
    public void setCostMs(final Integer costMs) {
        this.costMs = costMs;
    }

    /**
     * 请求参数摘要。
     */
    public void setParams(final String params) {
        this.params = params;
    }

    /**
     * 链路追踪 ID。
     */
    public void setTraceId(final String traceId) {
        this.traceId = traceId;
    }

    /**
     * 操作时间。
     */
    public void setOperTime(final Instant operTime) {
        this.operTime = operTime;
    }
}
