package com.omni.scaffolding.modules.analytics.dto.env;

import lombok.Data;

import java.util.List;

/**
 * 埋点环境读模型。
 */
@Data
public class AnalyticsEnvView {

    /**
     * 环境 ID。
     */
    private Long id;

    /**
     * 所属应用 ID。
     */
    private Long appId;

    /**
     * 环境编码。
     */
    private String envCode;

    /**
     * 环境名称。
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
     * 绑定的开放客户端列表（详情接口填充）。
     */
    private List<AnalyticsAppKeyView> keys;
}
