package com.omni.scaffolding.common.api;

import java.util.List;

/**
 * 统一分页结果结构，供列表接口复用。
 */
public class PageResult<T> {
    /**
     * 当前页码（从 1 开始）。
     */
    private long page;
    /**
     * 每页大小。
     */
    private long size;
    /**
     * 总记录数。
     */
    private long total;
    /**
     * 当前页数据。
     */
    private List<T> records;

    /**
     * 构造分页结果。
     *
     * @param page    当前页码（从 1 开始）
     * @param size    每页大小
     * @param total   总记录数
     * @param records 当前页数据
     * @param <T>     元素类型
     * @return 分页结果
     */
    public static <T> PageResult<T> of(long page, long size, long total, List<T> records) {
        return new PageResult<>(page, size, total, records);
    }

    /**
     * 当前页码（从 1 开始）。
     */
    public long getPage() {
        return this.page;
    }

    /**
     * 每页大小。
     */
    public long getSize() {
        return this.size;
    }

    /**
     * 总记录数。
     */
    public long getTotal() {
        return this.total;
    }

    /**
     * 当前页数据。
     */
    public List<T> getRecords() {
        return this.records;
    }

    /**
     * 当前页码（从 1 开始）。
     */
    public void setPage(final long page) {
        this.page = page;
    }

    /**
     * 每页大小。
     */
    public void setSize(final long size) {
        this.size = size;
    }

    /**
     * 总记录数。
     */
    public void setTotal(final long total) {
        this.total = total;
    }

    /**
     * 当前页数据。
     */
    public void setRecords(final List<T> records) {
        this.records = records;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof PageResult)) return false;
        final PageResult<?> other = (PageResult<?>) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getPage() != other.getPage()) return false;
        if (this.getSize() != other.getSize()) return false;
        if (this.getTotal() != other.getTotal()) return false;
        final java.lang.Object this$records = this.getRecords();
        final java.lang.Object other$records = other.getRecords();
        if (this$records == null ? other$records != null : !this$records.equals(other$records)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof PageResult;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $page = this.getPage();
        result = result * PRIME + (int) ($page >>> 32 ^ $page);
        final long $size = this.getSize();
        result = result * PRIME + (int) ($size >>> 32 ^ $size);
        final long $total = this.getTotal();
        result = result * PRIME + (int) ($total >>> 32 ^ $total);
        final java.lang.Object $records = this.getRecords();
        result = result * PRIME + ($records == null ? 43 : $records.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "PageResult(page=" + this.getPage() + ", size=" + this.getSize() + ", total=" + this.getTotal() + ", records=" + this.getRecords() + ")";
    }

    public PageResult() {
    }

    /**
     * Creates a new {@code PageResult} instance.
     *
     * @param page 当前页码（从 1 开始）。
     * @param size 每页大小。
     * @param total 总记录数。
     * @param records 当前页数据。
     */
    public PageResult(final long page, final long size, final long total, final List<T> records) {
        this.page = page;
        this.size = size;
        this.total = total;
        this.records = records;
    }
}
