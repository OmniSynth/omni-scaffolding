package com.omni.scaffolding.modules.analytics.dto.env;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 埋点环境保存请求。
 */
@Data
public class AnalyticsEnvSaveRequest {

    /**
     * 环境编码，同一应用内唯一。
     */
    @NotBlank(message = "环境编码不能为空")
    @Size(max = 32)
    private String envCode;

    /**
     * 环境名称。
     */
    @NotBlank(message = "环境名称不能为空")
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
