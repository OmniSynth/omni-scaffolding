package com.omni.scaffolding.modules.tool.gen.dto;

/**
 * 代码生成：单列配置。
 */
public class GenColumnConfig {
    /**
     * 数据库列名。
     */
    private String columnName;
    /**
     * 列类型（含长度，如 varchar(64)）。
     */
    private String columnType;
    /**
     * 列注释 / 显示名。
     */
    private String columnComment;
    /**
     * Java 字段名（驼峰）。
     */
    private String javaField;
    /**
     * Java 类型，如 Long / String / Instant。
     */
    private String javaType;
    /**
     * 是否主键。
     */
    private boolean pk;
    /**
     * 是否自增。
     */
    private boolean increment;
    /**
     * 是否可空。
     */
    private boolean nullable;
    /**
     * 列表是否展示。
     */
    private boolean list;
    /**
     * 表单是否编辑。
     */
    private boolean form;
    /**
     * 表单是否必填。
     */
    private boolean required;
    /**
     * 查询类型：NONE / EQ / LIKE / BETWEEN。
     */
    private String queryType = "NONE";
    /**
     * 可选字典类型编码；配置后为读模型生成 {@code @DictText}。
     */
    private String dictType;
    /**
     * 是否审计/系统字段（created_at 等，一般不进表单）。
     */
    private boolean audit;
    /**
     * 是否逻辑删除字段。
     */
    private boolean logicDelete;

    /** 无参构造，供反序列化使用。 */
    public GenColumnConfig() {
    }

    /**
     * 数据库列名。
     */
    public String getColumnName() {
        return this.columnName;
    }

    /**
     * 列类型（含长度，如 varchar(64)）。
     */
    public String getColumnType() {
        return this.columnType;
    }

    /**
     * 列注释 / 显示名。
     */
    public String getColumnComment() {
        return this.columnComment;
    }

    /**
     * Java 字段名（驼峰）。
     */
    public String getJavaField() {
        return this.javaField;
    }

    /**
     * Java 类型，如 Long / String / Instant。
     */
    public String getJavaType() {
        return this.javaType;
    }

    /**
     * 是否主键。
     */
    public boolean isPk() {
        return this.pk;
    }

    /**
     * 是否自增。
     */
    public boolean isIncrement() {
        return this.increment;
    }

    /**
     * 是否可空。
     */
    public boolean isNullable() {
        return this.nullable;
    }

    /**
     * 列表是否展示。
     */
    public boolean isList() {
        return this.list;
    }

    /**
     * 表单是否编辑。
     */
    public boolean isForm() {
        return this.form;
    }

    /**
     * 表单是否必填。
     */
    public boolean isRequired() {
        return this.required;
    }

    /**
     * 查询类型：NONE / EQ / LIKE / BETWEEN。
     */
    public String getQueryType() {
        return this.queryType;
    }

    /**
     * 可选字典类型编码；配置后为读模型生成 {@code @DictText}。
     */
    public String getDictType() {
        return this.dictType;
    }

    /**
     * 是否审计/系统字段（created_at 等，一般不进表单）。
     */
    public boolean isAudit() {
        return this.audit;
    }

    /**
     * 是否逻辑删除字段。
     */
    public boolean isLogicDelete() {
        return this.logicDelete;
    }

    /**
     * 数据库列名。
     */
    public void setColumnName(final String columnName) {
        this.columnName = columnName;
    }

    /**
     * 列类型（含长度，如 varchar(64)）。
     */
    public void setColumnType(final String columnType) {
        this.columnType = columnType;
    }

    /**
     * 列注释 / 显示名。
     */
    public void setColumnComment(final String columnComment) {
        this.columnComment = columnComment;
    }

    /**
     * Java 字段名（驼峰）。
     */
    public void setJavaField(final String javaField) {
        this.javaField = javaField;
    }

    /**
     * Java 类型，如 Long / String / Instant。
     */
    public void setJavaType(final String javaType) {
        this.javaType = javaType;
    }

    /**
     * 是否主键。
     */
    public void setPk(final boolean pk) {
        this.pk = pk;
    }

    /**
     * 是否自增。
     */
    public void setIncrement(final boolean increment) {
        this.increment = increment;
    }

    /**
     * 是否可空。
     */
    public void setNullable(final boolean nullable) {
        this.nullable = nullable;
    }

    /**
     * 列表是否展示。
     */
    public void setList(final boolean list) {
        this.list = list;
    }

    /**
     * 表单是否编辑。
     */
    public void setForm(final boolean form) {
        this.form = form;
    }

    /**
     * 表单是否必填。
     */
    public void setRequired(final boolean required) {
        this.required = required;
    }

    /**
     * 查询类型：NONE / EQ / LIKE / BETWEEN。
     */
    public void setQueryType(final String queryType) {
        this.queryType = queryType;
    }

    /**
     * 可选字典类型编码；配置后为读模型生成 {@code @DictText}。
     */
    public void setDictType(final String dictType) {
        this.dictType = dictType;
    }

    /**
     * 是否审计/系统字段（created_at 等，一般不进表单）。
     */
    public void setAudit(final boolean audit) {
        this.audit = audit;
    }

    /**
     * 是否逻辑删除字段。
     */
    public void setLogicDelete(final boolean logicDelete) {
        this.logicDelete = logicDelete;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof GenColumnConfig)) return false;
        final GenColumnConfig other = (GenColumnConfig) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isPk() != other.isPk()) return false;
        if (this.isIncrement() != other.isIncrement()) return false;
        if (this.isNullable() != other.isNullable()) return false;
        if (this.isList() != other.isList()) return false;
        if (this.isForm() != other.isForm()) return false;
        if (this.isRequired() != other.isRequired()) return false;
        if (this.isAudit() != other.isAudit()) return false;
        if (this.isLogicDelete() != other.isLogicDelete()) return false;
        final java.lang.Object this$columnName = this.getColumnName();
        final java.lang.Object other$columnName = other.getColumnName();
        if (this$columnName == null ? other$columnName != null : !this$columnName.equals(other$columnName)) return false;
        final java.lang.Object this$columnType = this.getColumnType();
        final java.lang.Object other$columnType = other.getColumnType();
        if (this$columnType == null ? other$columnType != null : !this$columnType.equals(other$columnType)) return false;
        final java.lang.Object this$columnComment = this.getColumnComment();
        final java.lang.Object other$columnComment = other.getColumnComment();
        if (this$columnComment == null ? other$columnComment != null : !this$columnComment.equals(other$columnComment)) return false;
        final java.lang.Object this$javaField = this.getJavaField();
        final java.lang.Object other$javaField = other.getJavaField();
        if (this$javaField == null ? other$javaField != null : !this$javaField.equals(other$javaField)) return false;
        final java.lang.Object this$javaType = this.getJavaType();
        final java.lang.Object other$javaType = other.getJavaType();
        if (this$javaType == null ? other$javaType != null : !this$javaType.equals(other$javaType)) return false;
        final java.lang.Object this$queryType = this.getQueryType();
        final java.lang.Object other$queryType = other.getQueryType();
        if (this$queryType == null ? other$queryType != null : !this$queryType.equals(other$queryType)) return false;
        final java.lang.Object this$dictType = this.getDictType();
        final java.lang.Object other$dictType = other.getDictType();
        if (this$dictType == null ? other$dictType != null : !this$dictType.equals(other$dictType)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof GenColumnConfig;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isPk() ? 79 : 97);
        result = result * PRIME + (this.isIncrement() ? 79 : 97);
        result = result * PRIME + (this.isNullable() ? 79 : 97);
        result = result * PRIME + (this.isList() ? 79 : 97);
        result = result * PRIME + (this.isForm() ? 79 : 97);
        result = result * PRIME + (this.isRequired() ? 79 : 97);
        result = result * PRIME + (this.isAudit() ? 79 : 97);
        result = result * PRIME + (this.isLogicDelete() ? 79 : 97);
        final java.lang.Object $columnName = this.getColumnName();
        result = result * PRIME + ($columnName == null ? 43 : $columnName.hashCode());
        final java.lang.Object $columnType = this.getColumnType();
        result = result * PRIME + ($columnType == null ? 43 : $columnType.hashCode());
        final java.lang.Object $columnComment = this.getColumnComment();
        result = result * PRIME + ($columnComment == null ? 43 : $columnComment.hashCode());
        final java.lang.Object $javaField = this.getJavaField();
        result = result * PRIME + ($javaField == null ? 43 : $javaField.hashCode());
        final java.lang.Object $javaType = this.getJavaType();
        result = result * PRIME + ($javaType == null ? 43 : $javaType.hashCode());
        final java.lang.Object $queryType = this.getQueryType();
        result = result * PRIME + ($queryType == null ? 43 : $queryType.hashCode());
        final java.lang.Object $dictType = this.getDictType();
        result = result * PRIME + ($dictType == null ? 43 : $dictType.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "GenColumnConfig(columnName=" + this.getColumnName() + ", columnType=" + this.getColumnType() + ", columnComment=" + this.getColumnComment() + ", javaField=" + this.getJavaField() + ", javaType=" + this.getJavaType() + ", pk=" + this.isPk() + ", increment=" + this.isIncrement() + ", nullable=" + this.isNullable() + ", list=" + this.isList() + ", form=" + this.isForm() + ", required=" + this.isRequired() + ", queryType=" + this.getQueryType() + ", dictType=" + this.getDictType() + ", audit=" + this.isAudit() + ", logicDelete=" + this.isLogicDelete() + ")";
    }
}
