package com.omni.scaffolding.modules.tool.gen.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

/**
 * 代码生成配置持久化（整表 GenTableConfig JSON）。
 */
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

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 表名（唯一）。
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * 功能名（冗余，便于列表展示）。
     */
    public String getFunctionName() {
        return this.functionName;
    }

    /**
     * 模板类型：crud / tree / master。
     */
    public String getTplType() {
        return this.tplType;
    }

    /**
     * 完整 GenTableConfig JSON。
     */
    public String getConfigJson() {
        return this.configJson;
    }

    /**
     * 逻辑删除：0 正常 / 1 删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 表名（唯一）。
     */
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }

    /**
     * 功能名（冗余，便于列表展示）。
     */
    public void setFunctionName(final String functionName) {
        this.functionName = functionName;
    }

    /**
     * 模板类型：crud / tree / master。
     */
    public void setTplType(final String tplType) {
        this.tplType = tplType;
    }

    /**
     * 完整 GenTableConfig JSON。
     */
    public void setConfigJson(final String configJson) {
        this.configJson = configJson;
    }

    /**
     * 逻辑删除：0 正常 / 1 删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
