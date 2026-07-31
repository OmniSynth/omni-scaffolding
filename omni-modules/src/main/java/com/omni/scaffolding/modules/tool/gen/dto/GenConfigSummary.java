package com.omni.scaffolding.modules.tool.gen.dto;

import lombok.Data;

import java.time.Instant;

/**
 * 已保存代码生成配置摘要。
 */
@Data
public class GenConfigSummary {

    private Long id;
    private String tableName;
    private String functionName;
    private String tplType;
    private Instant updatedAt;
}
