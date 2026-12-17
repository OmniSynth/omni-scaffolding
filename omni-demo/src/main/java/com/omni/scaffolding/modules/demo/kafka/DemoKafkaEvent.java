package com.omni.scaffolding.modules.demo.kafka;

import java.time.Instant;

/**
 * 演示用 Kafka 事件载荷。
 */
public class DemoKafkaEvent {
    /**
     * 事件类型，如 PRODUCT_CREATED。
     */
    private String type;
    /**
     * 业务内容（任意文本）。
     */
    private String message;
    /**
     * 发送时间。
     */
    private Instant sentAt;

    /**
     * 事件类型，如 PRODUCT_CREATED。
     */
    public String getType() {
        return this.type;
    }

    /**
     * 业务内容（任意文本）。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 发送时间。
     */
    public Instant getSentAt() {
        return this.sentAt;
    }

    /**
     * 事件类型，如 PRODUCT_CREATED。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 业务内容（任意文本）。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 发送时间。
     */
    public void setSentAt(final Instant sentAt) {
        this.sentAt = sentAt;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DemoKafkaEvent)) return false;
        final DemoKafkaEvent other = (DemoKafkaEvent) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        final java.lang.Object this$sentAt = this.getSentAt();
        final java.lang.Object other$sentAt = other.getSentAt();
        if (this$sentAt == null ? other$sentAt != null : !this$sentAt.equals(other$sentAt)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DemoKafkaEvent;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        final java.lang.Object $sentAt = this.getSentAt();
        result = result * PRIME + ($sentAt == null ? 43 : $sentAt.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DemoKafkaEvent(type=" + this.getType() + ", message=" + this.getMessage() + ", sentAt=" + this.getSentAt() + ")";
    }

    public DemoKafkaEvent() {
    }

    /**
     * Creates a new {@code DemoKafkaEvent} instance.
     *
     * @param type 事件类型，如 PRODUCT_CREATED。
     * @param message 业务内容（任意文本）。
     * @param sentAt 发送时间。
     */
    public DemoKafkaEvent(final String type, final String message, final Instant sentAt) {
        this.type = type;
        this.message = message;
        this.sentAt = sentAt;
    }
}
