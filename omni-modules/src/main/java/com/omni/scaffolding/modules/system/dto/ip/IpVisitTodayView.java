package com.omni.scaffolding.modules.system.dto.ip;

import java.util.ArrayList;
import java.util.List;

/**
 * 白名单接口「今日访问」汇总视图。
 *
 * <p>数据来自 Redis 计数（见 {@link com.omni.scaffolding.common.cache.RedisKeys}）。
 */
public class IpVisitTodayView {
    /**
     * 统计日期，格式 {@code yyyyMMdd}。
     */
    private String date;
    /**
     * 当日访问总次数。
     */
    private long total;
    /**
     * 按 IP 拆分的访问明细（次数降序）。
     */
    private List<IpVisitItemView> items = new ArrayList<>();

    /** 无参构造，供反序列化使用。 */
    public IpVisitTodayView() {
    }

    /**
     * 统计日期，格式 {@code yyyyMMdd}。
     */
    public String getDate() {
        return this.date;
    }

    /**
     * 当日访问总次数。
     */
    public long getTotal() {
        return this.total;
    }

    /**
     * 按 IP 拆分的访问明细（次数降序）。
     */
    public List<IpVisitItemView> getItems() {
        return this.items;
    }

    /**
     * 统计日期，格式 {@code yyyyMMdd}。
     */
    public void setDate(final String date) {
        this.date = date;
    }

    /**
     * 当日访问总次数。
     */
    public void setTotal(final long total) {
        this.total = total;
    }

    /**
     * 按 IP 拆分的访问明细（次数降序）。
     */
    public void setItems(final List<IpVisitItemView> items) {
        this.items = items;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof IpVisitTodayView)) return false;
        final IpVisitTodayView other = (IpVisitTodayView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getTotal() != other.getTotal()) return false;
        final java.lang.Object this$date = this.getDate();
        final java.lang.Object other$date = other.getDate();
        if (this$date == null ? other$date != null : !this$date.equals(other$date)) return false;
        final java.lang.Object this$items = this.getItems();
        final java.lang.Object other$items = other.getItems();
        if (this$items == null ? other$items != null : !this$items.equals(other$items)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof IpVisitTodayView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $total = this.getTotal();
        result = result * PRIME + (int) ($total >>> 32 ^ $total);
        final java.lang.Object $date = this.getDate();
        result = result * PRIME + ($date == null ? 43 : $date.hashCode());
        final java.lang.Object $items = this.getItems();
        result = result * PRIME + ($items == null ? 43 : $items.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "IpVisitTodayView(date=" + this.getDate() + ", total=" + this.getTotal() + ", items=" + this.getItems() + ")";
    }
}
