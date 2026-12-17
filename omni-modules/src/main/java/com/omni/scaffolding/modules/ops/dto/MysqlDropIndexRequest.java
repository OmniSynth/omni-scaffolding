package com.omni.scaffolding.modules.ops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 删除索引请求。
 */
public class MysqlDropIndexRequest {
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

    /** 无参构造，供反序列化使用。 */
    public MysqlDropIndexRequest() {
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlDropIndexRequest)) return false;
        final MysqlDropIndexRequest other = (MysqlDropIndexRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$table = this.getTable();
        final java.lang.Object other$table = other.getTable();
        if (this$table == null ? other$table != null : !this$table.equals(other$table)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlDropIndexRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $table = this.getTable();
        result = result * PRIME + ($table == null ? 43 : $table.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlDropIndexRequest(table=" + this.getTable() + ", name=" + this.getName() + ")";
    }
}
