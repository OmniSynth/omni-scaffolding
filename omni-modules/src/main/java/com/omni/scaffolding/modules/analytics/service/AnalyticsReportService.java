package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsOverviewView;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTopNView;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTrendPointView;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsAppQueryMapper;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsRollupQueryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * 埋点报表查询服务。
 *
 * <p>数据来源于 MySQL 预聚合表与当日 Redis 热指标；跨日 UV 为 HLL 近似值且可能偏高。
 * 查询范围默认最近 7 天，最多 90 天；时区固定为 Asia/Shanghai。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsReportService {

    private static final ZoneId ZONE = ZoneId.of("Asia/Shanghai");
    private static final int MAX_RANGE_DAYS = 90;

    private final AnalyticsAppQueryMapper appQueryMapper;
    private final AnalyticsRollupQueryMapper rollupQueryMapper;
    private final AnalyticsMetricsService metricsService;

    /**
     * 概览 PV / UV（近似）；仅查当天时直接读 Redis。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）
     * @return 概览指标
     */
    @Transactional(readOnly = true)
    public AnalyticsOverviewView overview(Long envId, String eventName, LocalDate from, LocalDate to) {
        ensureEnv(envId);
        String event = requireEvent(eventName);
        LocalDate[] range = normalizeDayRange(from, to);
        AnalyticsOverviewView view = new AnalyticsOverviewView();
        view.setEnvId(envId);
        view.setEventName(event);
        LocalDate today = LocalDate.now(ZONE);
        if (range[0].equals(today) && range[1].equals(today)) {
            view.setPv(metricsService.todayPv(envId, event));
            view.setUvApprox(metricsService.todayUv(envId, event));
            return view;
        }
        Long pv = rollupQueryMapper.sumDailyPv(envId, event, range[0], range[1]);
        Long uv = rollupQueryMapper.sumDailyUv(envId, event, range[0], range[1]);
        if (range[1].equals(today)) {
            pv = (pv == null ? 0L : pv) + metricsService.todayPv(envId, event);
            // 跨日 UV 不可直接相加 HLL；标注为近似且可能偏高
            uv = (uv == null ? 0L : uv) + metricsService.todayUv(envId, event);
        }
        view.setPv(pv == null ? 0L : pv);
        view.setUvApprox(uv == null ? 0L : uv);
        return view;
    }

    /**
     * 趋势序列；{@code hour} 粒度最多 7 天。
     *
     * @param envId       环境主键
     * @param eventName   事件名
     * @param from        可选，开始日期（含）
     * @param to          可选，结束日期（含）
     * @param granularity 粒度：{@code day} 或 {@code hour}
     * @return 趋势点列表
     */
    @Transactional(readOnly = true)
    public List<AnalyticsTrendPointView> trend(Long envId, String eventName, LocalDate from, LocalDate to,
                                               String granularity) {
        ensureEnv(envId);
        String event = requireEvent(eventName);
        LocalDate[] range = normalizeDayRange(from, to);
        if ("hour".equalsIgnoreCase(granularity)) {
            if (ChronoUnit.DAYS.between(range[0], range[1]) > 7) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "小时趋势最多查询 7 天");
            }
            Instant fromHour = range[0].atStartOfDay(ZONE).toInstant();
            Instant toHour = range[1].plusDays(1).atStartOfDay(ZONE).toInstant().minusSeconds(1);
            return rollupQueryMapper.listHourlyTrend(envId, event, fromHour, toHour);
        }
        return rollupQueryMapper.listDailyTrend(envId, event, range[0], range[1]);
    }

    /**
     * 维度 TopN 排行（按小时表汇总）。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @param dimKey    维度键
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）
     * @param limit     可选，返回条数（默认 10，最大 100）
     * @return TopN 列表
     */
    @Transactional(readOnly = true)
    public List<AnalyticsTopNView> topN(Long envId, String eventName, String dimKey,
                                        LocalDate from, LocalDate to, Integer limit) {
        ensureEnv(envId);
        String event = requireEvent(eventName);
        if (!StringUtils.hasText(dimKey)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "dimKey 不能为空");
        }
        LocalDate[] range = normalizeDayRange(from, to);
        int top = limit == null || limit <= 0 ? 10 : Math.min(limit, 100);
        Instant fromHour = range[0].atStartOfDay(ZONE).toInstant();
        Instant toHour = range[1].plusDays(1).atStartOfDay(ZONE).toInstant();
        return rollupQueryMapper.listDailyTopN(envId, event, dimKey.trim(), fromHour, toHour, top);
    }

    /**
     * 校验环境存在；不存在则 404。
     *
     * @param envId 环境主键
     */
    private void ensureEnv(Long envId) {
        if (envId == null || appQueryMapper.findEnvById(envId) == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "环境不存在");
        }
    }

    /**
     * 校验事件名非空并 trim。
     *
     * @param eventName 事件名
     * @return 去空白后的事件名
     */
    private static String requireEvent(String eventName) {
        if (!StringUtils.hasText(eventName)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "eventName 不能为空");
        }
        return eventName.trim();
    }

    /**
     * 规范化日期范围：缺省最近 7 天，最多 {@value #MAX_RANGE_DAYS} 天。
     *
     * @param from 可选，开始日期
     * @param to   可选，结束日期
     * @return [start, end] 数组
     */
    private static LocalDate[] normalizeDayRange(LocalDate from, LocalDate to) {
        LocalDate end = to == null ? LocalDate.now(ZONE) : to;
        LocalDate start = from == null ? end.minusDays(6) : from;
        if (start.isAfter(end)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "开始日期不能晚于结束日期");
        }
        if (ChronoUnit.DAYS.between(start, end) > MAX_RANGE_DAYS) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "聚合查询最多 " + MAX_RANGE_DAYS + " 天");
        }
        return new LocalDate[]{start, end};
    }
}
