package com.omni.scaffolding.security.sign;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.cache.RedisKeys;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.config.OmniSecurityProperties;
import com.omni.scaffolding.infra.ratelimit.RedisRateLimiter;
import com.omni.scaffolding.infra.redis.RedisService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.time.Duration;
import java.util.UUID;

/**
 * 登录 ticket：服务端签发一次性凭证并在签发/校验两侧做 IP 限流。
 *
 * <p>密钥仅留在服务端（Redis 存 ticket），前端只回传 {@link LoginSignHeaders#TICKET}，
 * 不再使用浏览器侧 HMAC 共享密钥。
 */
@Service
public class LoginSignService {
    private final OmniSecurityProperties securityProperties;
    private final RedisService redisService;
    private final RedisRateLimiter redisRateLimiter;

    /**
     * 签发一次性登录 ticket；未启用时返回 {@link LoginTicketView#disabled()}。
     *
     * <p>签发前按 IP 限流，防止刷 Redis；TTL 取 {@code omni.security.sign.skew-seconds}（至少 30 秒）。
     *
     * @param clientIp 客户端 IP（限流维度）
     * @return ticket 读模型
     */
    public LoginTicketView issueTicket(String clientIp) {
        OmniSecurityProperties.Sign cfg = securityProperties.getSign();
        if (cfg == null || !cfg.isEnabled()) {
            return LoginTicketView.disabled();
        }
        assertIpRate(clientIp, cfg);
        long ttlSeconds = Math.max(30L, cfg.getSkewSeconds());
        String ticket = UUID.randomUUID().toString().replace("-", "");
        boolean stored = redisService.setIfAbsent(RedisKeys.loginTicket(ticket), "1", Duration.ofSeconds(ttlSeconds));
        if (!stored) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "登录凭证签发失败");
        }
        return new LoginTicketView(true, ticket, ttlSeconds);
    }

    /**
     * 校验并一次性消费登录 ticket；未启用时直接放行。
     *
     * <p>校验前按同一 IP 限流 Key 计数；消费失败（不存在/已用）返回 401。
     *
     * @param ticket   客户端回传的 ticket
     * @param clientIp 客户端 IP（限流维度）
     */
    public void verify(String ticket, String clientIp) {
        OmniSecurityProperties.Sign cfg = securityProperties.getSign();
        if (cfg == null || !cfg.isEnabled()) {
            return;
        }
        assertIpRate(clientIp, cfg);
        if (!StringUtils.hasText(ticket)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "缺少登录凭证");
        }
        String value = ticket.trim();
        if (value.length() < 16 || value.length() > 64) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "登录凭证无效");
        }
        boolean consumed = redisService.delete(RedisKeys.loginTicket(value));
        if (!consumed) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "登录凭证无效或已使用");
        }
    }

    /**
     * 按 IP 申请登录窗口许可；超限抛 429。
     *
     * @param clientIp 客户端 IP；空则归为 {@code unknown}
     * @param cfg      登录 ticket 配置（limit / window）
     */
    private void assertIpRate(String clientIp, OmniSecurityProperties.Sign cfg) {
        String ip = StringUtils.hasText(clientIp) ? clientIp.trim() : "unknown";
        if (!redisRateLimiter.tryAcquire(RedisKeys.loginIpRate(ip), cfg.getIpLimit(), cfg.getIpWindowSeconds())) {
            throw new BusinessException(ErrorCode.TOO_MANY_REQUESTS, "登录过于频繁，请稍后再试");
        }
    }

    public LoginSignService(final OmniSecurityProperties securityProperties, final RedisService redisService, final RedisRateLimiter redisRateLimiter) {
        this.securityProperties = securityProperties;
        this.redisService = redisService;
        this.redisRateLimiter = redisRateLimiter;
    }
}
