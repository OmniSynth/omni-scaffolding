package com.omni.scaffolding.modules.system.dto.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * 登录请求体。
 */
public class LoginRequest {
    /**
     * 登录用户名。
     */
    @NotBlank(message = "用户名不能为空")
    private String username;
    /**
     * 明文密码（仅传输层出现，落库前必须哈希）。
     */
    @NotBlank(message = "密码不能为空")
    private String password;
    /**
     * 验证码 ID（{@code GET /api/auth/captcha} 返回；关闭验证码时可空）。
     */
    private String captchaId;
    /**
     * 验证码答案。
     */
    private String captchaCode;

    /** 无参构造，供反序列化使用。 */
    public LoginRequest() {
    }

    /**
     * 登录用户名。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 明文密码（仅传输层出现，落库前必须哈希）。
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * 验证码 ID（{@code GET /api/auth/captcha} 返回；关闭验证码时可空）。
     */
    public String getCaptchaId() {
        return this.captchaId;
    }

    /**
     * 验证码答案。
     */
    public String getCaptchaCode() {
        return this.captchaCode;
    }

    /**
     * 登录用户名。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 明文密码（仅传输层出现，落库前必须哈希）。
     */
    public void setPassword(final String password) {
        this.password = password;
    }

    /**
     * 验证码 ID（{@code GET /api/auth/captcha} 返回；关闭验证码时可空）。
     */
    public void setCaptchaId(final String captchaId) {
        this.captchaId = captchaId;
    }

    /**
     * 验证码答案。
     */
    public void setCaptchaCode(final String captchaCode) {
        this.captchaCode = captchaCode;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof LoginRequest)) return false;
        final LoginRequest other = (LoginRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$password = this.getPassword();
        final java.lang.Object other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) return false;
        final java.lang.Object this$captchaId = this.getCaptchaId();
        final java.lang.Object other$captchaId = other.getCaptchaId();
        if (this$captchaId == null ? other$captchaId != null : !this$captchaId.equals(other$captchaId)) return false;
        final java.lang.Object this$captchaCode = this.getCaptchaCode();
        final java.lang.Object other$captchaCode = other.getCaptchaCode();
        if (this$captchaCode == null ? other$captchaCode != null : !this$captchaCode.equals(other$captchaCode)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof LoginRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $password = this.getPassword();
        result = result * PRIME + ($password == null ? 43 : $password.hashCode());
        final java.lang.Object $captchaId = this.getCaptchaId();
        result = result * PRIME + ($captchaId == null ? 43 : $captchaId.hashCode());
        final java.lang.Object $captchaCode = this.getCaptchaCode();
        result = result * PRIME + ($captchaCode == null ? 43 : $captchaCode.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "LoginRequest(username=" + this.getUsername() + ", password=" + this.getPassword() + ", captchaId=" + this.getCaptchaId() + ", captchaCode=" + this.getCaptchaCode() + ")";
    }
}
