package com.omni.scaffolding.modules.analytics.dto.event;

import lombok.Data;

/**
 * 事件字典读模型。
 */
@Data
public class AnalyticsEventDefView {

    /**
     * 事件定义 ID。
     */
    private Long id;

    /**
     * 所属环境 ID。
     */
    private Long envId;

    /**
     * 事件名（上报字段）。
     */
    private String eventName;

    /**
     * 显示名称。
     */
    private String displayName;

    /**
     * 备注。
     */
    private String remark;

    /**
     * 是否启用。
     */
    private Boolean status;
}
