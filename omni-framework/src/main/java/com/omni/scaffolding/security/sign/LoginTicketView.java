package com.omni.scaffolding.security.sign;

/**
 * 登录一次性 ticket 读模型。
 *
 * <p>{@code omni.security.sign.enabled=false} 时仅 {@code enabled=false}，前端可不带 ticket 头登录。
 */
public class LoginTicketView {
    /**
     * 是否启用登录 ticket。
     */
    private boolean enabled;
    /**
     * 服务端签发的一次性凭证；登录请求头 {@link LoginSignHeaders#TICKET} 回传。
     */
    private String ticket;
    /**
     * ticket 在 Redis 中的有效秒数。
     */
    private long expireSeconds;

    /**
     * ticket 功能关闭时的空响应。
     *
     * @return {@code enabled=false} 的视图
     */
    public static LoginTicketView disabled() {
        return new LoginTicketView(false, null, 0L);
    }

    /**
     * 是否启用登录 ticket。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 服务端签发的一次性凭证；登录请求头 {@link LoginSignHeaders#TICKET} 回传。
     */
    public String getTicket() {
        return this.ticket;
    }

    /**
     * ticket 在 Redis 中的有效秒数。
     */
    public long getExpireSeconds() {
        return this.expireSeconds;
    }

    /**
     * 是否启用登录 ticket。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 服务端签发的一次性凭证；登录请求头 {@link LoginSignHeaders#TICKET} 回传。
     */
    public void setTicket(final String ticket) {
        this.ticket = ticket;
    }

    /**
     * ticket 在 Redis 中的有效秒数。
     */
    public void setExpireSeconds(final long expireSeconds) {
        this.expireSeconds = expireSeconds;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof LoginTicketView)) return false;
        final LoginTicketView other = (LoginTicketView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        if (this.getExpireSeconds() != other.getExpireSeconds()) return false;
        final java.lang.Object this$ticket = this.getTicket();
        final java.lang.Object other$ticket = other.getTicket();
        if (this$ticket == null ? other$ticket != null : !this$ticket.equals(other$ticket)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof LoginTicketView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        final long $expireSeconds = this.getExpireSeconds();
        result = result * PRIME + (int) ($expireSeconds >>> 32 ^ $expireSeconds);
        final java.lang.Object $ticket = this.getTicket();
        result = result * PRIME + ($ticket == null ? 43 : $ticket.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "LoginTicketView(enabled=" + this.isEnabled() + ", ticket=" + this.getTicket() + ", expireSeconds=" + this.getExpireSeconds() + ")";
    }

    public LoginTicketView() {
    }

    /**
     * Creates a new {@code LoginTicketView} instance.
     *
     * @param enabled 是否启用登录 ticket。
     * @param ticket 服务端签发的一次性凭证；登录请求头 {@link LoginSignHeaders#TICKET} 回传。
     * @param expireSeconds ticket 在 Redis 中的有效秒数。
     */
    public LoginTicketView(final boolean enabled, final String ticket, final long expireSeconds) {
        this.enabled = enabled;
        this.ticket = ticket;
        this.expireSeconds = expireSeconds;
    }
}
