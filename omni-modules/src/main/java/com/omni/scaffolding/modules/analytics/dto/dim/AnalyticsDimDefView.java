package com.omni.scaffolding.modules.analytics.dto.dim;

import lombok.Data;

/**
 * 维度字典读模型。
 */
@Data
public class AnalyticsDimDefView {

    /**
     * 维度定义 ID。
     */
    private Long id;

    /**
     * 所属环境 ID。
     */
    private Long envId;

    /**
     * 维度键（对应 props 中的 key）。
     */
    private String dimKey;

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
