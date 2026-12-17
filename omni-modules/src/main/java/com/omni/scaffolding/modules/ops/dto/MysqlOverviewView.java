package com.omni.scaffolding.modules.ops.dto;

/**
 * MySQL 当前库概览。
 */
public class MysqlOverviewView {
    /**
     * MySQL 版本。
     */
    private String version;
    /**
     * 当前库名。
     */
    private String schema;
    /**
     * 表数量。
     */
    private Long tableCount;
    /**
     * 总行数估算。
     */
    private Long totalRows;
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
     * 默认字符集。
     */
    private String characterSet;
    /**
     * 默认排序规则。
     */
    private String collation;

    /** 无参构造，供反序列化使用。 */
    public MysqlOverviewView() {
    }

    /**
     * MySQL 版本。
     */
    public String getVersion() {
        return this.version;
    }

    /**
     * 当前库名。
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * 表数量。
     */
    public Long getTableCount() {
        return this.tableCount;
    }

    /**
     * 总行数估算。
     */
    public Long getTotalRows() {
        return this.totalRows;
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
     * 默认字符集。
     */
    public String getCharacterSet() {
        return this.characterSet;
    }

    /**
     * 默认排序规则。
     */
    public String getCollation() {
        return this.collation;
    }

    /**
     * MySQL 版本。
     */
    public void setVersion(final String version) {
        this.version = version;
    }

    /**
     * 当前库名。
     */
    public void setSchema(final String schema) {
        this.schema = schema;
    }

    /**
     * 表数量。
     */
    public void setTableCount(final Long tableCount) {
        this.tableCount = tableCount;
    }

    /**
     * 总行数估算。
     */
    public void setTotalRows(final Long totalRows) {
        this.totalRows = totalRows;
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
     * 默认字符集。
     */
    public void setCharacterSet(final String characterSet) {
        this.characterSet = characterSet;
    }

    /**
     * 默认排序规则。
     */
    public void setCollation(final String collation) {
        this.collation = collation;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlOverviewView)) return false;
        final MysqlOverviewView other = (MysqlOverviewView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$tableCount = this.getTableCount();
        final java.lang.Object other$tableCount = other.getTableCount();
        if (this$tableCount == null ? other$tableCount != null : !this$tableCount.equals(other$tableCount)) return false;
        final java.lang.Object this$totalRows = this.getTotalRows();
        final java.lang.Object other$totalRows = other.getTotalRows();
        if (this$totalRows == null ? other$totalRows != null : !this$totalRows.equals(other$totalRows)) return false;
        final java.lang.Object this$dataLength = this.getDataLength();
        final java.lang.Object other$dataLength = other.getDataLength();
        if (this$dataLength == null ? other$dataLength != null : !this$dataLength.equals(other$dataLength)) return false;
        final java.lang.Object this$indexLength = this.getIndexLength();
        final java.lang.Object other$indexLength = other.getIndexLength();
        if (this$indexLength == null ? other$indexLength != null : !this$indexLength.equals(other$indexLength)) return false;
        final java.lang.Object this$dataFree = this.getDataFree();
        final java.lang.Object other$dataFree = other.getDataFree();
        if (this$dataFree == null ? other$dataFree != null : !this$dataFree.equals(other$dataFree)) return false;
        final java.lang.Object this$version = this.getVersion();
        final java.lang.Object other$version = other.getVersion();
        if (this$version == null ? other$version != null : !this$version.equals(other$version)) return false;
        final java.lang.Object this$schema = this.getSchema();
        final java.lang.Object other$schema = other.getSchema();
        if (this$schema == null ? other$schema != null : !this$schema.equals(other$schema)) return false;
        final java.lang.Object this$characterSet = this.getCharacterSet();
        final java.lang.Object other$characterSet = other.getCharacterSet();
        if (this$characterSet == null ? other$characterSet != null : !this$characterSet.equals(other$characterSet)) return false;
        final java.lang.Object this$collation = this.getCollation();
        final java.lang.Object other$collation = other.getCollation();
        if (this$collation == null ? other$collation != null : !this$collation.equals(other$collation)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlOverviewView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $tableCount = this.getTableCount();
        result = result * PRIME + ($tableCount == null ? 43 : $tableCount.hashCode());
        final java.lang.Object $totalRows = this.getTotalRows();
        result = result * PRIME + ($totalRows == null ? 43 : $totalRows.hashCode());
        final java.lang.Object $dataLength = this.getDataLength();
        result = result * PRIME + ($dataLength == null ? 43 : $dataLength.hashCode());
        final java.lang.Object $indexLength = this.getIndexLength();
        result = result * PRIME + ($indexLength == null ? 43 : $indexLength.hashCode());
        final java.lang.Object $dataFree = this.getDataFree();
        result = result * PRIME + ($dataFree == null ? 43 : $dataFree.hashCode());
        final java.lang.Object $version = this.getVersion();
        result = result * PRIME + ($version == null ? 43 : $version.hashCode());
        final java.lang.Object $schema = this.getSchema();
        result = result * PRIME + ($schema == null ? 43 : $schema.hashCode());
        final java.lang.Object $characterSet = this.getCharacterSet();
        result = result * PRIME + ($characterSet == null ? 43 : $characterSet.hashCode());
        final java.lang.Object $collation = this.getCollation();
        result = result * PRIME + ($collation == null ? 43 : $collation.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlOverviewView(version=" + this.getVersion() + ", schema=" + this.getSchema() + ", tableCount=" + this.getTableCount() + ", totalRows=" + this.getTotalRows() + ", dataLength=" + this.getDataLength() + ", indexLength=" + this.getIndexLength() + ", dataFree=" + this.getDataFree() + ", characterSet=" + this.getCharacterSet() + ", collation=" + this.getCollation() + ")";
    }
}
