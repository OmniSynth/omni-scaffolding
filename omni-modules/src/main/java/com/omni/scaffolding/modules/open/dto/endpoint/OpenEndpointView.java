package com.omni.scaffolding.modules.open.dto.endpoint;

/**
 * 开放接口目录读模型。
 */
public class OpenEndpointView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 接口编码。
     */
    private String code;
    /**
     * 接口名称。
     */
    private String name;
    /**
     * HTTP 方法（含 {@code *}）。
     */
    private String httpMethod;
    /**
     * Ant 路径模式。
     */
    private String pathPattern;
    /**
     * 备注。
     */
    private String remark;
    /**
     * 是否启用。
     */
    private Boolean status;

    /** 无参构造，供反序列化使用。 */
    public OpenEndpointView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 接口编码。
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
     * HTTP 方法（含 {@code *}）。
     */
    public String getHttpMethod() {
        return this.httpMethod;
    }

    /**
     * Ant 路径模式。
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
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 接口编码。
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
     * HTTP 方法（含 {@code *}）。
     */
    public void setHttpMethod(final String httpMethod) {
        this.httpMethod = httpMethod;
    }

    /**
     * Ant 路径模式。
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
        if (!(o instanceof OpenEndpointView)) return false;
        final OpenEndpointView other = (OpenEndpointView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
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
        return other instanceof OpenEndpointView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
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
        return "OpenEndpointView(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", httpMethod=" + this.getHttpMethod() + ", pathPattern=" + this.getPathPattern() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ")";
    }
}
