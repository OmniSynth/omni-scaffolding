package com.omni.scaffolding.security.datascope;

import java.util.ArrayList;
import java.util.List;

/**
 * MyBatis 数据范围参数：由 {@link DataScopeResolver} 根据当前登录用户组装。
 */
public class DataScopeQuery {
    /**
     * 范围类型编码：ALL / SELF / DEPT / DEPT_AND_CHILD
     */
    private String type;
    /**
     * 当前用户 ID（SELF）
     */
    private Long userId;
    /**
     * 当前部门 ID
     */
    private Long deptId;
    /**
     * 可见部门 ID 列表（DEPT / DEPT_AND_CHILD）
     */
    private List<Long> deptIds = new ArrayList<>();

    /**
     * 构造「全部数据」范围，MyBatis 侧不加部门 / 用户过滤。
     *
     * @return 类型为 {@link DataScopeType#ALL} 的查询参数
     */
    public static DataScopeQuery all() {
        return new DataScopeQuery(DataScopeType.ALL.name(), null, null, List.of());
    }

    /**
     * 是否为全部数据范围。
     *
     * @return {@code true} 时 type 为 {@link DataScopeType#ALL}
     */
    public boolean isAll() {
        return DataScopeType.ALL.name().equals(type);
    }

    /**
     * 范围类型编码：ALL / SELF / DEPT / DEPT_AND_CHILD
     */
    public String getType() {
        return this.type;
    }

    /**
     * 当前用户 ID（SELF）
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * 当前部门 ID
     */
    public Long getDeptId() {
        return this.deptId;
    }

    /**
     * 可见部门 ID 列表（DEPT / DEPT_AND_CHILD）
     */
    public List<Long> getDeptIds() {
        return this.deptIds;
    }

    /**
     * 范围类型编码：ALL / SELF / DEPT / DEPT_AND_CHILD
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 当前用户 ID（SELF）
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * 当前部门 ID
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * 可见部门 ID 列表（DEPT / DEPT_AND_CHILD）
     */
    public void setDeptIds(final List<Long> deptIds) {
        this.deptIds = deptIds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DataScopeQuery)) return false;
        final DataScopeQuery other = (DataScopeQuery) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$userId = this.getUserId();
        final java.lang.Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final java.lang.Object this$deptId = this.getDeptId();
        final java.lang.Object other$deptId = other.getDeptId();
        if (this$deptId == null ? other$deptId != null : !this$deptId.equals(other$deptId)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$deptIds = this.getDeptIds();
        final java.lang.Object other$deptIds = other.getDeptIds();
        if (this$deptIds == null ? other$deptIds != null : !this$deptIds.equals(other$deptIds)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DataScopeQuery;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final java.lang.Object $deptId = this.getDeptId();
        result = result * PRIME + ($deptId == null ? 43 : $deptId.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $deptIds = this.getDeptIds();
        result = result * PRIME + ($deptIds == null ? 43 : $deptIds.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DataScopeQuery(type=" + this.getType() + ", userId=" + this.getUserId() + ", deptId=" + this.getDeptId() + ", deptIds=" + this.getDeptIds() + ")";
    }

    public DataScopeQuery() {
    }

    /**
     * Creates a new {@code DataScopeQuery} instance.
     *
     * @param type 范围类型编码：ALL / SELF / DEPT / DEPT_AND_CHILD
     * @param userId 当前用户 ID（SELF）
     * @param deptId 当前部门 ID
     * @param deptIds 可见部门 ID 列表（DEPT / DEPT_AND_CHILD）
     */
    public DataScopeQuery(final String type, final Long userId, final Long deptId, final List<Long> deptIds) {
        this.type = type;
        this.userId = userId;
        this.deptId = deptId;
        this.deptIds = deptIds;
    }
}
