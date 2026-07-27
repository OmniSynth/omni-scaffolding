package com.omni.scaffolding.modules.analytics.dto.report;

import lombok.Data;

/**
 * 报表概览（PV / 近似 UV）。
 */
@Data
public class AnalyticsOverviewView {

    /**
     * 环境 ID。
     */
    private Long envId;

    /**
     * 事件名。
     */
    private String eventName;

    /**
     * 页面浏览量合计。
     */
    private Long pv;

    /**
     * 近似独立访客数（HyperLogLog）。
     */
    private Long uvApprox;

    /**
     * 是否为近似 UV（恒为 {@code true}，前端展示提示用）。
     */
    private boolean uvApproximate = true;
}
