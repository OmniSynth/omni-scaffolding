package com.omni.scaffolding.modules.analytics.dto.env;

import lombok.Data;

/**
 * 环境绑定开放客户端读模型。
 */
@Data
public class AnalyticsAppKeyView {

    /**
     * 绑定 ID。
     */
    private Long id;

    /**
     * 环境 ID。
     */
    private Long envId;

    /**
     * 开放 API 客户端 ID。
     */
    private Long openClientId;

    /**
     * 开放客户端名称。
     */
    private String openClientName;

    /**
     * 客户端 AccessKey（可展示）。
     */
    private String accessKey;

    /**
     * 备注。
     */
    private String remark;

    /**
     * 是否启用。
     */
    private Boolean status;
}
