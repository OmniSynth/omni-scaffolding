package com.omni.scaffolding.modules.open.dto.endpoint;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改开放接口目录请求。
 */
public class OpenEndpointSaveRequest {
    /**
     * 接口编码，未删除范围内唯一。
     */
    @NotBlank(message = "接口编码不能为空")
    @Size(max = 64, message = "接口编码长度不能超过 64")
    private String code;
    /**
     * 接口名称。
     */
    @NotBlank(message = "接口名称不能为空")
    @Size(max = 128, message = "接口名称长度不能超过 128")
    private String name;
    /**
     * HTTP 方法，如 GET；{@code *} 表示任意。
     */
    @NotBlank(message = "HTTP 方法不能为空")
    @Size(max = 16, message = "HTTP 方法长度不能超过 16")
    private String httpMethod;
    /**
     * Ant 风格路径模式。
     */
    @NotBlank(message = "路径模式不能为空")
    @Size(max = 255, message = "路径模式长度不能超过 255")
    private String pathPattern;
    /**
     * 备注。
     */
    @Size(max = 255, message = "备注长度不能超过 255")
    private String remark;
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status;

    /** 无参构造，供反序列化使用。 */
    public OpenEndpointSaveRequest() {
    }

    /**
     * 接口编码，未删除范围内唯一。
     */
    public String getCode() {
        return this.code;
    }

    /**
     * 接口名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * HTTP 方法，如 GET；{@code *} 表示任意。
     */
    public String getHttpMethod() {
        return this.httpMethod;
    }

    /**
     * Ant 风格路径模式。
     */
    public String getPathPattern() {
        return this.pathPattern;
    }

    /**
     * 备注。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 接口编码，未删除范围内唯一。
     */
    public void setCode(final String code) {
        this.code = code;
    }

    /**
     * 接口名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * HTTP 方法，如 GET；{@code *} 表示任意。
     */
    public void setHttpMethod(final String httpMethod) {
        this.httpMethod = httpMethod;
    }

    /**
     * Ant 风格路径模式。
     */
    public void setPathPattern(final String pathPattern) {
        this.pathPattern = pathPattern;
    }

    /**
     * 备注。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OpenEndpointSaveRequest)) return false;
        final OpenEndpointSaveRequest other = (OpenEndpointSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$code = this.getCode();
        final java.lang.Object other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$httpMethod = this.getHttpMethod();
        final java.lang.Object other$httpMethod = other.getHttpMethod();
        if (this$httpMethod == null ? other$httpMethod != null : !this$httpMethod.equals(other$httpMethod)) return false;
        final java.lang.Object this$pathPattern = this.getPathPattern();
        final java.lang.Object other$pathPattern = other.getPathPattern();
        if (this$pathPattern == null ? other$pathPattern != null : !this$pathPattern.equals(other$pathPattern)) return false;
        final java.lang.Object this$remark = this.getRemark();
        final java.lang.Object other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OpenEndpointSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $code = this.getCode();
        result = result * PRIME + ($code == null ? 43 : $code.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $httpMethod = this.getHttpMethod();
        result = result * PRIME + ($httpMethod == null ? 43 : $httpMethod.hashCode());
        final java.lang.Object $pathPattern = this.getPathPattern();
        result = result * PRIME + ($pathPattern == null ? 43 : $pathPattern.hashCode());
        final java.lang.Object $remark = this.getRemark();
        result = result * PRIME + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OpenEndpointSaveRequest(code=" + this.getCode() + ", name=" + this.getName() + ", httpMethod=" + this.getHttpMethod() + ", pathPattern=" + this.getPathPattern() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ")";
    }
}
