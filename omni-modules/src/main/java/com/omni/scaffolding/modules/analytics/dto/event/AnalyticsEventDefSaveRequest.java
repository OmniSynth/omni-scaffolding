package com.omni.scaffolding.modules.analytics.dto.event;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 事件字典保存请求。
 */
@Data
public class AnalyticsEventDefSaveRequest {

    /**
     * 事件名，环境内唯一。
     */
    @NotBlank(message = "事件名不能为空")
    @Size(max = 128)
    private String eventName;

    /**
     * 显示名称。
     */
    @NotBlank(message = "显示名不能为空")
    @Size(max = 128)
    private String displayName;

    /**
     * 备注。
     */
    @Size(max = 255)
    private String remark;

    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status;
}
