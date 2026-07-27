package com.omni.scaffolding.modules.analytics.dto.app;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 埋点应用保存请求。
 */
@Data
public class AnalyticsAppSaveRequest {

    /**
     * 应用编码，全局唯一。
     */
    @NotBlank(message = "应用编码不能为空")
    @Size(max = 64)
    private String code;

    /**
     * 应用名称。
     */
    @NotBlank(message = "应用名称不能为空")
    @Size(max = 128)
    private String name;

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
