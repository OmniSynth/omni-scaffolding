package com.omni.scaffolding.common.notify;

/**
 * 跨通道通知消息（纯 DTO，无 Spring 依赖）。
 */
public class NotifyMessage {
    /**
     * 事件名，如 {@link NotifyEvents#NOTICE_PUBLISHED}。
     */
    private String event;
    /**
     * 标题。
     */
    private String title;
    /**
     * 正文。
     */
    private String content;
    /**
     * 业务类型，如公告 type：ANNOUNCE / NOTICE。
     */
    private String bizType;
    /**
     * 业务主键（如公告 id）。
     */
    private Long bizId;
    /**
     * 可选扩展 JSON / 备注。
     */
    private String extra;

    /**
     * 工厂：构造不含 {@code extra} 的通知消息。
     *
     * @param event   事件名
     * @param title   标题
     * @param content 正文
     * @param bizType 业务类型
     * @param bizId   业务主键
     * @return 新消息实例
     */
    public static NotifyMessage of(String event, String title, String content, String bizType, Long bizId) {
        NotifyMessage message = new NotifyMessage();
        message.setEvent(event);
        message.setTitle(title);
        message.setContent(content);
        message.setBizType(bizType);
        message.setBizId(bizId);
        return message;
    }

    public NotifyMessage() {
    }

    /**
     * 事件名，如 {@link NotifyEvents#NOTICE_PUBLISHED}。
     */
    public String getEvent() {
        return this.event;
    }

    /**
     * 标题。
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * 正文。
     */
    public String getContent() {
        return this.content;
    }

    /**
     * 业务类型，如公告 type：ANNOUNCE / NOTICE。
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * 业务主键（如公告 id）。
     */
    public Long getBizId() {
        return this.bizId;
    }

    /**
     * 可选扩展 JSON / 备注。
     */
    public String getExtra() {
        return this.extra;
    }

    /**
     * 事件名，如 {@link NotifyEvents#NOTICE_PUBLISHED}。
     */
    public void setEvent(final String event) {
        this.event = event;
    }

    /**
     * 标题。
     */
    public void setTitle(final String title) {
        this.title = title;
    }

    /**
     * 正文。
     */
    public void setContent(final String content) {
        this.content = content;
    }

    /**
     * 业务类型，如公告 type：ANNOUNCE / NOTICE。
     */
    public void setBizType(final String bizType) {
        this.bizType = bizType;
    }

    /**
     * 业务主键（如公告 id）。
     */
    public void setBizId(final Long bizId) {
        this.bizId = bizId;
    }

    /**
     * 可选扩展 JSON / 备注。
     */
    public void setExtra(final String extra) {
        this.extra = extra;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof NotifyMessage)) return false;
        final NotifyMessage other = (NotifyMessage) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$bizId = this.getBizId();
        final java.lang.Object other$bizId = other.getBizId();
        if (this$bizId == null ? other$bizId != null : !this$bizId.equals(other$bizId)) return false;
        final java.lang.Object this$event = this.getEvent();
        final java.lang.Object other$event = other.getEvent();
        if (this$event == null ? other$event != null : !this$event.equals(other$event)) return false;
        final java.lang.Object this$title = this.getTitle();
        final java.lang.Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        final java.lang.Object this$content = this.getContent();
        final java.lang.Object other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) return false;
        final java.lang.Object this$bizType = this.getBizType();
        final java.lang.Object other$bizType = other.getBizType();
        if (this$bizType == null ? other$bizType != null : !this$bizType.equals(other$bizType)) return false;
        final java.lang.Object this$extra = this.getExtra();
        final java.lang.Object other$extra = other.getExtra();
        if (this$extra == null ? other$extra != null : !this$extra.equals(other$extra)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof NotifyMessage;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $bizId = this.getBizId();
        result = result * PRIME + ($bizId == null ? 43 : $bizId.hashCode());
        final java.lang.Object $event = this.getEvent();
        result = result * PRIME + ($event == null ? 43 : $event.hashCode());
        final java.lang.Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final java.lang.Object $content = this.getContent();
        result = result * PRIME + ($content == null ? 43 : $content.hashCode());
        final java.lang.Object $bizType = this.getBizType();
        result = result * PRIME + ($bizType == null ? 43 : $bizType.hashCode());
        final java.lang.Object $extra = this.getExtra();
        result = result * PRIME + ($extra == null ? 43 : $extra.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "NotifyMessage(event=" + this.getEvent() + ", title=" + this.getTitle() + ", content=" + this.getContent() + ", bizType=" + this.getBizType() + ", bizId=" + this.getBizId() + ", extra=" + this.getExtra() + ")";
    }
}
