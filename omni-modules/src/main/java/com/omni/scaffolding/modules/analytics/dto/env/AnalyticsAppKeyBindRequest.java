package com.omni.scaffolding.modules.analytics.dto.env;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 绑定开放客户端请求。
 */
@Data
public class AnalyticsAppKeyBindRequest {

    /**
     * 待绑定的开放 API 客户端 ID。
     */
    @NotNull(message = "开放客户端不能为空")
    private Long openClientId;

    /**
     * 备注。
     */
    @Size(max = 255)
    private String remark;
}
