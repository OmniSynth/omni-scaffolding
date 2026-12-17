package com.omni.scaffolding.common.api;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 统一 API 响应信封。
 *
 * <p>{@code code=0} 表示成功；失败时 {@code message} 为可读说明，{@code traceId} 用于排障串联日志。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    /**
     * 业务码：0 成功，其余见 {@link ErrorCode}。
     */
    private int code;
    /**
     * 可读说明。
     */
    private String message;
    /**
     * 业务载荷；失败时通常为 null。
     */
    private T data;
    /**
     * 链路追踪 ID，便于日志排障。
     */
    private String traceId;

    /**
     * 成功响应（带数据）。
     *
     * @param data 业务载荷，可为 null
     * @param <T>  载荷类型
     * @return {@code code=0} 的响应
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), data, null);
    }

    /**
     * 成功响应（无数据）。
     *
     * @param <T> 载荷类型
     * @return {@code code=0} 的响应
     */
    public static <T> ApiResponse<T> ok() {
        return ok(null);
    }

    /**
     * 失败响应（使用错误码默认文案）。
     *
     * @param errorCode 业务错误码
     * @param <T>       载荷类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode) {
        return new ApiResponse<>(errorCode.getCode(), errorCode.getMessage(), null, null);
    }

    /**
     * 失败响应（自定义文案）。
     *
     * @param errorCode 业务错误码
     * @param message   可读说明
     * @param <T>       载荷类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String message) {
        return new ApiResponse<>(errorCode.getCode(), message, null, null);
    }

    /**
     * 失败响应（自定义数值码）。
     *
     * @param code    业务码
     * @param message 可读说明
     * @param <T>     载荷类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> fail(int code, String message) {
        return new ApiResponse<>(code, message, null, null);
    }

    /**
     * 链式补充链路 ID，通常在全局异常处理或响应增强处调用。
     *
     * @param traceId 链路追踪 ID
     * @return this
     */
    public ApiResponse<T> withTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    /**
     * 业务码：0 成功，其余见 {@link ErrorCode}。
     */
    public int getCode() {
        return this.code;
    }

    /**
     * 可读说明。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 业务载荷；失败时通常为 null。
     */
    public T getData() {
        return this.data;
    }

    /**
     * 链路追踪 ID，便于日志排障。
     */
    public String getTraceId() {
        return this.traceId;
    }

    /**
     * 业务码：0 成功，其余见 {@link ErrorCode}。
     */
    public void setCode(final int code) {
        this.code = code;
    }

    /**
     * 可读说明。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 业务载荷；失败时通常为 null。
     */
    public void setData(final T data) {
        this.data = data;
    }

    /**
     * 链路追踪 ID，便于日志排障。
     */
    public void setTraceId(final String traceId) {
        this.traceId = traceId;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ApiResponse)) return false;
        final ApiResponse<?> other = (ApiResponse<?>) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getCode() != other.getCode()) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        final java.lang.Object this$data = this.getData();
        final java.lang.Object other$data = other.getData();
        if (this$data == null ? other$data != null : !this$data.equals(other$data)) return false;
        final java.lang.Object this$traceId = this.getTraceId();
        final java.lang.Object other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ApiResponse;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + this.getCode();
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        final java.lang.Object $data = this.getData();
        result = result * PRIME + ($data == null ? 43 : $data.hashCode());
        final java.lang.Object $traceId = this.getTraceId();
        result = result * PRIME + ($traceId == null ? 43 : $traceId.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ApiResponse(code=" + this.getCode() + ", message=" + this.getMessage() + ", data=" + this.getData() + ", traceId=" + this.getTraceId() + ")";
    }

    public ApiResponse() {
    }

    /**
     * Creates a new {@code ApiResponse} instance.
     *
     * @param code 业务码：0 成功，其余见 {@link ErrorCode}。
     * @param message 可读说明。
     * @param data 业务载荷；失败时通常为 null。
     * @param traceId 链路追踪 ID，便于日志排障。
     */
    public ApiResponse(final int code, final String message, final T data, final String traceId) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.traceId = traceId;
    }
}
