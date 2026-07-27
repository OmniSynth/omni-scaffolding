package com.omni.scaffolding.modules.analytics.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsOverviewView;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTopNView;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTrendPointView;
import com.omni.scaffolding.modules.analytics.service.AnalyticsReportService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * 埋点报表接口。
 *
 * <p>权限码：{@code analytics:report:query}。
 * 数据来源于 MySQL 预聚合表与当日 Redis 热指标；跨日 UV 为近似值。
 */
@RestController
@RequestMapping("/api/analytics/reports")
@RequiredArgsConstructor
public class AnalyticsReportController {

    private final AnalyticsReportService reportService;

    /**
     * 概览 PV / UV（近似）。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）；缺省为今天
     * @return 概览指标
     */
    @GetMapping("/overview")
    @PreAuthorize("hasAuthority('analytics:report:query')")
    @RateLimiter(name = "api")
    public ApiResponse<AnalyticsOverviewView> overview(@RequestParam Long envId,
                                                       @RequestParam String eventName,
                                                       @RequestParam(required = false)
                                                       @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                       @RequestParam(required = false)
                                                       @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ApiResponse.ok(reportService.overview(envId, eventName, from, to));
    }

    /**
     * 趋势序列（按日或按小时）。
     *
     * @param envId       环境主键
     * @param eventName   事件名
     * @param from        可选，开始日期（含）
     * @param to          可选，结束日期（含）
     * @param granularity 粒度：{@code day}（默认）或 {@code hour}（最多 7 天）
     * @return 趋势点列表
     */
    @GetMapping("/trend")
    @PreAuthorize("hasAuthority('analytics:report:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<AnalyticsTrendPointView>> trend(@RequestParam Long envId,
                                                            @RequestParam String eventName,
                                                            @RequestParam(required = false)
                                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                            @RequestParam(required = false)
                                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
                                                            @RequestParam(required = false, defaultValue = "day")
                                                            String granularity) {
        return ApiResponse.ok(reportService.trend(envId, eventName, from, to, granularity));
    }

    /**
     * 维度 TopN 排行。
     *
     * @param envId     环境主键
     * @param eventName 事件名
     * @param dimKey    维度键（如 channel、os）
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）
     * @param limit     可选，返回条数（默认 10，最大 100）
     * @return TopN 列表
     */
    @GetMapping("/topn")
    @PreAuthorize("hasAuthority('analytics:report:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<AnalyticsTopNView>> topN(@RequestParam Long envId,
                                                     @RequestParam String eventName,
                                                     @RequestParam String dimKey,
                                                     @RequestParam(required = false)
                                                     @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                     @RequestParam(required = false)
                                                     @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
                                                     @RequestParam(required = false) Integer limit) {
        return ApiResponse.ok(reportService.topN(envId, eventName, dimKey, from, to, limit));
    }
}
