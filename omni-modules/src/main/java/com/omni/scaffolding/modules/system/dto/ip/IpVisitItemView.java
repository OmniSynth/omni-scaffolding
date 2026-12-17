package com.omni.scaffolding.modules.system.dto.ip;

/**
 * 单个 IP 的今日访问次数。
 */
public class IpVisitItemView {
    /**
     * 客户端 IP。
     */
    private String ip;
    /**
     * 当日访问次数。
     */
    private long count;

    /**
     * 客户端 IP。
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * 当日访问次数。
     */
    public long getCount() {
        return this.count;
    }

    /**
     * 客户端 IP。
     */
    public void setIp(final String ip) {
        this.ip = ip;
    }

    /**
     * 当日访问次数。
     */
    public void setCount(final long count) {
        this.count = count;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof IpVisitItemView)) return false;
        final IpVisitItemView other = (IpVisitItemView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getCount() != other.getCount()) return false;
        final java.lang.Object this$ip = this.getIp();
        final java.lang.Object other$ip = other.getIp();
        if (this$ip == null ? other$ip != null : !this$ip.equals(other$ip)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof IpVisitItemView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $count = this.getCount();
        result = result * PRIME + (int) ($count >>> 32 ^ $count);
        final java.lang.Object $ip = this.getIp();
        result = result * PRIME + ($ip == null ? 43 : $ip.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "IpVisitItemView(ip=" + this.getIp() + ", count=" + this.getCount() + ")";
    }

    /** 无参构造，供反序列化使用。 */
    public IpVisitItemView() {
    }

    /**
     * Creates a new {@code IpVisitItemView} instance.
     *
     * @param ip 客户端 IP。
     * @param count 当日访问次数。
     */
    public IpVisitItemView(final String ip, final long count) {
        this.ip = ip;
        this.count = count;
    }
}
