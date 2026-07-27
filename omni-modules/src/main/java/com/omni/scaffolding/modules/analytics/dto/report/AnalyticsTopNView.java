package com.omni.scaffolding.modules.analytics.dto.report;

import lombok.Data;

/**
 * 维度 TopN 行。
 */
@Data
public class AnalyticsTopNView {

    /**
     * 维度键。
     */
    private String dimKey;

    /**
     * 维度值。
     */
    private String dimValue;

    /**
     * 页面浏览量。
     */
    private Long pv;

    /**
     * 近似独立访客数。
     */
    private Long uvApprox;
}
