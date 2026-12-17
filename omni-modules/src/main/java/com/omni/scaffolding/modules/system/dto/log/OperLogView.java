package com.omni.scaffolding.modules.system.dto.log;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;

/**
 * 操作日志读模型。
 */
public class OperLogView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 操作用户主键。
     */
    private Long userId;
    /**
     * 操作用户名。
     */
    private String username;
    /**
     * 业务模块。
     */
    private String module;
    /**
     * 操作动作。
     */
    private String action;
    /**
     * 后端方法签名。
     */
    private String method;
    /**
     * 请求 URI。
     */
    private String requestUri;
    /**
     * HTTP 方法。
     */
    private String requestMethod;
    /**
     * 客户端 IP。
     */
    private String ip;
    /**
     * 执行结果：SUCCESS / FAIL。
     */
    private String status;
    /**
     * 失败时的错误信息。
     */
    private String errorMsg;
    /**
     * 耗时（毫秒）。
     */
    private Integer costMs;
    /**
     * 请求参数摘要。
     */
    private String params;
    /**
     * 链路追踪 ID。
     */
    private String traceId;
    /**
     * 操作时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Instant operTime;

    /** 无参构造，供反序列化使用。 */
    public OperLogView() {
    }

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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    public void setOperTime(final Instant operTime) {
        this.operTime = operTime;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OperLogView)) return false;
        final OperLogView other = (OperLogView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$costMs = this.getCostMs();
        final java.lang.Object other$costMs = other.getCostMs();
        if (this$costMs == null ? other$costMs != null : !this$costMs.equals(other$costMs)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$module = this.getModule();
        final java.lang.Object other$module = other.getModule();
        if (this$module == null ? other$module != null : !this$module.equals(other$module)) return false;
        final java.lang.Object this$action = this.getAction();
        final java.lang.Object other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) return false;
        final java.lang.Object this$method = this.getMethod();
        final java.lang.Object other$method = other.getMethod();
        if (this$method == null ? other$method != null : !this$method.equals(other$method)) return false;
        final java.lang.Object this$requestUri = this.getRequestUri();
        final java.lang.Object other$requestUri = other.getRequestUri();
        if (this$requestUri == null ? other$requestUri != null : !this$requestUri.equals(other$requestUri)) return false;
        final java.lang.Object this$requestMethod = this.getRequestMethod();
        final java.lang.Object other$requestMethod = other.getRequestMethod();
        if (this$requestMethod == null ? other$requestMethod != null : !this$requestMethod.equals(other$requestMethod)) return false;
        final java.lang.Object this$ip = this.getIp();
        final java.lang.Object other$ip = other.getIp();
        if (this$ip == null ? other$ip != null : !this$ip.equals(other$ip)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$errorMsg = this.getErrorMsg();
        final java.lang.Object other$errorMsg = other.getErrorMsg();
        if (this$errorMsg == null ? other$errorMsg != null : !this$errorMsg.equals(other$errorMsg)) return false;
        final java.lang.Object this$params = this.getParams();
        final java.lang.Object other$params = other.getParams();
        if (this$params == null ? other$params != null : !this$params.equals(other$params)) return false;
        final java.lang.Object this$traceId = this.getTraceId();
        final java.lang.Object other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) return false;
        final java.lang.Object this$operTime = this.getOperTime();
        final java.lang.Object other$operTime = other.getOperTime();
        if (this$operTime == null ? other$operTime != null : !this$operTime.equals(other$operTime)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OperLogView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $costMs = this.getCostMs();
        result = result * PRIME + ($costMs == null ? 43 : $costMs.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $module = this.getModule();
        result = result * PRIME + ($module == null ? 43 : $module.hashCode());
        final java.lang.Object $action = this.getAction();
        result = result * PRIME + ($action == null ? 43 : $action.hashCode());
        final java.lang.Object $method = this.getMethod();
        result = result * PRIME + ($method == null ? 43 : $method.hashCode());
        final java.lang.Object $requestUri = this.getRequestUri();
        result = result * PRIME + ($requestUri == null ? 43 : $requestUri.hashCode());
        final java.lang.Object $requestMethod = this.getRequestMethod();
        result = result * PRIME + ($requestMethod == null ? 43 : $requestMethod.hashCode());
        final java.lang.Object $ip = this.getIp();
        result = result * PRIME + ($ip == null ? 43 : $ip.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $errorMsg = this.getErrorMsg();
        result = result * PRIME + ($errorMsg == null ? 43 : $errorMsg.hashCode());
        final java.lang.Object $params = this.getParams();
        result = result * PRIME + ($params == null ? 43 : $params.hashCode());
        final java.lang.Object $traceId = this.getTraceId();
        result = result * PRIME + ($traceId == null ? 43 : $traceId.hashCode());
        final java.lang.Object $operTime = this.getOperTime();
        result = result * PRIME + ($operTime == null ? 43 : $operTime.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OperLogView(id=" + this.getId() + ", userId=" + this.getUserId() + ", username=" + this.getUsername() + ", module=" + this.getModule() + ", action=" + this.getAction() + ", method=" + this.getMethod() + ", requestUri=" + this.getRequestUri() + ", requestMethod=" + this.getRequestMethod() + ", ip=" + this.getIp() + ", status=" + this.getStatus() + ", errorMsg=" + this.getErrorMsg() + ", costMs=" + this.getCostMs() + ", params=" + this.getParams() + ", traceId=" + this.getTraceId() + ", operTime=" + this.getOperTime() + ")";
    }
}
