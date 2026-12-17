package com.omni.scaffolding.modules.tool.gen.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * 代码生成：整表配置（预览 / 下载请求体）。
 */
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

    /** 无参构造，供反序列化使用。 */
    public GenTableConfig() {
    }

    /**
     * 表名。
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * 表注释。
     */
    public String getTableComment() {
        return this.tableComment;
    }

    /**
     * 模板类型：{@code crud}（默认）/ {@code tree} / {@code master}。
     */
    public String getTplType() {
        return this.tplType;
    }

    /**
     * 树模板：父级 Java 字段名，如 parentId。
     */
    public String getTreeParentField() {
        return this.treeParentField;
    }

    /**
     * 树模板：节点显示名 Java 字段，如 name。
     */
    public String getTreeLabelField() {
        return this.treeLabelField;
    }

    /**
     * 主子表：子表名。
     */
    public String getSubTableName() {
        return this.subTableName;
    }

    /**
     * 主子表：子业务名。
     */
    public String getSubBusinessName() {
        return this.subBusinessName;
    }

    /**
     * 主子表：子实体类名。
     */
    public String getSubClassName() {
        return this.subClassName;
    }

    /**
     * 主子表：子功能名。
     */
    public String getSubFunctionName() {
        return this.subFunctionName;
    }

    /**
     * 主子表：子表外键 Java 字段（指向主表主键），如 orderId。
     */
    public String getSubFkField() {
        return this.subFkField;
    }

    /**
     * 主子表：子表外键列名。
     */
    public String getSubFkColumn() {
        return this.subFkColumn;
    }

    /**
     * 主子表：子表列配置。
     */
    public List<GenColumnConfig> getSubColumns() {
        return this.subColumns;
    }

    /**
     * 模块名，如 system / ops。
     */
    public String getModuleName() {
        return this.moduleName;
    }

    /**
     * 业务名（URL/文件名），如 order。
     */
    public String getBusinessName() {
        return this.businessName;
    }

    /**
     * REST 资源段（API 路径最后一段），默认 {@code businessName + "s"}，如 orders。
     */
    public String getApiResource() {
        return this.apiResource;
    }

    /**
     * 实体类名，如 BizOrder。
     */
    public String getClassName() {
        return this.className;
    }

    /**
     * 功能名 / 菜单名，如 订单。
     */
    public String getFunctionName() {
        return this.functionName;
    }

    /**
     * Java 包路径，如 com.omni.scaffolding.modules.system。
     */
    public String getPackageName() {
        return this.packageName;
    }

    /**
     * 权限前缀，如 system:order。
     */
    public String getPermissionPrefix() {
        return this.permissionPrefix;
    }

    /**
     * 作者（注释用）。
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * 菜单父级 ID。
     */
    public Long getMenuParentId() {
        return this.menuParentId;
    }

    /**
     * 菜单起始 ID（连续占用 6 个：菜单 + query/add/edit/remove/export）。
     */
    public Long getMenuIdStart() {
        return this.menuIdStart;
    }

    /**
     * 菜单排序。
     */
    public Integer getMenuSort() {
        return this.menuSort;
    }

    /**
     * 是否包含逻辑删除。
     */
    public boolean isHasDeleted() {
        return this.hasDeleted;
    }

    /**
     * 是否继承审计基类（存在 created_at/updated_at/version）。
     */
    public boolean isExtendsAudit() {
        return this.extendsAudit;
    }

    /**
     * 主键 Java 字段名。
     */
    public String getPkField() {
        return this.pkField;
    }

    /**
     * 主键 Java 类型。
     */
    public String getPkJavaType() {
        return this.pkJavaType;
    }

    /**
     * 主键列名。
     */
    public String getPkColumn() {
        return this.pkColumn;
    }

    /**
     * 列配置。
     */
    public List<GenColumnConfig> getColumns() {
        return this.columns;
    }

    /**
     * 表名。
     */
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }

    /**
     * 表注释。
     */
    public void setTableComment(final String tableComment) {
        this.tableComment = tableComment;
    }

    /**
     * 模板类型：{@code crud}（默认）/ {@code tree} / {@code master}。
     */
    public void setTplType(final String tplType) {
        this.tplType = tplType;
    }

    /**
     * 树模板：父级 Java 字段名，如 parentId。
     */
    public void setTreeParentField(final String treeParentField) {
        this.treeParentField = treeParentField;
    }

    /**
     * 树模板：节点显示名 Java 字段，如 name。
     */
    public void setTreeLabelField(final String treeLabelField) {
        this.treeLabelField = treeLabelField;
    }

    /**
     * 主子表：子表名。
     */
    public void setSubTableName(final String subTableName) {
        this.subTableName = subTableName;
    }

    /**
     * 主子表：子业务名。
     */
    public void setSubBusinessName(final String subBusinessName) {
        this.subBusinessName = subBusinessName;
    }

    /**
     * 主子表：子实体类名。
     */
    public void setSubClassName(final String subClassName) {
        this.subClassName = subClassName;
    }

    /**
     * 主子表：子功能名。
     */
    public void setSubFunctionName(final String subFunctionName) {
        this.subFunctionName = subFunctionName;
    }

    /**
     * 主子表：子表外键 Java 字段（指向主表主键），如 orderId。
     */
    public void setSubFkField(final String subFkField) {
        this.subFkField = subFkField;
    }

    /**
     * 主子表：子表外键列名。
     */
    public void setSubFkColumn(final String subFkColumn) {
        this.subFkColumn = subFkColumn;
    }

    /**
     * 主子表：子表列配置。
     */
    public void setSubColumns(final List<GenColumnConfig> subColumns) {
        this.subColumns = subColumns;
    }

    /**
     * 模块名，如 system / ops。
     */
    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    /**
     * 业务名（URL/文件名），如 order。
     */
    public void setBusinessName(final String businessName) {
        this.businessName = businessName;
    }

    /**
     * REST 资源段（API 路径最后一段），默认 {@code businessName + "s"}，如 orders。
     */
    public void setApiResource(final String apiResource) {
        this.apiResource = apiResource;
    }

    /**
     * 实体类名，如 BizOrder。
     */
    public void setClassName(final String className) {
        this.className = className;
    }

    /**
     * 功能名 / 菜单名，如 订单。
     */
    public void setFunctionName(final String functionName) {
        this.functionName = functionName;
    }

    /**
     * Java 包路径，如 com.omni.scaffolding.modules.system。
     */
    public void setPackageName(final String packageName) {
        this.packageName = packageName;
    }

    /**
     * 权限前缀，如 system:order。
     */
    public void setPermissionPrefix(final String permissionPrefix) {
        this.permissionPrefix = permissionPrefix;
    }

    /**
     * 作者（注释用）。
     */
    public void setAuthor(final String author) {
        this.author = author;
    }

    /**
     * 菜单父级 ID。
     */
    public void setMenuParentId(final Long menuParentId) {
        this.menuParentId = menuParentId;
    }

    /**
     * 菜单起始 ID（连续占用 6 个：菜单 + query/add/edit/remove/export）。
     */
    public void setMenuIdStart(final Long menuIdStart) {
        this.menuIdStart = menuIdStart;
    }

    /**
     * 菜单排序。
     */
    public void setMenuSort(final Integer menuSort) {
        this.menuSort = menuSort;
    }

    /**
     * 是否包含逻辑删除。
     */
    public void setHasDeleted(final boolean hasDeleted) {
        this.hasDeleted = hasDeleted;
    }

    /**
     * 是否继承审计基类（存在 created_at/updated_at/version）。
     */
    public void setExtendsAudit(final boolean extendsAudit) {
        this.extendsAudit = extendsAudit;
    }

    /**
     * 主键 Java 字段名。
     */
    public void setPkField(final String pkField) {
        this.pkField = pkField;
    }

    /**
     * 主键 Java 类型。
     */
    public void setPkJavaType(final String pkJavaType) {
        this.pkJavaType = pkJavaType;
    }

    /**
     * 主键列名。
     */
    public void setPkColumn(final String pkColumn) {
        this.pkColumn = pkColumn;
    }

    /**
     * 列配置。
     */
    public void setColumns(final List<GenColumnConfig> columns) {
        this.columns = columns;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof GenTableConfig)) return false;
        final GenTableConfig other = (GenTableConfig) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isHasDeleted() != other.isHasDeleted()) return false;
        if (this.isExtendsAudit() != other.isExtendsAudit()) return false;
        final java.lang.Object this$menuParentId = this.getMenuParentId();
        final java.lang.Object other$menuParentId = other.getMenuParentId();
        if (this$menuParentId == null ? other$menuParentId != null : !this$menuParentId.equals(other$menuParentId)) return false;
        final java.lang.Object this$menuIdStart = this.getMenuIdStart();
        final java.lang.Object other$menuIdStart = other.getMenuIdStart();
        if (this$menuIdStart == null ? other$menuIdStart != null : !this$menuIdStart.equals(other$menuIdStart)) return false;
        final java.lang.Object this$menuSort = this.getMenuSort();
        final java.lang.Object other$menuSort = other.getMenuSort();
        if (this$menuSort == null ? other$menuSort != null : !this$menuSort.equals(other$menuSort)) return false;
        final java.lang.Object this$tableName = this.getTableName();
        final java.lang.Object other$tableName = other.getTableName();
        if (this$tableName == null ? other$tableName != null : !this$tableName.equals(other$tableName)) return false;
        final java.lang.Object this$tableComment = this.getTableComment();
        final java.lang.Object other$tableComment = other.getTableComment();
        if (this$tableComment == null ? other$tableComment != null : !this$tableComment.equals(other$tableComment)) return false;
        final java.lang.Object this$tplType = this.getTplType();
        final java.lang.Object other$tplType = other.getTplType();
        if (this$tplType == null ? other$tplType != null : !this$tplType.equals(other$tplType)) return false;
        final java.lang.Object this$treeParentField = this.getTreeParentField();
        final java.lang.Object other$treeParentField = other.getTreeParentField();
        if (this$treeParentField == null ? other$treeParentField != null : !this$treeParentField.equals(other$treeParentField)) return false;
        final java.lang.Object this$treeLabelField = this.getTreeLabelField();
        final java.lang.Object other$treeLabelField = other.getTreeLabelField();
        if (this$treeLabelField == null ? other$treeLabelField != null : !this$treeLabelField.equals(other$treeLabelField)) return false;
        final java.lang.Object this$subTableName = this.getSubTableName();
        final java.lang.Object other$subTableName = other.getSubTableName();
        if (this$subTableName == null ? other$subTableName != null : !this$subTableName.equals(other$subTableName)) return false;
        final java.lang.Object this$subBusinessName = this.getSubBusinessName();
        final java.lang.Object other$subBusinessName = other.getSubBusinessName();
        if (this$subBusinessName == null ? other$subBusinessName != null : !this$subBusinessName.equals(other$subBusinessName)) return false;
        final java.lang.Object this$subClassName = this.getSubClassName();
        final java.lang.Object other$subClassName = other.getSubClassName();
        if (this$subClassName == null ? other$subClassName != null : !this$subClassName.equals(other$subClassName)) return false;
        final java.lang.Object this$subFunctionName = this.getSubFunctionName();
        final java.lang.Object other$subFunctionName = other.getSubFunctionName();
        if (this$subFunctionName == null ? other$subFunctionName != null : !this$subFunctionName.equals(other$subFunctionName)) return false;
        final java.lang.Object this$subFkField = this.getSubFkField();
        final java.lang.Object other$subFkField = other.getSubFkField();
        if (this$subFkField == null ? other$subFkField != null : !this$subFkField.equals(other$subFkField)) return false;
        final java.lang.Object this$subFkColumn = this.getSubFkColumn();
        final java.lang.Object other$subFkColumn = other.getSubFkColumn();
        if (this$subFkColumn == null ? other$subFkColumn != null : !this$subFkColumn.equals(other$subFkColumn)) return false;
        final java.lang.Object this$subColumns = this.getSubColumns();
        final java.lang.Object other$subColumns = other.getSubColumns();
        if (this$subColumns == null ? other$subColumns != null : !this$subColumns.equals(other$subColumns)) return false;
        final java.lang.Object this$moduleName = this.getModuleName();
        final java.lang.Object other$moduleName = other.getModuleName();
        if (this$moduleName == null ? other$moduleName != null : !this$moduleName.equals(other$moduleName)) return false;
        final java.lang.Object this$businessName = this.getBusinessName();
        final java.lang.Object other$businessName = other.getBusinessName();
        if (this$businessName == null ? other$businessName != null : !this$businessName.equals(other$businessName)) return false;
        final java.lang.Object this$apiResource = this.getApiResource();
        final java.lang.Object other$apiResource = other.getApiResource();
        if (this$apiResource == null ? other$apiResource != null : !this$apiResource.equals(other$apiResource)) return false;
        final java.lang.Object this$className = this.getClassName();
        final java.lang.Object other$className = other.getClassName();
        if (this$className == null ? other$className != null : !this$className.equals(other$className)) return false;
        final java.lang.Object this$functionName = this.getFunctionName();
        final java.lang.Object other$functionName = other.getFunctionName();
        if (this$functionName == null ? other$functionName != null : !this$functionName.equals(other$functionName)) return false;
        final java.lang.Object this$packageName = this.getPackageName();
        final java.lang.Object other$packageName = other.getPackageName();
        if (this$packageName == null ? other$packageName != null : !this$packageName.equals(other$packageName)) return false;
        final java.lang.Object this$permissionPrefix = this.getPermissionPrefix();
        final java.lang.Object other$permissionPrefix = other.getPermissionPrefix();
        if (this$permissionPrefix == null ? other$permissionPrefix != null : !this$permissionPrefix.equals(other$permissionPrefix)) return false;
        final java.lang.Object this$author = this.getAuthor();
        final java.lang.Object other$author = other.getAuthor();
        if (this$author == null ? other$author != null : !this$author.equals(other$author)) return false;
        final java.lang.Object this$pkField = this.getPkField();
        final java.lang.Object other$pkField = other.getPkField();
        if (this$pkField == null ? other$pkField != null : !this$pkField.equals(other$pkField)) return false;
        final java.lang.Object this$pkJavaType = this.getPkJavaType();
        final java.lang.Object other$pkJavaType = other.getPkJavaType();
        if (this$pkJavaType == null ? other$pkJavaType != null : !this$pkJavaType.equals(other$pkJavaType)) return false;
        final java.lang.Object this$pkColumn = this.getPkColumn();
        final java.lang.Object other$pkColumn = other.getPkColumn();
        if (this$pkColumn == null ? other$pkColumn != null : !this$pkColumn.equals(other$pkColumn)) return false;
        final java.lang.Object this$columns = this.getColumns();
        final java.lang.Object other$columns = other.getColumns();
        if (this$columns == null ? other$columns != null : !this$columns.equals(other$columns)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof GenTableConfig;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isHasDeleted() ? 79 : 97);
        result = result * PRIME + (this.isExtendsAudit() ? 79 : 97);
        final java.lang.Object $menuParentId = this.getMenuParentId();
        result = result * PRIME + ($menuParentId == null ? 43 : $menuParentId.hashCode());
        final java.lang.Object $menuIdStart = this.getMenuIdStart();
        result = result * PRIME + ($menuIdStart == null ? 43 : $menuIdStart.hashCode());
        final java.lang.Object $menuSort = this.getMenuSort();
        result = result * PRIME + ($menuSort == null ? 43 : $menuSort.hashCode());
        final java.lang.Object $tableName = this.getTableName();
        result = result * PRIME + ($tableName == null ? 43 : $tableName.hashCode());
        final java.lang.Object $tableComment = this.getTableComment();
        result = result * PRIME + ($tableComment == null ? 43 : $tableComment.hashCode());
        final java.lang.Object $tplType = this.getTplType();
        result = result * PRIME + ($tplType == null ? 43 : $tplType.hashCode());
        final java.lang.Object $treeParentField = this.getTreeParentField();
        result = result * PRIME + ($treeParentField == null ? 43 : $treeParentField.hashCode());
        final java.lang.Object $treeLabelField = this.getTreeLabelField();
        result = result * PRIME + ($treeLabelField == null ? 43 : $treeLabelField.hashCode());
        final java.lang.Object $subTableName = this.getSubTableName();
        result = result * PRIME + ($subTableName == null ? 43 : $subTableName.hashCode());
        final java.lang.Object $subBusinessName = this.getSubBusinessName();
        result = result * PRIME + ($subBusinessName == null ? 43 : $subBusinessName.hashCode());
        final java.lang.Object $subClassName = this.getSubClassName();
        result = result * PRIME + ($subClassName == null ? 43 : $subClassName.hashCode());
        final java.lang.Object $subFunctionName = this.getSubFunctionName();
        result = result * PRIME + ($subFunctionName == null ? 43 : $subFunctionName.hashCode());
        final java.lang.Object $subFkField = this.getSubFkField();
        result = result * PRIME + ($subFkField == null ? 43 : $subFkField.hashCode());
        final java.lang.Object $subFkColumn = this.getSubFkColumn();
        result = result * PRIME + ($subFkColumn == null ? 43 : $subFkColumn.hashCode());
        final java.lang.Object $subColumns = this.getSubColumns();
        result = result * PRIME + ($subColumns == null ? 43 : $subColumns.hashCode());
        final java.lang.Object $moduleName = this.getModuleName();
        result = result * PRIME + ($moduleName == null ? 43 : $moduleName.hashCode());
        final java.lang.Object $businessName = this.getBusinessName();
        result = result * PRIME + ($businessName == null ? 43 : $businessName.hashCode());
        final java.lang.Object $apiResource = this.getApiResource();
        result = result * PRIME + ($apiResource == null ? 43 : $apiResource.hashCode());
        final java.lang.Object $className = this.getClassName();
        result = result * PRIME + ($className == null ? 43 : $className.hashCode());
        final java.lang.Object $functionName = this.getFunctionName();
        result = result * PRIME + ($functionName == null ? 43 : $functionName.hashCode());
        final java.lang.Object $packageName = this.getPackageName();
        result = result * PRIME + ($packageName == null ? 43 : $packageName.hashCode());
        final java.lang.Object $permissionPrefix = this.getPermissionPrefix();
        result = result * PRIME + ($permissionPrefix == null ? 43 : $permissionPrefix.hashCode());
        final java.lang.Object $author = this.getAuthor();
        result = result * PRIME + ($author == null ? 43 : $author.hashCode());
        final java.lang.Object $pkField = this.getPkField();
        result = result * PRIME + ($pkField == null ? 43 : $pkField.hashCode());
        final java.lang.Object $pkJavaType = this.getPkJavaType();
        result = result * PRIME + ($pkJavaType == null ? 43 : $pkJavaType.hashCode());
        final java.lang.Object $pkColumn = this.getPkColumn();
        result = result * PRIME + ($pkColumn == null ? 43 : $pkColumn.hashCode());
        final java.lang.Object $columns = this.getColumns();
        result = result * PRIME + ($columns == null ? 43 : $columns.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "GenTableConfig(tableName=" + this.getTableName() + ", tableComment=" + this.getTableComment() + ", tplType=" + this.getTplType() + ", treeParentField=" + this.getTreeParentField() + ", treeLabelField=" + this.getTreeLabelField() + ", subTableName=" + this.getSubTableName() + ", subBusinessName=" + this.getSubBusinessName() + ", subClassName=" + this.getSubClassName() + ", subFunctionName=" + this.getSubFunctionName() + ", subFkField=" + this.getSubFkField() + ", subFkColumn=" + this.getSubFkColumn() + ", subColumns=" + this.getSubColumns() + ", moduleName=" + this.getModuleName() + ", businessName=" + this.getBusinessName() + ", apiResource=" + this.getApiResource() + ", className=" + this.getClassName() + ", functionName=" + this.getFunctionName() + ", packageName=" + this.getPackageName() + ", permissionPrefix=" + this.getPermissionPrefix() + ", author=" + this.getAuthor() + ", menuParentId=" + this.getMenuParentId() + ", menuIdStart=" + this.getMenuIdStart() + ", menuSort=" + this.getMenuSort() + ", hasDeleted=" + this.isHasDeleted() + ", extendsAudit=" + this.isExtendsAudit() + ", pkField=" + this.getPkField() + ", pkJavaType=" + this.getPkJavaType() + ", pkColumn=" + this.getPkColumn() + ", columns=" + this.getColumns() + ")";
    }
}
