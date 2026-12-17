package com.omni.scaffolding.modules.ops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * 创建索引请求。
 */
public class MysqlCreateIndexRequest {
    /**
     * 表名，必填。
     */
    @NotBlank(message = "表名不能为空")
    @Size(max = 64, message = "表名长度不能超过 64")
    private String table;
    /**
     * 索引名，必填。
     */
    @NotBlank(message = "索引名不能为空")
    @Size(max = 64, message = "索引名长度不能超过 64")
    private String name;
    /**
     * 索引列，必填。
     */
    @NotEmpty(message = "索引列不能为空")
    @Size(max = 16, message = "索引列最多 16 个")
    private List<@NotBlank(message = "列名不能为空") @Size(max = 64) String> columns;
    /**
     * 是否唯一索引。
     */
    private boolean unique;

    /** 无参构造，供反序列化使用。 */
    public MysqlCreateIndexRequest() {
    }

    /**
     * 表名，必填。
     */
    public String getTable() {
        return this.table;
    }

    /**
     * 索引名，必填。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 索引列，必填。
     */
    public List<@NotBlank(message = "列名不能为空") @Size(max = 64) String> getColumns() {
        return this.columns;
    }

    /**
     * 是否唯一索引。
     */
    public boolean isUnique() {
        return this.unique;
    }

    /**
     * 表名，必填。
     */
    public void setTable(final String table) {
        this.table = table;
    }

    /**
     * 索引名，必填。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 索引列，必填。
     */
    public void setColumns(final List<@NotBlank(message = "列名不能为空") @Size(max = 64) String> columns) {
        this.columns = columns;
    }

    /**
     * 是否唯一索引。
     */
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlCreateIndexRequest)) return false;
        final MysqlCreateIndexRequest other = (MysqlCreateIndexRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isUnique() != other.isUnique()) return false;
        final java.lang.Object this$table = this.getTable();
        final java.lang.Object other$table = other.getTable();
        if (this$table == null ? other$table != null : !this$table.equals(other$table)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$columns = this.getColumns();
        final java.lang.Object other$columns = other.getColumns();
        if (this$columns == null ? other$columns != null : !this$columns.equals(other$columns)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlCreateIndexRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isUnique() ? 79 : 97);
        final java.lang.Object $table = this.getTable();
        result = result * PRIME + ($table == null ? 43 : $table.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $columns = this.getColumns();
        result = result * PRIME + ($columns == null ? 43 : $columns.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlCreateIndexRequest(table=" + this.getTable() + ", name=" + this.getName() + ", columns=" + this.getColumns() + ", unique=" + this.isUnique() + ")";
    }
}
