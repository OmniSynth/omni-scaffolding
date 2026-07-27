package com.omni.scaffolding.modules.analytics.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDetailView;
import com.omni.scaffolding.modules.analytics.service.AnalyticsEventQueryService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * 埋点事件明细查询接口。
 *
 * <p>权限码：{@code analytics:event:query}。
 * 依赖 Elasticsearch；未开启 {@code omni.elasticsearch.enabled} 时返回业务错误。
 */
@RestController
@RequestMapping("/api/analytics/events")
@RequiredArgsConstructor
public class AnalyticsEventController {

    private final ObjectProvider<AnalyticsEventQueryService> eventQueryService;

    /**
     * 分页检索事件明细（强制按环境隔离，最多 31 天）。
     *
     * @param envId     环境主键
     * @param userId    可选，用户 ID 精确匹配
     * @param eventName 可选，事件名精确匹配
     * @param from      可选，开始日期（含）
     * @param to        可选，结束日期（含）
     * @param page      页码
     * @param size      每页条数
     * @return 分页明细
     */
    @GetMapping
    @PreAuthorize("hasAuthority('analytics:event:query')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<AnalyticsEventDetailView>> list(
            @RequestParam Long envId,
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String eventName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) Long page,
            @RequestParam(required = false) Long size) {
        AnalyticsEventQueryService service = eventQueryService.getIfAvailable();
        if (service == null) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "明细查询需开启 omni.elasticsearch.enabled=true");
        }
        return ApiResponse.ok(service.search(envId, userId, eventName, from, to, page, size));
    }
}
