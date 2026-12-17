package com.omni.scaffolding.modules.ops.dto;

/**
 * MySQL 列信息。
 */
public class MysqlColumnView {
    /**
     * 列名。
     */
    private String name;
    /**
     * 列类型。
     */
    private String type;
    /**
     * 是否可空（YES / NO）。
     */
    private String nullable;
    /**
     * 键类型（PRI / UNI / MUL 等）。
     */
    private String columnKey;
    /**
     * 默认值。
     */
    private String defaultValue;
    /**
     * 额外属性（如 auto_increment）。
     */
    private String extra;
    /**
     * 列注释。
     */
    private String comment;
    /**
     * 列序号。
     */
    private Long ordinalPosition;

    /** 无参构造，供反序列化使用。 */
    public MysqlColumnView() {
    }

    /**
     * 列名。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 列类型。
     */
    public String getType() {
        return this.type;
    }

    /**
     * 是否可空（YES / NO）。
     */
    public String getNullable() {
        return this.nullable;
    }

    /**
     * 键类型（PRI / UNI / MUL 等）。
     */
    public String getColumnKey() {
        return this.columnKey;
    }

    /**
     * 默认值。
     */
    public String getDefaultValue() {
        return this.defaultValue;
    }

    /**
     * 额外属性（如 auto_increment）。
     */
    public String getExtra() {
        return this.extra;
    }

    /**
     * 列注释。
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * 列序号。
     */
    public Long getOrdinalPosition() {
        return this.ordinalPosition;
    }

    /**
     * 列名。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 列类型。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 是否可空（YES / NO）。
     */
    public void setNullable(final String nullable) {
        this.nullable = nullable;
    }

    /**
     * 键类型（PRI / UNI / MUL 等）。
     */
    public void setColumnKey(final String columnKey) {
        this.columnKey = columnKey;
    }

    /**
     * 默认值。
     */
    public void setDefaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
    }

    /**
     * 额外属性（如 auto_increment）。
     */
    public void setExtra(final String extra) {
        this.extra = extra;
    }

    /**
     * 列注释。
     */
    public void setComment(final String comment) {
        this.comment = comment;
    }

    /**
     * 列序号。
     */
    public void setOrdinalPosition(final Long ordinalPosition) {
        this.ordinalPosition = ordinalPosition;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlColumnView)) return false;
        final MysqlColumnView other = (MysqlColumnView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$ordinalPosition = this.getOrdinalPosition();
        final java.lang.Object other$ordinalPosition = other.getOrdinalPosition();
        if (this$ordinalPosition == null ? other$ordinalPosition != null : !this$ordinalPosition.equals(other$ordinalPosition)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$nullable = this.getNullable();
        final java.lang.Object other$nullable = other.getNullable();
        if (this$nullable == null ? other$nullable != null : !this$nullable.equals(other$nullable)) return false;
        final java.lang.Object this$columnKey = this.getColumnKey();
        final java.lang.Object other$columnKey = other.getColumnKey();
        if (this$columnKey == null ? other$columnKey != null : !this$columnKey.equals(other$columnKey)) return false;
        final java.lang.Object this$defaultValue = this.getDefaultValue();
        final java.lang.Object other$defaultValue = other.getDefaultValue();
        if (this$defaultValue == null ? other$defaultValue != null : !this$defaultValue.equals(other$defaultValue)) return false;
        final java.lang.Object this$extra = this.getExtra();
        final java.lang.Object other$extra = other.getExtra();
        if (this$extra == null ? other$extra != null : !this$extra.equals(other$extra)) return false;
        final java.lang.Object this$comment = this.getComment();
        final java.lang.Object other$comment = other.getComment();
        if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlColumnView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $ordinalPosition = this.getOrdinalPosition();
        result = result * PRIME + ($ordinalPosition == null ? 43 : $ordinalPosition.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $nullable = this.getNullable();
        result = result * PRIME + ($nullable == null ? 43 : $nullable.hashCode());
        final java.lang.Object $columnKey = this.getColumnKey();
        result = result * PRIME + ($columnKey == null ? 43 : $columnKey.hashCode());
        final java.lang.Object $defaultValue = this.getDefaultValue();
        result = result * PRIME + ($defaultValue == null ? 43 : $defaultValue.hashCode());
        final java.lang.Object $extra = this.getExtra();
        result = result * PRIME + ($extra == null ? 43 : $extra.hashCode());
        final java.lang.Object $comment = this.getComment();
        result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlColumnView(name=" + this.getName() + ", type=" + this.getType() + ", nullable=" + this.getNullable() + ", columnKey=" + this.getColumnKey() + ", defaultValue=" + this.getDefaultValue() + ", extra=" + this.getExtra() + ", comment=" + this.getComment() + ", ordinalPosition=" + this.getOrdinalPosition() + ")";
    }
}
