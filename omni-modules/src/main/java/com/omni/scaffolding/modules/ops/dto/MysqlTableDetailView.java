package com.omni.scaffolding.modules.ops.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * MySQL 表详情：列、索引、建表 DDL。
 */
public class MysqlTableDetailView {
    /**
     * 表摘要。
     */
    private MysqlTableView table;
    /**
     * 列列表。
     */
    private List<MysqlColumnView> columns = new ArrayList<>();
    /**
     * 索引列表。
     */
    private List<MysqlIndexView> indexes = new ArrayList<>();
    /**
     * 建表 DDL。
     */
    private String ddl;

    /** 无参构造，供反序列化使用。 */
    public MysqlTableDetailView() {
    }

    /**
     * 表摘要。
     */
    public MysqlTableView getTable() {
        return this.table;
    }

    /**
     * 列列表。
     */
    public List<MysqlColumnView> getColumns() {
        return this.columns;
    }

    /**
     * 索引列表。
     */
    public List<MysqlIndexView> getIndexes() {
        return this.indexes;
    }

    /**
     * 建表 DDL。
     */
    public String getDdl() {
        return this.ddl;
    }

    /**
     * 表摘要。
     */
    public void setTable(final MysqlTableView table) {
        this.table = table;
    }

    /**
     * 列列表。
     */
    public void setColumns(final List<MysqlColumnView> columns) {
        this.columns = columns;
    }

    /**
     * 索引列表。
     */
    public void setIndexes(final List<MysqlIndexView> indexes) {
        this.indexes = indexes;
    }

    /**
     * 建表 DDL。
     */
    public void setDdl(final String ddl) {
        this.ddl = ddl;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlTableDetailView)) return false;
        final MysqlTableDetailView other = (MysqlTableDetailView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$table = this.getTable();
        final java.lang.Object other$table = other.getTable();
        if (this$table == null ? other$table != null : !this$table.equals(other$table)) return false;
        final java.lang.Object this$columns = this.getColumns();
        final java.lang.Object other$columns = other.getColumns();
        if (this$columns == null ? other$columns != null : !this$columns.equals(other$columns)) return false;
        final java.lang.Object this$indexes = this.getIndexes();
        final java.lang.Object other$indexes = other.getIndexes();
        if (this$indexes == null ? other$indexes != null : !this$indexes.equals(other$indexes)) return false;
        final java.lang.Object this$ddl = this.getDdl();
        final java.lang.Object other$ddl = other.getDdl();
        if (this$ddl == null ? other$ddl != null : !this$ddl.equals(other$ddl)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlTableDetailView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $table = this.getTable();
        result = result * PRIME + ($table == null ? 43 : $table.hashCode());
        final java.lang.Object $columns = this.getColumns();
        result = result * PRIME + ($columns == null ? 43 : $columns.hashCode());
        final java.lang.Object $indexes = this.getIndexes();
        result = result * PRIME + ($indexes == null ? 43 : $indexes.hashCode());
        final java.lang.Object $ddl = this.getDdl();
        result = result * PRIME + ($ddl == null ? 43 : $ddl.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlTableDetailView(table=" + this.getTable() + ", columns=" + this.getColumns() + ", indexes=" + this.getIndexes() + ", ddl=" + this.getDdl() + ")";
    }
}
