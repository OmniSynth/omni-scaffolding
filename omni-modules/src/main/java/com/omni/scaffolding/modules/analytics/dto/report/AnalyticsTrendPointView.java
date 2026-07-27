package com.omni.scaffolding.modules.analytics.dto.report;

import lombok.Data;

/**
 * 趋势点（按日或按小时）。
 */
@Data
public class AnalyticsTrendPointView {

    /**
     * 桶标签，如 {@code 2026-07-26} 或 {@code 2026-07-26 10:00}。
     */
    private String bucket;

    /**
     * 页面浏览量。
     */
    private Long pv;

    /**
     * 近似独立访客数。
     */
    private Long uvApprox;
}
