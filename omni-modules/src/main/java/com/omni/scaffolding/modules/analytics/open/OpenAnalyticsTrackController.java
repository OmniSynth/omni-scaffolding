package com.omni.scaffolding.modules.analytics.open;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsTrackAcceptedView;
import com.omni.scaffolding.modules.analytics.dto.track.AnalyticsTrackRequest;
import com.omni.scaffolding.modules.analytics.service.AnalyticsIngestService;
import com.omni.scaffolding.security.open.OpenApiClientPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * 开放埋点上报接口（X-Api-Key 鉴权，不走 JWT）。
 *
 * <p>需在开放接口目录绑定 {@code POST /api/open/analytics/track}，
 * 并将客户端绑定到埋点环境。受理后异步入 Kafka，HTTP 202 表示已接收而非已落库。
 */
@RestController
@RequestMapping("/api/open/analytics")
@RequiredArgsConstructor
public class OpenAnalyticsTrackController {

    private final AnalyticsIngestService ingestService;

    /**
     * 批量受理埋点事件。
     *
     * <p>按 {@code eventId} 在 Redis 去重（48h）；重复事件计入 skipped。
     * 要求 Kafka 与 Elasticsearch 均已开启。
     *
     * @param request 批量上报请求
     * @return 受理摘要（环境、accepted、skipped）
     */
    @PostMapping("/track")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ApiResponse<AnalyticsTrackAcceptedView> track(@Valid @RequestBody AnalyticsTrackRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof OpenApiClientPrincipal client)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "开放 API 未认证");
        }
        return ApiResponse.ok(ingestService.track(client.getClientId(), request));
    }
}
