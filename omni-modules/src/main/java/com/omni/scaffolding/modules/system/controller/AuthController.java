package com.omni.scaffolding.modules.system.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.desensitize.WithoutDesensitize;
import com.omni.scaffolding.common.util.IpUtils;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.modules.system.dto.auth.ChangePasswordRequest;
import com.omni.scaffolding.modules.system.dto.auth.CurrentUserView;
import com.omni.scaffolding.modules.system.dto.auth.LoginRequest;
import com.omni.scaffolding.modules.system.dto.auth.LoginResponse;
import com.omni.scaffolding.modules.system.service.AuthService;
import com.omni.scaffolding.security.captcha.CaptchaChallenge;
import com.omni.scaffolding.security.sign.LoginSignHeaders;
import com.omni.scaffolding.security.sign.LoginTicketView;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证接口：登录换取 JWT；拉取当前用户与侧栏菜单；本人修改密码。
 *
 * <p>{@code /login}、{@code /login-ticket}、{@code /captcha} 在 Security 白名单中；
 * 登录需先取服务端 ticket（见 {@link LoginSignHeaders}），再提交账号密码；
 * {@code /me}、{@code /password} 需已认证。
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 获取登录图形验证码（未启用时 {@code enabled=false}）。
     *
     * @return 验证码挑战
     */
    @GetMapping("/captcha")
    @RateLimiter(name = "api")
    public ApiResponse<CaptchaChallenge> captcha() {
        return ApiResponse.ok(authService.createCaptcha());
    }

    /**
     * 签发一次性登录 ticket（Security 白名单；未启用时 {@code enabled=false}）。
     *
     * <p>服务端按 IP 限流；客户端须在随后的 {@code /login} 请求头携带
     * {@link LoginSignHeaders#TICKET}。
     *
     * @param httpRequest HTTP 请求，用于解析客户端 IP
     * @return ticket 读模型
     */
    @GetMapping("/login-ticket")
    @RateLimiter(name = "api")
    public ApiResponse<LoginTicketView> loginTicket(HttpServletRequest httpRequest) {
        String ip = IpUtils.resolveClientIp(
                httpRequest.getHeader("X-Forwarded-For"),
                httpRequest.getHeader("X-Real-IP"),
                httpRequest.getRemoteAddr());
        return ApiResponse.ok(authService.createLoginTicket(ip));
    }

    /**
     * 登录并获取 JWT（需服务端 ticket）。
     *
     * @param request     登录请求
     * @param httpRequest HTTP 请求，用于解析 IP 与 ticket 头
     * @return 访问令牌与权限摘要
     */
    @PostMapping("/login")
    @RateLimiter(name = "api")
    @RepeatSubmit
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request,
                                            HttpServletRequest httpRequest) {
        String ip = IpUtils.resolveClientIp(
                httpRequest.getHeader("X-Forwarded-For"),
                httpRequest.getHeader("X-Real-IP"),
                httpRequest.getRemoteAddr());
        return ApiResponse.ok(authService.login(
                request,
                ip,
                httpRequest.getHeader("User-Agent"),
                httpRequest.getHeader(LoginSignHeaders.TICKET)));
    }

    /**
     * 当前用户资料与侧栏菜单。
     *
     * @return 个人中心读模型（明文）
     */
    @GetMapping("/me")
    @RateLimiter(name = "api")
    @WithoutDesensitize
    public ApiResponse<CurrentUserView> me() {
        return ApiResponse.ok(authService.currentUser());
    }

    /**
     * 当前用户修改密码。
     *
     * @param request 修改密码请求
     * @return 空成功响应
     */
    @PutMapping("/password")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "个人中心", action = "修改密码")
    public ApiResponse<Void> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(request);
        return ApiResponse.ok();
    }

    /**
     * 退出登录（当前令牌失效）。
     *
     * @return 空成功响应
     */
    @PostMapping("/logout")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "认证", action = "退出登录")
    public ApiResponse<Void> logout() {
        authService.logout();
        return ApiResponse.ok();
    }
}
