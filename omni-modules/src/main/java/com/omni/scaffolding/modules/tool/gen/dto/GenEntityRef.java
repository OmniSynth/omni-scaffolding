package com.omni.scaffolding.modules.tool.gen.dto;

/**
 * 可反向生成的 JPA Entity 引用。
 */
public class GenEntityRef {
    /**
     * 全限定类名。
     */
    private String className;
    /**
     * 简单类名。
     */
    private String simpleName;
    /**
     * 表名。
     */
    private String tableName;
    /**
     * 所属模块包段，如 system。
     */
    private String moduleName;

    /**
     * 全限定类名。
     */
    public String getClassName() {
        return this.className;
    }

    /**
     * 简单类名。
     */
    public String getSimpleName() {
        return this.simpleName;
    }

    /**
     * 表名。
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * 所属模块包段，如 system。
     */
    public String getModuleName() {
        return this.moduleName;
    }

    /**
     * 全限定类名。
     */
    public void setClassName(final String className) {
        this.className = className;
    }

    /**
     * 简单类名。
     */
    public void setSimpleName(final String simpleName) {
        this.simpleName = simpleName;
    }

    /**
     * 表名。
     */
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }

    /**
     * 所属模块包段，如 system。
     */
    public void setModuleName(final String moduleName) {
        this.moduleName = moduleName;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof GenEntityRef)) return false;
        final GenEntityRef other = (GenEntityRef) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$className = this.getClassName();
        final java.lang.Object other$className = other.getClassName();
        if (this$className == null ? other$className != null : !this$className.equals(other$className)) return false;
        final java.lang.Object this$simpleName = this.getSimpleName();
        final java.lang.Object other$simpleName = other.getSimpleName();
        if (this$simpleName == null ? other$simpleName != null : !this$simpleName.equals(other$simpleName)) return false;
        final java.lang.Object this$tableName = this.getTableName();
        final java.lang.Object other$tableName = other.getTableName();
        if (this$tableName == null ? other$tableName != null : !this$tableName.equals(other$tableName)) return false;
        final java.lang.Object this$moduleName = this.getModuleName();
        final java.lang.Object other$moduleName = other.getModuleName();
        if (this$moduleName == null ? other$moduleName != null : !this$moduleName.equals(other$moduleName)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof GenEntityRef;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $className = this.getClassName();
        result = result * PRIME + ($className == null ? 43 : $className.hashCode());
        final java.lang.Object $simpleName = this.getSimpleName();
        result = result * PRIME + ($simpleName == null ? 43 : $simpleName.hashCode());
        final java.lang.Object $tableName = this.getTableName();
        result = result * PRIME + ($tableName == null ? 43 : $tableName.hashCode());
        final java.lang.Object $moduleName = this.getModuleName();
        result = result * PRIME + ($moduleName == null ? 43 : $moduleName.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "GenEntityRef(className=" + this.getClassName() + ", simpleName=" + this.getSimpleName() + ", tableName=" + this.getTableName() + ", moduleName=" + this.getModuleName() + ")";
    }

    /** 无参构造，供反序列化使用。 */
    public GenEntityRef() {
    }

    /**
     * Creates a new {@code GenEntityRef} instance.
     *
     * @param className 全限定类名。
     * @param simpleName 简单类名。
     * @param tableName 表名。
     * @param moduleName 所属模块包段，如 system。
     */
    public GenEntityRef(final String className, final String simpleName, final String tableName, final String moduleName) {
        this.className = className;
        this.simpleName = simpleName;
        this.tableName = tableName;
        this.moduleName = moduleName;
    }
}
