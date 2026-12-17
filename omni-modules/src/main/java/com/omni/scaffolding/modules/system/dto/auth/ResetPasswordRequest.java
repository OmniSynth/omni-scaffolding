package com.omni.scaffolding.modules.system.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 管理员重置用户密码请求体。
 */
public class ResetPasswordRequest {
    /**
     * 新明文密码，6~64 位；服务端 BCrypt 后落库。
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 64, message = "密码长度须在 6~64 之间")
    private String password;

    /** 无参构造，供反序列化使用。 */
    public ResetPasswordRequest() {
    }

    /**
     * 新明文密码，6~64 位；服务端 BCrypt 后落库。
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * 新明文密码，6~64 位；服务端 BCrypt 后落库。
     */
    public void setPassword(final String password) {
        this.password = password;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ResetPasswordRequest)) return false;
        final ResetPasswordRequest other = (ResetPasswordRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$password = this.getPassword();
        final java.lang.Object other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ResetPasswordRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $password = this.getPassword();
        result = result * PRIME + ($password == null ? 43 : $password.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ResetPasswordRequest(password=" + this.getPassword() + ")";
    }
}
