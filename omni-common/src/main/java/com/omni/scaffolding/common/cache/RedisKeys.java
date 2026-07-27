package com.omni.scaffolding.common.cache;

/**
 * 业务侧直接操作 Redis 时的 Key 常量与组装方法。
 *
 * <p>禁止在业务代码中拼接魔法前缀；Spring Cache 名称见 {@link CacheNames}。
 */
public final class RedisKeys {

    /**
     * IP 白名单接口今日访问计数前缀：{@code omni:ipwl:{yyyyMMdd}:{ip}}。
     */
    public static final String IP_WHITELIST_VISIT_PREFIX = "omni:ipwl:";

    /**
     * 当日访问合计后缀（与 IP 并列）。
     */
    public static final String IP_WHITELIST_VISIT_TOTAL_SUFFIX = "__total__";

    /**
     * 在线会话 JSON 前缀：{@code omni:online:session:{jti}}。
     */
    public static final String ONLINE_SESSION_PREFIX = "omni:online:session:";

    /**
     * 用户会话 jti 集合前缀：{@code omni:online:user:{userId}}。
     */
    public static final String ONLINE_USER_PREFIX = "omni:online:user:";

    /**
     * 全部在线 jti 索引集合。
     */
    public static final String ONLINE_INDEX = "omni:online:index";

    /**
     * 踢下线 / 登出黑名单前缀：{@code omni:online:blacklist:{jti}}。
     */
    public static final String ONLINE_BLACKLIST_PREFIX = "omni:online:blacklist:";

    /**
     * 登录 nonce 防重放前缀：{@code login:nonce:{nonce}}。
     */
    public static final String LOGIN_NONCE_PREFIX = "login:nonce:";

    /**
     * 登录 IP 限流前缀：{@code login:ip:{ip}}。
     */
    public static final String LOGIN_IP_RATE_PREFIX = "login:ip:";

    /**
     * 登录图形验证码前缀：{@code login:captcha:{captchaId}}。
     */
    public static final String LOGIN_CAPTCHA_PREFIX = "login:captcha:";

    /**
     * 登录失败计数 / 锁定前缀：{@code login:fail:user:{username}}。
     */
    public static final String LOGIN_FAIL_USER_PREFIX = "login:fail:user:";

    /**
     * Demo 商品 SKU 分布式锁前缀：{@code lock:product:sku:{sku}}。
     */
    public static final String LOCK_PRODUCT_SKU_PREFIX = "lock:product:sku:";

    /**
     * 开放 API 每秒限流后缀（配合 RedisRateLimiter 的 rl: 前缀）：{@code open:qps:{clientId}}。
     */
    public static final String OPEN_API_QPS_PREFIX = "open:qps:";

    /**
     * 开放 API 日调用计数：{@code open:day:{clientId}:{yyyyMMdd}}。
     */
    public static final String OPEN_API_DAY_PREFIX = "open:day:";

    /**
     * 埋点事件幂等：{@code analytics:dedup:{envId}:{eventId}}。
     */
    public static final String ANALYTICS_DEDUP_PREFIX = "analytics:dedup:";

    /**
     * 埋点当日 PV：{@code analytics:pv:{envId}:{eventName}:{yyyyMMdd}}。
     */
    public static final String ANALYTICS_PV_PREFIX = "analytics:pv:";

    /**
     * 埋点当日 UV HLL：{@code analytics:uv:{envId}:{eventName}:{yyyyMMdd}}。
     */
    public static final String ANALYTICS_UV_PREFIX = "analytics:uv:";

    /**
     * 小时预聚合 PV Hash：{@code analytics:rh:{envId}:{yyyyMMddHH}}。
     */
    public static final String ANALYTICS_ROLLUP_HOUR_PREFIX = "analytics:rh:";

    /**
     * 小时预聚合 UV HLL：{@code analytics:rhll:{envId}:{yyyyMMddHH}:{event}:{dimKey}:{dimValue}}。
     */
    public static final String ANALYTICS_ROLLUP_HOUR_HLL_PREFIX = "analytics:rhll:";

    /**
     * 待刷入 MySQL 的小时桶集合。
     */
    public static final String ANALYTICS_ROLLUP_DIRTY = "analytics:rh:dirty";

    /**
     * 全量维度占位键（无维度拆解时的合计行）。
     */
    public static final String ANALYTICS_DIM_TOTAL = "_total_";

    private RedisKeys() {
    }

    /**
     * 组装某日某 IP 的访问计数 Key。
     *
     * @param day 日期 {@code yyyyMMdd}
     * @param ip  客户端 IP
     * @return Redis Key
     */
    public static String ipWhitelistVisit(String day, String ip) {
        return IP_WHITELIST_VISIT_PREFIX + day + ":" + ip;
    }

    /**
     * 组装某日访问合计 Key。
     *
     * @param day 日期 {@code yyyyMMdd}
     * @return Redis Key
     */
    public static String ipWhitelistVisitTotal(String day) {
        return IP_WHITELIST_VISIT_PREFIX + day + ":" + IP_WHITELIST_VISIT_TOTAL_SUFFIX;
    }

    /**
     * 某日访问 Key 的公共前缀（含末尾冒号），用于截取 IP 后缀。
     *
     * @param day 日期 {@code yyyyMMdd}
     * @return 前缀，如 {@code omni:ipwl:20260722:}
     */
    public static String ipWhitelistVisitDayPrefix(String day) {
        return IP_WHITELIST_VISIT_PREFIX + day + ":";
    }

    /**
     * 某日访问 Key 的 SCAN 匹配模式。
     *
     * @param day 日期 {@code yyyyMMdd}
     * @return 模式，如 {@code omni:ipwl:20260722:*}
     */
    public static String ipWhitelistVisitDayPattern(String day) {
        return IP_WHITELIST_VISIT_PREFIX + day + ":*";
    }

    /**
     * 在线会话 Key。
     *
     * @param jti JWT ID
     * @return Redis Key
     */
    public static String onlineSession(String jti) {
        return ONLINE_SESSION_PREFIX + jti;
    }

    /**
     * 用户在线 jti 集合 Key。
     *
     * @param userId 用户主键
     * @return Redis Key
     */
    public static String onlineUser(Long userId) {
        return ONLINE_USER_PREFIX + userId;
    }

    /**
     * 会话黑名单 Key。
     *
     * @param jti JWT ID
     * @return Redis Key
     */
    public static String onlineBlacklist(String jti) {
        return ONLINE_BLACKLIST_PREFIX + jti;
    }

    /**
     * 登录 nonce Key。
     *
     * @param nonce 一次性随机串
     * @return Redis Key
     */
    public static String loginNonce(String nonce) {
        return LOGIN_NONCE_PREFIX + nonce;
    }

    /**
     * 登录 IP 限流 Key。
     *
     * @param ip 客户端 IP
     * @return Redis Key
     */
    public static String loginIpRate(String ip) {
        return LOGIN_IP_RATE_PREFIX + ip;
    }

    /**
     * 登录验证码 Key。
     *
     * @param captchaId 验证码 ID
     * @return Redis Key
     */
    public static String loginCaptcha(String captchaId) {
        return LOGIN_CAPTCHA_PREFIX + captchaId;
    }

    /**
     * 登录失败计数 Key（按用户名）。
     *
     * @param username 登录用户名
     * @return Redis Key
     */
    public static String loginFailUser(String username) {
        return LOGIN_FAIL_USER_PREFIX + username;
    }

    /**
     * Demo 商品 SKU 锁 Key。
     *
     * @param sku 商品 SKU
     * @return Redis Key
     */
    public static String lockProductSku(String sku) {
        return LOCK_PRODUCT_SKU_PREFIX + sku;
    }

    /**
     * 开放 API QPS 限流业务 Key（不含 rl: 前缀）。
     *
     * @param clientId 客户端主键
     * @return 业务 Key
     */
    public static String openApiQps(Long clientId) {
        return OPEN_API_QPS_PREFIX + clientId;
    }

    /**
     * 开放 API 日调用计数业务 Key（不含 rl: 前缀）。
     *
     * @param clientId 客户端主键
     * @param day      日期 {@code yyyyMMdd}
     * @return 业务 Key
     */
    public static String openApiDay(Long clientId, String day) {
        return OPEN_API_DAY_PREFIX + clientId + ":" + day;
    }

    /**
     * 埋点幂等 Key。
     *
     * @param envId   环境 ID
     * @param eventId 客户端事件 ID
     * @return Redis Key
     */
    public static String analyticsDedup(Long envId, String eventId) {
        return ANALYTICS_DEDUP_PREFIX + envId + ":" + eventId;
    }

    /**
     * 当日事件 PV Key。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param day       {@code yyyyMMdd}
     * @return Redis Key
     */
    public static String analyticsPv(Long envId, String eventName, String day) {
        return ANALYTICS_PV_PREFIX + envId + ":" + eventName + ":" + day;
    }

    /**
     * 当日事件 UV HLL Key。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param day       {@code yyyyMMdd}
     * @return Redis Key
     */
    public static String analyticsUv(Long envId, String eventName, String day) {
        return ANALYTICS_UV_PREFIX + envId + ":" + eventName + ":" + day;
    }

    /**
     * 小时预聚合 PV Hash Key。
     *
     * @param envId 环境 ID
     * @param hour  {@code yyyyMMddHH}
     * @return Redis Key
     */
    public static String analyticsRollupHour(Long envId, String hour) {
        return ANALYTICS_ROLLUP_HOUR_PREFIX + envId + ":" + hour;
    }

    /**
     * 小时预聚合 UV HLL Key。
     *
     * @param envId     环境 ID
     * @param hour      {@code yyyyMMddHH}
     * @param eventName 事件名
     * @param dimKey    维度键
     * @param dimValue  维度值
     * @return Redis Key
     */
    public static String analyticsRollupHourHll(Long envId, String hour, String eventName, String dimKey, String dimValue) {
        return ANALYTICS_ROLLUP_HOUR_HLL_PREFIX + envId + ":" + hour + ":" + eventName + ":" + dimKey + ":" + dimValue;
    }

    /**
     * 脏小时桶成员：{@code envId:yyyyMMddHH}。
     *
     * @param envId 环境 ID
     * @param hour  {@code yyyyMMddHH}
     * @return 集合成员
     */
    public static String analyticsRollupDirtyMember(Long envId, String hour) {
        return envId + ":" + hour;
    }
}
