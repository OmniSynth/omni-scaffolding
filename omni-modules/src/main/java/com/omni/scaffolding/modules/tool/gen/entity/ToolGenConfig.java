package com.omni.scaffolding.modules.tool.gen.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * 代码生成配置持久化（整表 GenTableConfig JSON）。
 */
@Getter
@Setter
@Entity
@Table(name = "tool_gen_config")
public class ToolGenConfig extends BaseAuditableEntity {

    /**
     * 主键。
     */
    @Id
    private Long id;

    /**
     * 表名（唯一）。
     */
    @Column(name = "table_name", nullable = false, unique = true, length = 128)
    private String tableName;

    /**
     * 功能名（冗余，便于列表展示）。
     */
    @Column(name = "function_name", length = 128)
    private String functionName;

    /**
     * 模板类型：crud / tree / master。
     */
    @Column(name = "tpl_type", nullable = false, length = 32)
    private String tplType = "crud";

    /**
     * 完整 GenTableConfig JSON。
     */
    @Lob
    @Column(name = "config_json", nullable = false, columnDefinition = "LONGTEXT")
    private String configJson;

    /**
     * 逻辑删除：0 正常 / 1 删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;
}
