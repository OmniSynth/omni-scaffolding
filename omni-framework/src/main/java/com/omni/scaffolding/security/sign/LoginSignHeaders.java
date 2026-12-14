package com.omni.scaffolding.security.sign;

/**
 * 登录 ticket 请求头常量（与前端 {@code signHeaders.ts} 对齐）。
 */
public final class LoginSignHeaders {

    /**
     * 服务端签发的一次性登录 ticket；客户端先 {@code GET /api/auth/login-ticket} 再随登录提交。
     */
    public static final String TICKET = "X-Omni-Login-Ticket";

    private LoginSignHeaders() {
    }
}
