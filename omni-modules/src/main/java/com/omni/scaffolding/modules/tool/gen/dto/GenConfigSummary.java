package com.omni.scaffolding.modules.tool.gen.dto;

import java.time.Instant;

/**
 * 已保存代码生成配置摘要。
 */
public class GenConfigSummary {
    private Long id;
    private String tableName;
    private String functionName;
    private String tplType;
    private Instant updatedAt;

    /** 无参构造，供反序列化使用。 */
    public GenConfigSummary() {
    }

    public Long getId() {
        return this.id;
    }

    public String getTableName() {
        return this.tableName;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public String getTplType() {
        return this.tplType;
    }

    public Instant getUpdatedAt() {
        return this.updatedAt;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }

    public void setFunctionName(final String functionName) {
        this.functionName = functionName;
    }

    public void setTplType(final String tplType) {
        this.tplType = tplType;
    }

    public void setUpdatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof GenConfigSummary)) return false;
        final GenConfigSummary other = (GenConfigSummary) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$tableName = this.getTableName();
        final java.lang.Object other$tableName = other.getTableName();
        if (this$tableName == null ? other$tableName != null : !this$tableName.equals(other$tableName)) return false;
        final java.lang.Object this$functionName = this.getFunctionName();
        final java.lang.Object other$functionName = other.getFunctionName();
        if (this$functionName == null ? other$functionName != null : !this$functionName.equals(other$functionName)) return false;
        final java.lang.Object this$tplType = this.getTplType();
        final java.lang.Object other$tplType = other.getTplType();
        if (this$tplType == null ? other$tplType != null : !this$tplType.equals(other$tplType)) return false;
        final java.lang.Object this$updatedAt = this.getUpdatedAt();
        final java.lang.Object other$updatedAt = other.getUpdatedAt();
        if (this$updatedAt == null ? other$updatedAt != null : !this$updatedAt.equals(other$updatedAt)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof GenConfigSummary;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $tableName = this.getTableName();
        result = result * PRIME + ($tableName == null ? 43 : $tableName.hashCode());
        final java.lang.Object $functionName = this.getFunctionName();
        result = result * PRIME + ($functionName == null ? 43 : $functionName.hashCode());
        final java.lang.Object $tplType = this.getTplType();
        result = result * PRIME + ($tplType == null ? 43 : $tplType.hashCode());
        final java.lang.Object $updatedAt = this.getUpdatedAt();
        result = result * PRIME + ($updatedAt == null ? 43 : $updatedAt.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "GenConfigSummary(id=" + this.getId() + ", tableName=" + this.getTableName() + ", functionName=" + this.getFunctionName() + ", tplType=" + this.getTplType() + ", updatedAt=" + this.getUpdatedAt() + ")";
    }
}
