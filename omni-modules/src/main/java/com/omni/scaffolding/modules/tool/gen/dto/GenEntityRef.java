package com.omni.scaffolding.modules.tool.gen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 可反向生成的 JPA Entity 引用。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenEntityRef {

    /**
     * 全限定类名。
     */
    private String className;

    /**
     * 简单类名。
     */
    private String simpleName;

    /**
     * 表名。
     */
    private String tableName;

    /**
     * 所属模块包段，如 system。
     */
    private String moduleName;
}
