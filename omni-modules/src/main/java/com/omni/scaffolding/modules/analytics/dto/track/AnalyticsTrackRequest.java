package com.omni.scaffolding.modules.analytics.dto.track;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * 埋点批量上报请求（单次最多 100 条）。
 */
@Data
public class AnalyticsTrackRequest {

    /**
     * 事件列表。
     */
    @NotEmpty(message = "events 不能为空")
    @Size(max = 100, message = "单次最多 100 条事件")
    @Valid
    private List<AnalyticsTrackEventRequest> events;
}
