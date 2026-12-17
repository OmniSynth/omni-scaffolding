package com.omni.scaffolding.modules.ops.dto;

/**
 * MySQL 表列表项。
 */
public class MysqlTableView {
    /**
     * 表名。
     */
    private String name;
    /**
     * 存储引擎。
     */
    private String engine;
    /**
     * 行数估算。
     */
    private Long tableRows;
    /**
     * 数据文件大小（字节）。
     */
    private Long dataLength;
    /**
     * 索引文件大小（字节）。
     */
    private Long indexLength;
    /**
     * 碎片空间（字节）。
     */
    private Long dataFree;
    /**
     * 排序规则。
     */
    private String collation;
    /**
     * 表注释。
     */
    private String comment;
    /**
     * 创建时间。
     */
    private String createTime;
    /**
     * 最后更新时间。
     */
    private String updateTime;

    /** 无参构造，供反序列化使用。 */
    public MysqlTableView() {
    }

    /**
     * 表名。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 存储引擎。
     */
    public String getEngine() {
        return this.engine;
    }

    /**
     * 行数估算。
     */
    public Long getTableRows() {
        return this.tableRows;
    }

    /**
     * 数据文件大小（字节）。
     */
    public Long getDataLength() {
        return this.dataLength;
    }

    /**
     * 索引文件大小（字节）。
     */
    public Long getIndexLength() {
        return this.indexLength;
    }

    /**
     * 碎片空间（字节）。
     */
    public Long getDataFree() {
        return this.dataFree;
    }

    /**
     * 排序规则。
     */
    public String getCollation() {
        return this.collation;
    }

    /**
     * 表注释。
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * 创建时间。
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * 最后更新时间。
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    /**
     * 表名。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 存储引擎。
     */
    public void setEngine(final String engine) {
        this.engine = engine;
    }

    /**
     * 行数估算。
     */
    public void setTableRows(final Long tableRows) {
        this.tableRows = tableRows;
    }

    /**
     * 数据文件大小（字节）。
     */
    public void setDataLength(final Long dataLength) {
        this.dataLength = dataLength;
    }

    /**
     * 索引文件大小（字节）。
     */
    public void setIndexLength(final Long indexLength) {
        this.indexLength = indexLength;
    }

    /**
     * 碎片空间（字节）。
     */
    public void setDataFree(final Long dataFree) {
        this.dataFree = dataFree;
    }

    /**
     * 排序规则。
     */
    public void setCollation(final String collation) {
        this.collation = collation;
    }

    /**
     * 表注释。
     */
    public void setComment(final String comment) {
        this.comment = comment;
    }

    /**
     * 创建时间。
     */
    public void setCreateTime(final String createTime) {
        this.createTime = createTime;
    }

    /**
     * 最后更新时间。
     */
    public void setUpdateTime(final String updateTime) {
        this.updateTime = updateTime;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlTableView)) return false;
        final MysqlTableView other = (MysqlTableView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$tableRows = this.getTableRows();
        final java.lang.Object other$tableRows = other.getTableRows();
        if (this$tableRows == null ? other$tableRows != null : !this$tableRows.equals(other$tableRows)) return false;
        final java.lang.Object this$dataLength = this.getDataLength();
        final java.lang.Object other$dataLength = other.getDataLength();
        if (this$dataLength == null ? other$dataLength != null : !this$dataLength.equals(other$dataLength)) return false;
        final java.lang.Object this$indexLength = this.getIndexLength();
        final java.lang.Object other$indexLength = other.getIndexLength();
        if (this$indexLength == null ? other$indexLength != null : !this$indexLength.equals(other$indexLength)) return false;
        final java.lang.Object this$dataFree = this.getDataFree();
        final java.lang.Object other$dataFree = other.getDataFree();
        if (this$dataFree == null ? other$dataFree != null : !this$dataFree.equals(other$dataFree)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$engine = this.getEngine();
        final java.lang.Object other$engine = other.getEngine();
        if (this$engine == null ? other$engine != null : !this$engine.equals(other$engine)) return false;
        final java.lang.Object this$collation = this.getCollation();
        final java.lang.Object other$collation = other.getCollation();
        if (this$collation == null ? other$collation != null : !this$collation.equals(other$collation)) return false;
        final java.lang.Object this$comment = this.getComment();
        final java.lang.Object other$comment = other.getComment();
        if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment)) return false;
        final java.lang.Object this$createTime = this.getCreateTime();
        final java.lang.Object other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) return false;
        final java.lang.Object this$updateTime = this.getUpdateTime();
        final java.lang.Object other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !this$updateTime.equals(other$updateTime)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlTableView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $tableRows = this.getTableRows();
        result = result * PRIME + ($tableRows == null ? 43 : $tableRows.hashCode());
        final java.lang.Object $dataLength = this.getDataLength();
        result = result * PRIME + ($dataLength == null ? 43 : $dataLength.hashCode());
        final java.lang.Object $indexLength = this.getIndexLength();
        result = result * PRIME + ($indexLength == null ? 43 : $indexLength.hashCode());
        final java.lang.Object $dataFree = this.getDataFree();
        result = result * PRIME + ($dataFree == null ? 43 : $dataFree.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $engine = this.getEngine();
        result = result * PRIME + ($engine == null ? 43 : $engine.hashCode());
        final java.lang.Object $collation = this.getCollation();
        result = result * PRIME + ($collation == null ? 43 : $collation.hashCode());
        final java.lang.Object $comment = this.getComment();
        result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
        final java.lang.Object $createTime = this.getCreateTime();
        result = result * PRIME + ($createTime == null ? 43 : $createTime.hashCode());
        final java.lang.Object $updateTime = this.getUpdateTime();
        result = result * PRIME + ($updateTime == null ? 43 : $updateTime.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlTableView(name=" + this.getName() + ", engine=" + this.getEngine() + ", tableRows=" + this.getTableRows() + ", dataLength=" + this.getDataLength() + ", indexLength=" + this.getIndexLength() + ", dataFree=" + this.getDataFree() + ", collation=" + this.getCollation() + ", comment=" + this.getComment() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ")";
    }
}
