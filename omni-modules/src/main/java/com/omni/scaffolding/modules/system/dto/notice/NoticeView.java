package com.omni.scaffolding.modules.system.dto.notice;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;

/**
 * 通知公告读模型。
 */
public class NoticeView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * 标题。
     */
    private String title;
    /**
     * 正文内容。
     */
    private String content;
    /**
     * 类型：NOTICE / ANNOUNCE。
     */
    private String type;
    /**
     * 是否启用。
     */
    private Boolean status;
    /**
     * 发布人用户主键。
     */
    private Long publisherId;
    /**
     * 发布人姓名。
     */
    private String publisherName;
    /**
     * 发布时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Instant publishTime;
    /**
     * 收件箱场景：当前用户是否已读。
     */
    private Boolean readFlag;

    /** 无参构造，供反序列化使用。 */
    public NoticeView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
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
     * 发布人用户主键。
     */
    public Long getPublisherId() {
        return this.publisherId;
    }

    /**
     * 发布人姓名。
     */
    public String getPublisherName() {
        return this.publisherName;
    }

    /**
     * 发布时间。
     */
    public Instant getPublishTime() {
        return this.publishTime;
    }

    /**
     * 收件箱场景：当前用户是否已读。
     */
    public Boolean getReadFlag() {
        return this.readFlag;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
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

    /**
     * 发布人用户主键。
     */
    public void setPublisherId(final Long publisherId) {
        this.publisherId = publisherId;
    }

    /**
     * 发布人姓名。
     */
    public void setPublisherName(final String publisherName) {
        this.publisherName = publisherName;
    }

    /**
     * 发布时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    public void setPublishTime(final Instant publishTime) {
        this.publishTime = publishTime;
    }

    /**
     * 收件箱场景：当前用户是否已读。
     */
    public void setReadFlag(final Boolean readFlag) {
        this.readFlag = readFlag;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof NoticeView)) return false;
        final NoticeView other = (NoticeView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$publisherId = this.getPublisherId();
        final java.lang.Object other$publisherId = other.getPublisherId();
        if (this$publisherId == null ? other$publisherId != null : !this$publisherId.equals(other$publisherId)) return false;
        final java.lang.Object this$readFlag = this.getReadFlag();
        final java.lang.Object other$readFlag = other.getReadFlag();
        if (this$readFlag == null ? other$readFlag != null : !this$readFlag.equals(other$readFlag)) return false;
        final java.lang.Object this$title = this.getTitle();
        final java.lang.Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        final java.lang.Object this$content = this.getContent();
        final java.lang.Object other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) return false;
        final java.lang.Object this$type = this.getType();
        final java.lang.Object other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
        final java.lang.Object this$publisherName = this.getPublisherName();
        final java.lang.Object other$publisherName = other.getPublisherName();
        if (this$publisherName == null ? other$publisherName != null : !this$publisherName.equals(other$publisherName)) return false;
        final java.lang.Object this$publishTime = this.getPublishTime();
        final java.lang.Object other$publishTime = other.getPublishTime();
        if (this$publishTime == null ? other$publishTime != null : !this$publishTime.equals(other$publishTime)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof NoticeView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $publisherId = this.getPublisherId();
        result = result * PRIME + ($publisherId == null ? 43 : $publisherId.hashCode());
        final java.lang.Object $readFlag = this.getReadFlag();
        result = result * PRIME + ($readFlag == null ? 43 : $readFlag.hashCode());
        final java.lang.Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final java.lang.Object $content = this.getContent();
        result = result * PRIME + ($content == null ? 43 : $content.hashCode());
        final java.lang.Object $type = this.getType();
        result = result * PRIME + ($type == null ? 43 : $type.hashCode());
        final java.lang.Object $publisherName = this.getPublisherName();
        result = result * PRIME + ($publisherName == null ? 43 : $publisherName.hashCode());
        final java.lang.Object $publishTime = this.getPublishTime();
        result = result * PRIME + ($publishTime == null ? 43 : $publishTime.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "NoticeView(id=" + this.getId() + ", title=" + this.getTitle() + ", content=" + this.getContent() + ", type=" + this.getType() + ", status=" + this.getStatus() + ", publisherId=" + this.getPublisherId() + ", publisherName=" + this.getPublisherName() + ", publishTime=" + this.getPublishTime() + ", readFlag=" + this.getReadFlag() + ")";
    }
}
