package com.omni.scaffolding.modules.system.dto.notice;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 创建 / 修改通知公告请求。
 */
public class NoticeSaveRequest {
    /**
     * 标题。
     */
    @NotBlank(message = "标题不能为空")
    @Size(max = 200, message = "标题长度不能超过 200")
    private String title;
    /**
     * 正文内容。
     */
    @NotBlank(message = "内容不能为空")
    @Size(max = 4000, message = "内容长度不能超过 4000")
    private String content;
    /**
     * 类型：NOTICE / ANNOUNCE。
     */
    @NotBlank(message = "类型不能为空")
    @Pattern(regexp = "NOTICE|ANNOUNCE", message = "类型只能为 NOTICE 或 ANNOUNCE")
    private String type = "NOTICE";
    /**
     * 是否启用。
     */
    @NotNull(message = "状态不能为空")
    private Boolean status = true;

    /** 无参构造，供反序列化使用。 */
    public NoticeSaveRequest() {
    }

    /**
     * 标题。
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * 正文内容。
     */
    public String getContent() {
        return this.content;
    }

    /**
     * 类型：NOTICE / ANNOUNCE。
     */
    public String getType() {
        return this.type;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 标题。
     */
    public void setTitle(final String title) {
        this.title = title;
    }

    /**
     * 正文内容。
     */
    public void setContent(final String content) {
        this.content = content;
    }

    /**
     * 类型：NOTICE / ANNOUNCE。
     */
    public void setType(final String type) {
        this.type = type;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof NoticeSaveRequest)) return false;
        final NoticeSaveRequest other = (NoticeSaveRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$title = this.getTitle();
        final java.lang.Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        final java.lang.Object this$content = this.getContent();
        final java.lang.Object other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof NoticeSaveRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final java.lang.Object $content = this.getContent();
        result = result * PRIME + ($content == null ? 43 : $content.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "NoticeSaveRequest(title=" + this.getTitle() + ", content=" + this.getContent() + ", type=" + this.getType() + ", status=" + this.getStatus() + ")";
    }
}
