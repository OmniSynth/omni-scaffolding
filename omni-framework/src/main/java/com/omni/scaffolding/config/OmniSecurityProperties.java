package com.omni.scaffolding.config;

import com.omni.scaffolding.security.xss.XssMode;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

/**
 * 安全相关外部化配置，前缀 {@code omni.security}。
 *
 * <p>生产环境务必通过环境变量覆盖 {@code jwt.secret}（至少 32 字节），勿使用仓库中的开发默认值。
 */
@Component
@ConfigurationProperties(prefix = "omni.security")
public class OmniSecurityProperties {
    private Jwt jwt = new Jwt();
    /**
     * 匿名可访问路径（登录、健康检查、开放 API 等）。
     */
    private List<String> permitAll = new ArrayList<>();
    /**
     * XSS 输入防护配置。
     */
    private Xss xss = new Xss();
    /**
     * 请求攻击拦截（WAF 探针）配置。
     */
    private Waf waf = new Waf();
    /**
     * 动态权限：开启后每次请求从库/缓存重载权限，角色变更无需重新登录；关闭则仅信任 JWT（性能更好）。
     */
    private DynamicPermission dynamicPermission = new DynamicPermission();
    /**
     * 登录接口 HMAC 加签与防爆破（时间窗 + nonce + IP 限流）。
     */
    private Sign sign = new Sign();
    /**
     * 登录图形验证码。
     */
    private Captcha captcha = new Captcha();
    /**
     * 登录失败锁定（按用户名）。
     */
    private LoginLock loginLock = new LoginLock();
    /**
     * 同账号最大同时在线设备数（踢最旧）。
     */
    private SessionLimit sessionLimit = new SessionLimit();
    /**
     * 密码复杂度与强制改密策略。
     */
    private PasswordPolicy passwordPolicy = new PasswordPolicy();
    /**
     * 全局 IP 白名单兜底（逗号分隔），供 {@code @IpWhitelist} 使用；
     * 优先读表 {@code sys_ip_whitelist}，表无启用记录时才回退到本配置。
     */
    private String ipWhitelist = "127.0.0.1,0:0:0:0:0:0:0:1";
    /**
     * 浏览器 CORS；生产需把站点 Origin（含协议）加入白名单，否则登录等带 Origin 的请求会被拒。
     */
    private Cors cors = new Cors();
    /**
     * 启动时写入 admin 的初始密码（环境变量 {@code OMNI_ADMIN_INITIAL_PASSWORD}）。
     * 为空则跳过；非空时仅当当前仍为演示口令才更新。
     */
    private String bootstrapAdminPassword;


    public static class Jwt {
        /**
         * HMAC 签名密钥。
         */
        private String secret;
        /**
         * Token 过期毫秒数，默认 24h。
         */
        private long expirationMs = 86400000L;

        public Jwt() {
        }

        /**
         * HMAC 签名密钥。
         */
        public String getSecret() {
            return this.secret;
        }

        /**
         * Token 过期毫秒数，默认 24h。
         */
        public long getExpirationMs() {
            return this.expirationMs;
        }

        /**
         * HMAC 签名密钥。
         */
        public void setSecret(final String secret) {
            this.secret = secret;
        }

        /**
         * Token 过期毫秒数，默认 24h。
         */
        public void setExpirationMs(final long expirationMs) {
            this.expirationMs = expirationMs;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Jwt)) return false;
            final OmniSecurityProperties.Jwt other = (OmniSecurityProperties.Jwt) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.getExpirationMs() != other.getExpirationMs()) return false;
            final java.lang.Object this$secret = this.getSecret();
            final java.lang.Object other$secret = other.getSecret();
            if (this$secret == null ? other$secret != null : !this$secret.equals(other$secret)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Jwt;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final long $expirationMs = this.getExpirationMs();
            result = result * PRIME + (int) ($expirationMs >>> 32 ^ $expirationMs);
            final java.lang.Object $secret = this.getSecret();
            result = result * PRIME + ($secret == null ? 43 : $secret.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Jwt(secret=" + this.getSecret() + ", expirationMs=" + this.getExpirationMs() + ")";
        }
    }


    /**
     * XSS 过滤器与清洗策略。
     */
    public static class Xss {
        /**
         * 是否启用 XSS 请求清洗过滤器，默认开启。
         */
        private boolean enabled = true;
        /**
         * 清洗模式：{@link XssMode#STRIP}（默认）或 {@link XssMode#ESCAPE}。
         */
        private XssMode mode = XssMode.STRIP;
        /**
         * 不经过 XSS 清洗的路径 Ant 模式（如文档、健康检查、大文件上传入口）。
         */
        private List<String> excludePathPatterns = new ArrayList<>(List.of("/actuator/**", "/druid/**"));

        public Xss() {
        }

        /**
         * 是否启用 XSS 请求清洗过滤器，默认开启。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 清洗模式：{@link XssMode#STRIP}（默认）或 {@link XssMode#ESCAPE}。
         */
        public XssMode getMode() {
            return this.mode;
        }

        /**
         * 不经过 XSS 清洗的路径 Ant 模式（如文档、健康检查、大文件上传入口）。
         */
        public List<String> getExcludePathPatterns() {
            return this.excludePathPatterns;
        }

        /**
         * 是否启用 XSS 请求清洗过滤器，默认开启。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * 清洗模式：{@link XssMode#STRIP}（默认）或 {@link XssMode#ESCAPE}。
         */
        public void setMode(final XssMode mode) {
            this.mode = mode;
        }

        /**
         * 不经过 XSS 清洗的路径 Ant 模式（如文档、健康检查、大文件上传入口）。
         */
        public void setExcludePathPatterns(final List<String> excludePathPatterns) {
            this.excludePathPatterns = excludePathPatterns;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Xss)) return false;
            final OmniSecurityProperties.Xss other = (OmniSecurityProperties.Xss) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            final java.lang.Object this$mode = this.getMode();
            final java.lang.Object other$mode = other.getMode();
            if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) return false;
            final java.lang.Object this$excludePathPatterns = this.getExcludePathPatterns();
            final java.lang.Object other$excludePathPatterns = other.getExcludePathPatterns();
            if (this$excludePathPatterns == null ? other$excludePathPatterns != null : !this$excludePathPatterns.equals(other$excludePathPatterns)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Xss;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            final java.lang.Object $mode = this.getMode();
            result = result * PRIME + ($mode == null ? 43 : $mode.hashCode());
            final java.lang.Object $excludePathPatterns = this.getExcludePathPatterns();
            result = result * PRIME + ($excludePathPatterns == null ? 43 : $excludePathPatterns.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Xss(enabled=" + this.isEnabled() + ", mode=" + this.getMode() + ", excludePathPatterns=" + this.getExcludePathPatterns() + ")";
        }
    }


    /**
     * 请求攻击拦截（WAF 探针）配置。
     */
    public static class Waf {
        /**
         * 是否启用攻击拦截过滤器，默认开启。
         */
        private boolean enabled = true;
        /**
         * 不经过 WAF 拦截的路径 Ant 模式（健康检查、大文件上传等）。
         */
        private List<String> excludePathPatterns = new ArrayList<>(List.of(
                "/actuator/health/**",
                "/actuator/info"));
        /**
         * 正文扫描字节上限；超出则仅扫描 URI / Query / Header。
         */
        private int maxBodyScanBytes = 65536;
        /**
         * 拦截时对外统一文案（不回显具体规则）。
         */
        private String blockMessage = "请求包含非法内容";

        public Waf() {
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public List<String> getExcludePathPatterns() {
            return this.excludePathPatterns;
        }

        public int getMaxBodyScanBytes() {
            return this.maxBodyScanBytes;
        }

        public String getBlockMessage() {
            return this.blockMessage;
        }

        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        public void setExcludePathPatterns(final List<String> excludePathPatterns) {
            this.excludePathPatterns = excludePathPatterns;
        }

        public void setMaxBodyScanBytes(final int maxBodyScanBytes) {
            this.maxBodyScanBytes = maxBodyScanBytes;
        }

        public void setBlockMessage(final String blockMessage) {
            this.blockMessage = blockMessage;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Waf)) return false;
            final OmniSecurityProperties.Waf other = (OmniSecurityProperties.Waf) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            if (this.getMaxBodyScanBytes() != other.getMaxBodyScanBytes()) return false;
            final java.lang.Object this$excludePathPatterns = this.getExcludePathPatterns();
            final java.lang.Object other$excludePathPatterns = other.getExcludePathPatterns();
            if (this$excludePathPatterns == null ? other$excludePathPatterns != null : !this$excludePathPatterns.equals(other$excludePathPatterns)) return false;
            final java.lang.Object this$blockMessage = this.getBlockMessage();
            final java.lang.Object other$blockMessage = other.getBlockMessage();
            if (this$blockMessage == null ? other$blockMessage != null : !this$blockMessage.equals(other$blockMessage)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Waf;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            result = result * PRIME + this.getMaxBodyScanBytes();
            final java.lang.Object $excludePathPatterns = this.getExcludePathPatterns();
            result = result * PRIME + ($excludePathPatterns == null ? 43 : $excludePathPatterns.hashCode());
            final java.lang.Object $blockMessage = this.getBlockMessage();
            result = result * PRIME + ($blockMessage == null ? 43 : $blockMessage.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Waf(enabled=" + this.isEnabled() + ", excludePathPatterns=" + this.getExcludePathPatterns()
                    + ", maxBodyScanBytes=" + this.getMaxBodyScanBytes() + ", blockMessage=" + this.getBlockMessage() + ")";
        }
    }


    /**
     * 动态权限开关。
     */
    public static class DynamicPermission {
        /**
         * 是否启用动态权限。默认关闭，避免每请求查权限带来的开销。
         */
        private boolean enabled = false;

        public DynamicPermission() {
        }

        /**
         * 是否启用动态权限。默认关闭，避免每请求查权限带来的开销。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 是否启用动态权限。默认关闭，避免每请求查权限带来的开销。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.DynamicPermission)) return false;
            final OmniSecurityProperties.DynamicPermission other = (OmniSecurityProperties.DynamicPermission) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.DynamicPermission;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.DynamicPermission(enabled=" + this.isEnabled() + ")";
        }
    }


    /**
     * 登录 ticket 配置。
     *
     * <p>客户端先请求 {@code GET /api/auth/login-ticket}，再以请求头
     * {@code X-Omni-Login-Ticket} 提交一次性凭证；密钥仅留在服务端，不下发前端。
     */
    public static class Sign {
        /**
         * 是否启用登录 ticket，默认开启。
         */
        private boolean enabled = true;
        /**
         * 历史字段，登录 ticket 不再使用；文件内容签名见 {@code omni.file.sign-secret}。
         */
        private String secret;
        /**
         * ticket 有效期（秒），默认 5 分钟。
         */
        private long skewSeconds = 300L;
        /**
         * 同一 IP 在窗口内允许的登录尝试次数，默认 20。
         */
        private int ipLimit = 20;
        /**
         * IP 限流窗口秒数，默认 60。
         */
        private int ipWindowSeconds = 60;

        public Sign() {
        }

        /**
         * 是否启用登录 ticket，默认开启。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 历史字段，登录 ticket 不再使用；文件内容签名见 {@code omni.file.sign-secret}。
         */
        public String getSecret() {
            return this.secret;
        }

        /**
         * ticket 有效期（秒），默认 5 分钟。
         */
        public long getSkewSeconds() {
            return this.skewSeconds;
        }

        /**
         * 同一 IP 在窗口内允许的登录尝试次数，默认 20。
         */
        public int getIpLimit() {
            return this.ipLimit;
        }

        /**
         * IP 限流窗口秒数，默认 60。
         */
        public int getIpWindowSeconds() {
            return this.ipWindowSeconds;
        }

        /**
         * 是否启用登录 ticket，默认开启。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * 历史字段，登录 ticket 不再使用；文件内容签名见 {@code omni.file.sign-secret}。
         */
        public void setSecret(final String secret) {
            this.secret = secret;
        }

        /**
         * ticket 有效期（秒），默认 5 分钟。
         */
        public void setSkewSeconds(final long skewSeconds) {
            this.skewSeconds = skewSeconds;
        }

        /**
         * 同一 IP 在窗口内允许的登录尝试次数，默认 20。
         */
        public void setIpLimit(final int ipLimit) {
            this.ipLimit = ipLimit;
        }

        /**
         * IP 限流窗口秒数，默认 60。
         */
        public void setIpWindowSeconds(final int ipWindowSeconds) {
            this.ipWindowSeconds = ipWindowSeconds;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Sign)) return false;
            final OmniSecurityProperties.Sign other = (OmniSecurityProperties.Sign) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            if (this.getSkewSeconds() != other.getSkewSeconds()) return false;
            if (this.getIpLimit() != other.getIpLimit()) return false;
            if (this.getIpWindowSeconds() != other.getIpWindowSeconds()) return false;
            final java.lang.Object this$secret = this.getSecret();
            final java.lang.Object other$secret = other.getSecret();
            if (this$secret == null ? other$secret != null : !this$secret.equals(other$secret)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Sign;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            final long $skewSeconds = this.getSkewSeconds();
            result = result * PRIME + (int) ($skewSeconds >>> 32 ^ $skewSeconds);
            result = result * PRIME + this.getIpLimit();
            result = result * PRIME + this.getIpWindowSeconds();
            final java.lang.Object $secret = this.getSecret();
            result = result * PRIME + ($secret == null ? 43 : $secret.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Sign(enabled=" + this.isEnabled() + ", secret=" + this.getSecret() + ", skewSeconds=" + this.getSkewSeconds() + ", ipLimit=" + this.getIpLimit() + ", ipWindowSeconds=" + this.getIpWindowSeconds() + ")";
        }
    }


    /**
     * 登录图形验证码。
     */
    public static class Captcha {
        /**
         * 是否启用；关闭时登录可不传 captcha。
         */
        private boolean enabled = true;
        /**
         * 验证码 Redis TTL（秒）。
         */
        private int ttlSeconds = 120;
        /**
         * 验证码字符数。
         */
        private int length = 4;

        public Captcha() {
        }

        /**
         * 是否启用；关闭时登录可不传 captcha。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 验证码 Redis TTL（秒）。
         */
        public int getTtlSeconds() {
            return this.ttlSeconds;
        }

        /**
         * 验证码字符数。
         */
        public int getLength() {
            return this.length;
        }

        /**
         * 是否启用；关闭时登录可不传 captcha。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * 验证码 Redis TTL（秒）。
         */
        public void setTtlSeconds(final int ttlSeconds) {
            this.ttlSeconds = ttlSeconds;
        }

        /**
         * 验证码字符数。
         */
        public void setLength(final int length) {
            this.length = length;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Captcha)) return false;
            final OmniSecurityProperties.Captcha other = (OmniSecurityProperties.Captcha) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            if (this.getTtlSeconds() != other.getTtlSeconds()) return false;
            if (this.getLength() != other.getLength()) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Captcha;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            result = result * PRIME + this.getTtlSeconds();
            result = result * PRIME + this.getLength();
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Captcha(enabled=" + this.isEnabled() + ", ttlSeconds=" + this.getTtlSeconds() + ", length=" + this.getLength() + ")";
        }
    }


    /**
     * 连续登录失败后锁定账号（Redis）。
     */
    public static class LoginLock {
        /**
         * 是否启用。
         */
        private boolean enabled = true;
        /**
         * 窗口内最大失败次数。
         */
        private int maxFailures = 5;
        /**
         * 锁定时长（秒），同时作为失败计数窗口。
         */
        private int lockSeconds = 900;

        public LoginLock() {
        }

        /**
         * 是否启用。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 窗口内最大失败次数。
         */
        public int getMaxFailures() {
            return this.maxFailures;
        }

        /**
         * 锁定时长（秒），同时作为失败计数窗口。
         */
        public int getLockSeconds() {
            return this.lockSeconds;
        }

        /**
         * 是否启用。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * 窗口内最大失败次数。
         */
        public void setMaxFailures(final int maxFailures) {
            this.maxFailures = maxFailures;
        }

        /**
         * 锁定时长（秒），同时作为失败计数窗口。
         */
        public void setLockSeconds(final int lockSeconds) {
            this.lockSeconds = lockSeconds;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.LoginLock)) return false;
            final OmniSecurityProperties.LoginLock other = (OmniSecurityProperties.LoginLock) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            if (this.getMaxFailures() != other.getMaxFailures()) return false;
            if (this.getLockSeconds() != other.getLockSeconds()) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.LoginLock;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            result = result * PRIME + this.getMaxFailures();
            result = result * PRIME + this.getLockSeconds();
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.LoginLock(enabled=" + this.isEnabled() + ", maxFailures=" + this.getMaxFailures() + ", lockSeconds=" + this.getLockSeconds() + ")";
        }
    }


    /**
     * 同账号并发登录设备上限。
     *
     * <p>运行时可由系统参数 {@code sys.security.session-limit.*} 覆盖；
     * {@code maxDevices ≤ 0} 或关闭开关表示不限制。
     */
    public static class SessionLimit {
        /**
         * 是否启用并发设备限制，默认开启。
         */
        private boolean enabled = true;
        /**
         * 每用户最大同时在线设备数；≤0 表示不限制。
         */
        private int maxDevices = 3;

        public SessionLimit() {
        }

        /**
         * 是否启用并发设备限制，默认开启。
         */
        public boolean isEnabled() {
            return this.enabled;
        }

        /**
         * 每用户最大同时在线设备数；≤0 表示不限制。
         */
        public int getMaxDevices() {
            return this.maxDevices;
        }

        /**
         * 是否启用并发设备限制，默认开启。
         */
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * 每用户最大同时在线设备数；≤0 表示不限制。
         */
        public void setMaxDevices(final int maxDevices) {
            this.maxDevices = maxDevices;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.SessionLimit)) return false;
            final OmniSecurityProperties.SessionLimit other = (OmniSecurityProperties.SessionLimit) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isEnabled() != other.isEnabled()) return false;
            if (this.getMaxDevices() != other.getMaxDevices()) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.SessionLimit;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isEnabled() ? 79 : 97);
            result = result * PRIME + this.getMaxDevices();
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.SessionLimit(enabled=" + this.isEnabled() + ", maxDevices=" + this.getMaxDevices() + ")";
        }
    }


    /**
     * 密码策略：创建/重置/本人修改时校验。
     */
    public static class PasswordPolicy {
        private int minLength = 6;
        private int maxLength = 64;
        private boolean requireUppercase = false;
        private boolean requireLowercase = false;
        private boolean requireDigit = false;
        private boolean requireSpecial = false;
        /**
         * 新建用户后要求首次登录强制改密。
         */
        private boolean forceChangeOnCreate = true;
        /**
         * 管理员重置密码后要求强制改密。
         */
        private boolean forceChangeOnReset = true;

        public PasswordPolicy() {
        }

        public int getMinLength() {
            return this.minLength;
        }

        public int getMaxLength() {
            return this.maxLength;
        }

        public boolean isRequireUppercase() {
            return this.requireUppercase;
        }

        public boolean isRequireLowercase() {
            return this.requireLowercase;
        }

        public boolean isRequireDigit() {
            return this.requireDigit;
        }

        public boolean isRequireSpecial() {
            return this.requireSpecial;
        }

        /**
         * 新建用户后要求首次登录强制改密。
         */
        public boolean isForceChangeOnCreate() {
            return this.forceChangeOnCreate;
        }

        /**
         * 管理员重置密码后要求强制改密。
         */
        public boolean isForceChangeOnReset() {
            return this.forceChangeOnReset;
        }

        public void setMinLength(final int minLength) {
            this.minLength = minLength;
        }

        public void setMaxLength(final int maxLength) {
            this.maxLength = maxLength;
        }

        public void setRequireUppercase(final boolean requireUppercase) {
            this.requireUppercase = requireUppercase;
        }

        public void setRequireLowercase(final boolean requireLowercase) {
            this.requireLowercase = requireLowercase;
        }

        public void setRequireDigit(final boolean requireDigit) {
            this.requireDigit = requireDigit;
        }

        public void setRequireSpecial(final boolean requireSpecial) {
            this.requireSpecial = requireSpecial;
        }

        /**
         * 新建用户后要求首次登录强制改密。
         */
        public void setForceChangeOnCreate(final boolean forceChangeOnCreate) {
            this.forceChangeOnCreate = forceChangeOnCreate;
        }

        /**
         * 管理员重置密码后要求强制改密。
         */
        public void setForceChangeOnReset(final boolean forceChangeOnReset) {
            this.forceChangeOnReset = forceChangeOnReset;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.PasswordPolicy)) return false;
            final OmniSecurityProperties.PasswordPolicy other = (OmniSecurityProperties.PasswordPolicy) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.getMinLength() != other.getMinLength()) return false;
            if (this.getMaxLength() != other.getMaxLength()) return false;
            if (this.isRequireUppercase() != other.isRequireUppercase()) return false;
            if (this.isRequireLowercase() != other.isRequireLowercase()) return false;
            if (this.isRequireDigit() != other.isRequireDigit()) return false;
            if (this.isRequireSpecial() != other.isRequireSpecial()) return false;
            if (this.isForceChangeOnCreate() != other.isForceChangeOnCreate()) return false;
            if (this.isForceChangeOnReset() != other.isForceChangeOnReset()) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.PasswordPolicy;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + this.getMinLength();
            result = result * PRIME + this.getMaxLength();
            result = result * PRIME + (this.isRequireUppercase() ? 79 : 97);
            result = result * PRIME + (this.isRequireLowercase() ? 79 : 97);
            result = result * PRIME + (this.isRequireDigit() ? 79 : 97);
            result = result * PRIME + (this.isRequireSpecial() ? 79 : 97);
            result = result * PRIME + (this.isForceChangeOnCreate() ? 79 : 97);
            result = result * PRIME + (this.isForceChangeOnReset() ? 79 : 97);
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.PasswordPolicy(minLength=" + this.getMinLength() + ", maxLength=" + this.getMaxLength() + ", requireUppercase=" + this.isRequireUppercase() + ", requireLowercase=" + this.isRequireLowercase() + ", requireDigit=" + this.isRequireDigit() + ", requireSpecial=" + this.isRequireSpecial() + ", forceChangeOnCreate=" + this.isForceChangeOnCreate() + ", forceChangeOnReset=" + this.isForceChangeOnReset() + ")";
        }
    }


    /**
     * CORS 白名单。
     *
     * <p>支持 {@link CorsConfiguration#setAllowedOriginPatterns} 通配（如 {@code http://localhost:*}）。
     * nginx 同源反代时浏览器仍会带 Origin，未命中白名单会返回 {@code Invalid CORS request}。
     */
    public static class Cors {
        /**
         * 允许的 Origin 模式列表；默认仅本机 / 局域网 Vite 开发端口。
         */
        private List<String> allowedOriginPatterns = new ArrayList<>(List.of("http://localhost:*", "http://127.0.0.1:*", "http://192.168.*.*:*", "http://10.*.*.*:*", "http://172.*.*.*:*"));

        public Cors() {
        }

        /**
         * 允许的 Origin 模式列表；默认仅本机 / 局域网 Vite 开发端口。
         */
        public List<String> getAllowedOriginPatterns() {
            return this.allowedOriginPatterns;
        }

        /**
         * 允许的 Origin 模式列表；默认仅本机 / 局域网 Vite 开发端口。
         */
        public void setAllowedOriginPatterns(final List<String> allowedOriginPatterns) {
            this.allowedOriginPatterns = allowedOriginPatterns;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniSecurityProperties.Cors)) return false;
            final OmniSecurityProperties.Cors other = (OmniSecurityProperties.Cors) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$allowedOriginPatterns = this.getAllowedOriginPatterns();
            final java.lang.Object other$allowedOriginPatterns = other.getAllowedOriginPatterns();
            if (this$allowedOriginPatterns == null ? other$allowedOriginPatterns != null : !this$allowedOriginPatterns.equals(other$allowedOriginPatterns)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniSecurityProperties.Cors;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $allowedOriginPatterns = this.getAllowedOriginPatterns();
            result = result * PRIME + ($allowedOriginPatterns == null ? 43 : $allowedOriginPatterns.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniSecurityProperties.Cors(allowedOriginPatterns=" + this.getAllowedOriginPatterns() + ")";
        }
    }

    public OmniSecurityProperties() {
    }

    public Jwt getJwt() {
        return this.jwt;
    }

    /**
     * 匿名可访问路径（登录、健康检查、开放 API 等）。
     */
    public List<String> getPermitAll() {
        return this.permitAll;
    }

    /**
     * XSS 输入防护配置。
     */
    public Xss getXss() {
        return this.xss;
    }

    /**
     * 请求攻击拦截（WAF 探针）配置。
     */
    public Waf getWaf() {
        return this.waf;
    }

    /**
     * 动态权限：开启后每次请求从库/缓存重载权限，角色变更无需重新登录；关闭则仅信任 JWT（性能更好）。
     */
    public DynamicPermission getDynamicPermission() {
        return this.dynamicPermission;
    }

    /**
     * 登录接口 HMAC 加签与防爆破（时间窗 + nonce + IP 限流）。
     */
    public Sign getSign() {
        return this.sign;
    }

    /**
     * 登录图形验证码。
     */
    public Captcha getCaptcha() {
        return this.captcha;
    }

    /**
     * 登录失败锁定（按用户名）。
     */
    public LoginLock getLoginLock() {
        return this.loginLock;
    }

    /**
     * 同账号最大同时在线设备数（踢最旧）。
     */
    public SessionLimit getSessionLimit() {
        return this.sessionLimit;
    }

    /**
     * 密码复杂度与强制改密策略。
     */
    public PasswordPolicy getPasswordPolicy() {
        return this.passwordPolicy;
    }

    /**
     * 全局 IP 白名单兜底（逗号分隔），供 {@code @IpWhitelist} 使用；
     * 优先读表 {@code sys_ip_whitelist}，表无启用记录时才回退到本配置。
     */
    public String getIpWhitelist() {
        return this.ipWhitelist;
    }

    /**
     * 浏览器 CORS；生产需把站点 Origin（含协议）加入白名单，否则登录等带 Origin 的请求会被拒。
     */
    public Cors getCors() {
        return this.cors;
    }

    /**
     * 启动时写入 admin 的初始密码（环境变量 {@code OMNI_ADMIN_INITIAL_PASSWORD}）。
     * 为空则跳过；非空时仅当当前仍为演示口令才更新。
     */
    public String getBootstrapAdminPassword() {
        return this.bootstrapAdminPassword;
    }

    public void setJwt(final Jwt jwt) {
        this.jwt = jwt;
    }

    /**
     * 匿名可访问路径（登录、健康检查、开放 API 等）。
     */
    public void setPermitAll(final List<String> permitAll) {
        this.permitAll = permitAll;
    }

    /**
     * XSS 输入防护配置。
     */
    public void setXss(final Xss xss) {
        this.xss = xss;
    }

    /**
     * 请求攻击拦截（WAF 探针）配置。
     */
    public void setWaf(final Waf waf) {
        this.waf = waf;
    }

    /**
     * 动态权限：开启后每次请求从库/缓存重载权限，角色变更无需重新登录；关闭则仅信任 JWT（性能更好）。
     */
    public void setDynamicPermission(final DynamicPermission dynamicPermission) {
        this.dynamicPermission = dynamicPermission;
    }

    /**
     * 登录接口 HMAC 加签与防爆破（时间窗 + nonce + IP 限流）。
     */
    public void setSign(final Sign sign) {
        this.sign = sign;
    }

    /**
     * 登录图形验证码。
     */
    public void setCaptcha(final Captcha captcha) {
        this.captcha = captcha;
    }

    /**
     * 登录失败锁定（按用户名）。
     */
    public void setLoginLock(final LoginLock loginLock) {
        this.loginLock = loginLock;
    }

    /**
     * 同账号最大同时在线设备数（踢最旧）。
     */
    public void setSessionLimit(final SessionLimit sessionLimit) {
        this.sessionLimit = sessionLimit;
    }

    /**
     * 密码复杂度与强制改密策略。
     */
    public void setPasswordPolicy(final PasswordPolicy passwordPolicy) {
        this.passwordPolicy = passwordPolicy;
    }

    /**
     * 全局 IP 白名单兜底（逗号分隔），供 {@code @IpWhitelist} 使用；
     * 优先读表 {@code sys_ip_whitelist}，表无启用记录时才回退到本配置。
     */
    public void setIpWhitelist(final String ipWhitelist) {
        this.ipWhitelist = ipWhitelist;
    }

    /**
     * 浏览器 CORS；生产需把站点 Origin（含协议）加入白名单，否则登录等带 Origin 的请求会被拒。
     */
    public void setCors(final Cors cors) {
        this.cors = cors;
    }

    /**
     * 启动时写入 admin 的初始密码（环境变量 {@code OMNI_ADMIN_INITIAL_PASSWORD}）。
     * 为空则跳过；非空时仅当当前仍为演示口令才更新。
     */
    public void setBootstrapAdminPassword(final String bootstrapAdminPassword) {
        this.bootstrapAdminPassword = bootstrapAdminPassword;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OmniSecurityProperties)) return false;
        final OmniSecurityProperties other = (OmniSecurityProperties) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$jwt = this.getJwt();
        final java.lang.Object other$jwt = other.getJwt();
        if (this$jwt == null ? other$jwt != null : !this$jwt.equals(other$jwt)) return false;
        final java.lang.Object this$permitAll = this.getPermitAll();
        final java.lang.Object other$permitAll = other.getPermitAll();
        if (this$permitAll == null ? other$permitAll != null : !this$permitAll.equals(other$permitAll)) return false;
        final java.lang.Object this$xss = this.getXss();
        final java.lang.Object other$xss = other.getXss();
        if (this$xss == null ? other$xss != null : !this$xss.equals(other$xss)) return false;
        final java.lang.Object this$waf = this.getWaf();
        final java.lang.Object other$waf = other.getWaf();
        if (this$waf == null ? other$waf != null : !this$waf.equals(other$waf)) return false;
        final java.lang.Object this$dynamicPermission = this.getDynamicPermission();
        final java.lang.Object other$dynamicPermission = other.getDynamicPermission();
        if (this$dynamicPermission == null ? other$dynamicPermission != null : !this$dynamicPermission.equals(other$dynamicPermission)) return false;
        final java.lang.Object this$sign = this.getSign();
        final java.lang.Object other$sign = other.getSign();
        if (this$sign == null ? other$sign != null : !this$sign.equals(other$sign)) return false;
        final java.lang.Object this$captcha = this.getCaptcha();
        final java.lang.Object other$captcha = other.getCaptcha();
        if (this$captcha == null ? other$captcha != null : !this$captcha.equals(other$captcha)) return false;
        final java.lang.Object this$loginLock = this.getLoginLock();
        final java.lang.Object other$loginLock = other.getLoginLock();
        if (this$loginLock == null ? other$loginLock != null : !this$loginLock.equals(other$loginLock)) return false;
        final java.lang.Object this$sessionLimit = this.getSessionLimit();
        final java.lang.Object other$sessionLimit = other.getSessionLimit();
        if (this$sessionLimit == null ? other$sessionLimit != null : !this$sessionLimit.equals(other$sessionLimit)) return false;
        final java.lang.Object this$passwordPolicy = this.getPasswordPolicy();
        final java.lang.Object other$passwordPolicy = other.getPasswordPolicy();
        if (this$passwordPolicy == null ? other$passwordPolicy != null : !this$passwordPolicy.equals(other$passwordPolicy)) return false;
        final java.lang.Object this$ipWhitelist = this.getIpWhitelist();
        final java.lang.Object other$ipWhitelist = other.getIpWhitelist();
        if (this$ipWhitelist == null ? other$ipWhitelist != null : !this$ipWhitelist.equals(other$ipWhitelist)) return false;
        final java.lang.Object this$cors = this.getCors();
        final java.lang.Object other$cors = other.getCors();
        if (this$cors == null ? other$cors != null : !this$cors.equals(other$cors)) return false;
        final java.lang.Object this$bootstrapAdminPassword = this.getBootstrapAdminPassword();
        final java.lang.Object other$bootstrapAdminPassword = other.getBootstrapAdminPassword();
        if (this$bootstrapAdminPassword == null ? other$bootstrapAdminPassword != null : !this$bootstrapAdminPassword.equals(other$bootstrapAdminPassword)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OmniSecurityProperties;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $jwt = this.getJwt();
        result = result * PRIME + ($jwt == null ? 43 : $jwt.hashCode());
        final java.lang.Object $permitAll = this.getPermitAll();
        result = result * PRIME + ($permitAll == null ? 43 : $permitAll.hashCode());
        final java.lang.Object $xss = this.getXss();
        result = result * PRIME + ($xss == null ? 43 : $xss.hashCode());
        final java.lang.Object $waf = this.getWaf();
        result = result * PRIME + ($waf == null ? 43 : $waf.hashCode());
        final java.lang.Object $dynamicPermission = this.getDynamicPermission();
        result = result * PRIME + ($dynamicPermission == null ? 43 : $dynamicPermission.hashCode());
        final java.lang.Object $sign = this.getSign();
        result = result * PRIME + ($sign == null ? 43 : $sign.hashCode());
        final java.lang.Object $captcha = this.getCaptcha();
        result = result * PRIME + ($captcha == null ? 43 : $captcha.hashCode());
        final java.lang.Object $loginLock = this.getLoginLock();
        result = result * PRIME + ($loginLock == null ? 43 : $loginLock.hashCode());
        final java.lang.Object $sessionLimit = this.getSessionLimit();
        result = result * PRIME + ($sessionLimit == null ? 43 : $sessionLimit.hashCode());
        final java.lang.Object $passwordPolicy = this.getPasswordPolicy();
        result = result * PRIME + ($passwordPolicy == null ? 43 : $passwordPolicy.hashCode());
        final java.lang.Object $ipWhitelist = this.getIpWhitelist();
        result = result * PRIME + ($ipWhitelist == null ? 43 : $ipWhitelist.hashCode());
        final java.lang.Object $cors = this.getCors();
        result = result * PRIME + ($cors == null ? 43 : $cors.hashCode());
        final java.lang.Object $bootstrapAdminPassword = this.getBootstrapAdminPassword();
        result = result * PRIME + ($bootstrapAdminPassword == null ? 43 : $bootstrapAdminPassword.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OmniSecurityProperties(jwt=" + this.getJwt() + ", permitAll=" + this.getPermitAll() + ", xss=" + this.getXss()
                + ", waf=" + this.getWaf() + ", dynamicPermission=" + this.getDynamicPermission() + ", sign=" + this.getSign()
                + ", captcha=" + this.getCaptcha() + ", loginLock=" + this.getLoginLock() + ", sessionLimit=" + this.getSessionLimit()
                + ", passwordPolicy=" + this.getPasswordPolicy() + ", ipWhitelist=" + this.getIpWhitelist() + ", cors=" + this.getCors()
                + ", bootstrapAdminPassword=" + this.getBootstrapAdminPassword() + ")";
    }
}
