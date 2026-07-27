package com.omni.scaffolding.modules.analytics.dto.track;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 埋点受理结果。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsTrackAcceptedView {

    /**
     * 环境 ID。
     */
    private Long envId;

    /**
     * 应用 ID。
     */
    private Long appId;

    /**
     * 成功受理条数。
     */
    private int accepted;

    /**
     * 跳过条数（重复或校验失败）。
     */
    private int skipped;
}
