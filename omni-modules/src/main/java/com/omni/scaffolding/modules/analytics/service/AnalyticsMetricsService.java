package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.cache.RedisKeys;
import com.omni.scaffolding.infra.redis.RedisService;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsNormalizedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 消费侧热指标服务。
 *
 * <p>维护当日 PV/UV（Redis）与小时预聚合缓冲；脏桶由 {@link AnalyticsRollupFlushService} 刷入 MySQL。
 * 时区固定为 Asia/Shanghai。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsMetricsService {

    private static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");
    private static final DateTimeFormatter DAY_FMT = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final DateTimeFormatter HOUR_FMT = DateTimeFormatter.ofPattern("yyyyMMddHH");
    private static final Duration HOT_TTL = Duration.ofDays(3);
    private static final String FIELD_SEP = "|";

    private final RedisService redisService;
    private final AnalyticsDimDefService dimDefService;

    /**
     * 事件消费时更新 Redis 计数与小时预聚合缓冲。
     *
     * @param event 归一化事件
     */
    public void record(AnalyticsNormalizedEvent event) {
        String day = DAY_FMT.format(event.getEventTime().atZone(ZONE));
        String hour = HOUR_FMT.format(event.getEventTime().atZone(ZONE));
        String userKey = StringUtils.hasText(event.getUserId()) ? event.getUserId() : event.getAnonymousId();

        String pvKey = RedisKeys.analyticsPv(event.getEnvId(), event.getEventName(), day);
        redisService.incrementAndExpireOnCreate(pvKey, HOT_TTL);
        String uvKey = RedisKeys.analyticsUv(event.getEnvId(), event.getEventName(), day);
        redisService.pfAdd(uvKey, userKey);
        redisService.expire(uvKey, HOT_TTL);

        Map<String, String> dims = extractDims(event);
        bumpRollup(event.getEnvId(), hour, event.getEventName(), RedisKeys.ANALYTICS_DIM_TOTAL, "-", userKey);
        for (Map.Entry<String, String> entry : dims.entrySet()) {
            bumpRollup(event.getEnvId(), hour, event.getEventName(), entry.getKey(), entry.getValue(), userKey);
        }
        redisService.sAdd(RedisKeys.ANALYTICS_ROLLUP_DIRTY, RedisKeys.analyticsRollupDirtyMember(event.getEnvId(), hour));
    }

    /**
     * 读取当日 PV（Redis 热指标）。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @return 当日 PV
     */
    public long todayPv(Long envId, String eventName) {
        String day = DAY_FMT.format(java.time.LocalDate.now(ZONE));
        String value = redisService.get(RedisKeys.analyticsPv(envId, eventName, day));
        if (!StringUtils.hasText(value)) {
            return 0L;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException ex) {
            return 0L;
        }
    }

    /**
     * 读取当日 UV 近似值（HyperLogLog）。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @return 当日 UV 近似值
     */
    public long todayUv(Long envId, String eventName) {
        String day = DAY_FMT.format(java.time.LocalDate.now(ZONE));
        return redisService.pfCount(RedisKeys.analyticsUv(envId, eventName, day));
    }

    /**
     * 递增小时预聚合 Hash 与 HLL。
     *
     * @param envId    环境主键
     * @param hour     小时桶（yyyyMMddHH）
     * @param eventName 事件名
     * @param dimKey   维度键
     * @param dimValue 维度值
     * @param userKey  用户标识（userId 或 anonymousId）
     */
    private void bumpRollup(Long envId, String hour, String eventName, String dimKey, String dimValue, String userKey) {
        String hashKey = RedisKeys.analyticsRollupHour(envId, hour);
        String field = eventName + FIELD_SEP + dimKey + FIELD_SEP + dimValue;
        long count = redisService.hIncrBy(hashKey, field, 1L);
        if (count == 1L) {
            redisService.expire(hashKey, HOT_TTL);
        }
        String hllKey = RedisKeys.analyticsRollupHourHll(envId, hour, eventName, dimKey, dimValue);
        redisService.pfAdd(hllKey, userKey);
        redisService.expire(hllKey, HOT_TTL);
    }

    /**
     * 从事件中提取已启用维度的键值（超长截断至 256 字符）。
     *
     * @param event 归一化事件
     * @return 维度键值映射
     */
    private Map<String, String> extractDims(AnalyticsNormalizedEvent event) {
        List<String> enabled = dimDefService.listEnabledKeys(event.getEnvId());
        Map<String, String> source = new LinkedHashMap<>();
        source.put("channel", event.getChannel());
        source.put("os", event.getOs());
        source.put("platform", event.getPlatform());
        source.put("appVersion", event.getAppVersion());
        Map<String, String> result = new LinkedHashMap<>();
        for (String dimKey : enabled) {
            String value = source.get(dimKey);
            if (StringUtils.hasText(value)) {
                result.put(dimKey, truncate(value, 256));
            }
        }
        return result;
    }

    /**
     * 截断字符串至指定最大长度。
     *
     * @param value 原始值
     * @param max   最大长度
     * @return 截断后的值
     */
    private static String truncate(String value, int max) {
        return value.length() <= max ? value : value.substring(0, max);
    }
}

