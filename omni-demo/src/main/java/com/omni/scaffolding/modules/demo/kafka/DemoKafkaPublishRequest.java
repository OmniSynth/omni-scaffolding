package com.omni.scaffolding.modules.demo.kafka;

import jakarta.validation.constraints.NotBlank;

/**
 * 演示消息发送请求。
 */
public class DemoKafkaPublishRequest {
    /**
     * 消息 Key，可选；相同 Key 进入同一分区。
     */
    private String key;
    /**
     * 事件类型。
     */
    @NotBlank
    private String type;
    /**
     * 事件内容。
     */
    @NotBlank
    private String message;

    public DemoKafkaPublishRequest() {
    }

    /**
     * 消息 Key，可选；相同 Key 进入同一分区。
     */
    public String getKey() {
        return this.key;
    }

    /**
     * 事件类型。
     */
    public String getType() {
        return this.type;
    }

    /**
     * 事件内容。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 消息 Key，可选；相同 Key 进入同一分区。
     */
    public void setKey(final String key) {
        this.key = key;
    }

    /**
     * 事件类型。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 事件内容。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof DemoKafkaPublishRequest)) return false;
        final DemoKafkaPublishRequest other = (DemoKafkaPublishRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$key = this.getKey();
        final java.lang.Object other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof DemoKafkaPublishRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $key = this.getKey();
        result = result * PRIME + ($key == null ? 43 : $key.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "DemoKafkaPublishRequest(key=" + this.getKey() + ", type=" + this.getType() + ", message=" + this.getMessage() + ")";
    }
}
