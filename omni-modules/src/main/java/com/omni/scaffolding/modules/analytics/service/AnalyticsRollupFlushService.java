package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.cache.RedisKeys;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.infra.redis.RedisService;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsRollupQueryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Set;

/**
 * Redis 小时预聚合刷盘服务。
 *
 * <p>将 {@link AnalyticsMetricsService} 写入的脏桶刷入 MySQL 小时表与日表；
 * 定时任务默认每分钟执行一次。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnalyticsRollupFlushService {

    private static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");
    private static final DateTimeFormatter HOUR_FMT = DateTimeFormatter.ofPattern("yyyyMMddHH");

    private final RedisService redisService;
    private final AnalyticsRollupQueryMapper rollupQueryMapper;

    /**
     * 扫描脏桶集合并逐条刷入 MySQL。
     */
    @Scheduled(fixedDelayString = "${omni.analytics.rollup-flush-ms:60000}")
    public void flushDirtyBuckets() {
        Set<String> dirty = redisService.sMembers(RedisKeys.ANALYTICS_ROLLUP_DIRTY);
        if (dirty == null || dirty.isEmpty()) {
            return;
        }
        int flushed = 0;
        for (String member : dirty) {
            try {
                if (flushMember(member)) {
                    redisService.sRemove(RedisKeys.ANALYTICS_ROLLUP_DIRTY, member);
                    flushed++;
                }
            } catch (Exception ex) {
                log.warn("Flush rollup failed member={}, err={}", member, ex.getMessage());
            }
        }
        if (flushed > 0) {
            log.info("Analytics rollup flushed buckets={}", flushed);
        }
    }

    /**
     * 刷单个脏桶成员（格式 {@code envId:yyyyMMddHH}）。
     *
     * @param member 脏桶成员标识
     * @return 是否可从脏桶集合移除
     */
    private boolean flushMember(String member) {
        String[] parts = member.split(":", 2);
        if (parts.length != 2) {
            return true;
        }
        Long envId = Long.parseLong(parts[0]);
        String hour = parts[1];
        String hashKey = RedisKeys.analyticsRollupHour(envId, hour);
        Map<Object, Object> fields = redisService.hGetAll(hashKey);
        if (fields == null || fields.isEmpty()) {
            return true;
        }
        LocalDateTime hourLdt = LocalDateTime.parse(hour, HOUR_FMT);
        Instant bucketHour = hourLdt.atZone(ZONE).toInstant();
        LocalDate bucketDay = hourLdt.toLocalDate();

        for (Map.Entry<Object, Object> entry : fields.entrySet()) {
            String field = String.valueOf(entry.getKey());
            String[] segs = field.split("\\|", 3);
            if (segs.length != 3) {
                continue;
            }
            String eventName = segs[0];
            String dimKey = segs[1];
            String dimValue = segs[2];
            long pv = parseLong(entry.getValue());
            long uv = redisService.pfCount(
                    RedisKeys.analyticsRollupHourHll(envId, hour, eventName, dimKey, dimValue));
            rollupQueryMapper.upsertHourly(IdGenerator.nextId(), envId, eventName, bucketHour,
                    dimKey, dimValue, pv, uv);
            if (RedisKeys.ANALYTICS_DIM_TOTAL.equals(dimKey)) {
                // 全量日指标直接取当日 Redis PV / HLL，覆盖写入安全（同日重复 flush 幂等）
                String day = hour.substring(0, 8);
                long dayPv = parseLong(redisService.get(RedisKeys.analyticsPv(envId, eventName, day)));
                long dayUv = redisService.pfCount(RedisKeys.analyticsUv(envId, eventName, day));
                rollupQueryMapper.upsertDaily(IdGenerator.nextId(), envId, eventName, bucketDay,
                        dimKey, dimValue, dayPv, dayUv);
            } else {
                // 维度日表仅作参考快照；TopN 报表按小时表汇总
                rollupQueryMapper.upsertDaily(IdGenerator.nextId(), envId, eventName, bucketDay,
                        dimKey, dimValue, pv, uv);
            }
        }
        // 当前小时保留 Redis 供实时查询；仅清理已过去超过 2 小时的桶
        LocalDateTime nowHour = LocalDateTime.now(ZONE).withMinute(0).withSecond(0).withNano(0);
        if (hourLdt.isBefore(nowHour.minusHours(2))) {
            redisService.delete(hashKey);
            for (Object fieldObj : fields.keySet()) {
                String field = String.valueOf(fieldObj);
                String[] segs = field.split("\\|", 3);
                if (segs.length == 3) {
                    redisService.delete(RedisKeys.analyticsRollupHourHll(envId, hour, segs[0], segs[1], segs[2]));
                }
            }
        }
        return true;
    }

    /**
     * 安全解析 Redis 计数值。
     *
     * @param value Redis 返回值
     * @return 长整型计数，解析失败返回 0
     */
    private static long parseLong(Object value) {
        if (value == null) {
            return 0L;
        }
        String text = String.valueOf(value);
        if (!StringUtils.hasText(text)) {
            return 0L;
        }
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException ex) {
            return 0L;
        }
    }
}
