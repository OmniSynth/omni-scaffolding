package com.omni.scaffolding.modules.tool.gen.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 代码生成：整表配置（预览 / 下载请求体）。
 */
@Data
public class GenTableConfig {

    /**
     * 表名。
     */
    @NotBlank
    private String tableName;

    /**
     * 表注释。
     */
    private String tableComment;

    /**
     * 模板类型：{@code crud}（默认）/ {@code tree} / {@code master}。
     */
    private String tplType = "crud";

    /**
     * 树模板：父级 Java 字段名，如 parentId。
     */
    private String treeParentField;

    /**
     * 树模板：节点显示名 Java 字段，如 name。
     */
    private String treeLabelField;

    /**
     * 主子表：子表名。
     */
    private String subTableName;

    /**
     * 主子表：子业务名。
     */
    private String subBusinessName;

    /**
     * 主子表：子实体类名。
     */
    private String subClassName;

    /**
     * 主子表：子功能名。
     */
    private String subFunctionName;

    /**
     * 主子表：子表外键 Java 字段（指向主表主键），如 orderId。
     */
    private String subFkField;

    /**
     * 主子表：子表外键列名。
     */
    private String subFkColumn;

    /**
     * 主子表：子表列配置。
     */
    @Valid
    private List<GenColumnConfig> subColumns = new ArrayList<>();

    /**
     * 模块名，如 system / ops。
     */
    @NotBlank
    private String moduleName;

    /**
     * 业务名（URL/文件名），如 order。
     */
    @NotBlank
    private String businessName;

    /**
     * REST 资源段（API 路径最后一段），默认 {@code businessName + "s"}，如 orders。
     */
    private String apiResource;

    /**
     * 实体类名，如 BizOrder。
     */
    @NotBlank
    private String className;

    /**
     * 功能名 / 菜单名，如 订单。
     */
    @NotBlank
    private String functionName;

    /**
     * Java 包路径，如 com.omni.scaffolding.modules.system。
     */
    @NotBlank
    private String packageName;

    /**
     * 权限前缀，如 system:order。
     */
    @NotBlank
    private String permissionPrefix;

    /**
     * 作者（注释用）。
     */
    private String author = "omni";

    /**
     * 菜单父级 ID。
     */
    @NotNull
    private Long menuParentId = 1L;

    /**
     * 菜单起始 ID（连续占用 6 个：菜单 + query/add/edit/remove/export）。
     */
    @NotNull
    private Long menuIdStart = 5000L;

    /**
     * 菜单排序。
     */
    private Integer menuSort = 99;

    /**
     * 是否包含逻辑删除。
     */
    private boolean hasDeleted;

    /**
     * 是否继承审计基类（存在 created_at/updated_at/version）。
     */
    private boolean extendsAudit;

    /**
     * 主键 Java 字段名。
     */
    private String pkField = "id";

    /**
     * 主键 Java 类型。
     */
    private String pkJavaType = "Long";

    /**
     * 主键列名。
     */
    private String pkColumn = "id";

    /**
     * 列配置。
     */
    @NotEmpty
    @Valid
    private List<GenColumnConfig> columns = new ArrayList<>();
}
