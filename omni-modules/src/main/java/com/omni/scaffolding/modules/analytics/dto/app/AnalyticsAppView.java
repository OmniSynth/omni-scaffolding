package com.omni.scaffolding.modules.analytics.dto.app;

import lombok.Data;

/**
 * 埋点应用读模型。
 */
@Data
public class AnalyticsAppView {

    /**
     * 应用 ID。
     */
    private Long id;

    /**
     * 应用编码。
     */
    private String code;

    /**
     * 应用名称。
     */
    private String name;

    /**
     * 备注。
     */
    private String remark;

    /**
     * 是否启用。
     */
    private Boolean status;

    /**
     * 下属环境数量。
     */
    private Integer envCount;
}
