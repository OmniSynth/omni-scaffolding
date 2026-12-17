package com.omni.scaffolding.modules.ops.dto;

/**
 * MySQL 索引信息（按索引名聚合列）。
 */
public class MysqlIndexView {
    /**
     * 索引名。
     */
    private String name;
    /**
     * 是否唯一索引。
     */
    private boolean unique;
    /**
     * 索引类型（如 BTREE）。
     */
    private String indexType;
    /**
     * 索引列（逗号分隔）。
     */
    private String columns;
    /**
     * 基数估算。
     */
    private Long cardinality;

    /** 无参构造，供反序列化使用。 */
    public MysqlIndexView() {
    }

    /**
     * 索引名。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 是否唯一索引。
     */
    public boolean isUnique() {
        return this.unique;
    }

    /**
     * 索引类型（如 BTREE）。
     */
    public String getIndexType() {
        return this.indexType;
    }

    /**
     * 索引列（逗号分隔）。
     */
    public String getColumns() {
        return this.columns;
    }

    /**
     * 基数估算。
     */
    public Long getCardinality() {
        return this.cardinality;
    }

    /**
     * 索引名。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 是否唯一索引。
     */
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }

    /**
     * 索引类型（如 BTREE）。
     */
    public void setIndexType(final String indexType) {
        this.indexType = indexType;
    }

    /**
     * 索引列（逗号分隔）。
     */
    public void setColumns(final String columns) {
        this.columns = columns;
    }

    /**
     * 基数估算。
     */
    public void setCardinality(final Long cardinality) {
        this.cardinality = cardinality;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlIndexView)) return false;
        final MysqlIndexView other = (MysqlIndexView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isUnique() != other.isUnique()) return false;
        final java.lang.Object this$cardinality = this.getCardinality();
        final java.lang.Object other$cardinality = other.getCardinality();
        if (this$cardinality == null ? other$cardinality != null : !this$cardinality.equals(other$cardinality)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$indexType = this.getIndexType();
        final java.lang.Object other$indexType = other.getIndexType();
        if (this$indexType == null ? other$indexType != null : !this$indexType.equals(other$indexType)) return false;
        final java.lang.Object this$columns = this.getColumns();
        final java.lang.Object other$columns = other.getColumns();
        if (this$columns == null ? other$columns != null : !this$columns.equals(other$columns)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlIndexView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isUnique() ? 79 : 97);
        final java.lang.Object $cardinality = this.getCardinality();
        result = result * PRIME + ($cardinality == null ? 43 : $cardinality.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $indexType = this.getIndexType();
        result = result * PRIME + ($indexType == null ? 43 : $indexType.hashCode());
        final java.lang.Object $columns = this.getColumns();
        result = result * PRIME + ($columns == null ? 43 : $columns.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlIndexView(name=" + this.getName() + ", unique=" + this.isUnique() + ", indexType=" + this.getIndexType() + ", columns=" + this.getColumns() + ", cardinality=" + this.getCardinality() + ")";
    }
}
