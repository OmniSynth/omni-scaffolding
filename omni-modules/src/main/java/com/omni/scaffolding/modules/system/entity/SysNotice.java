package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 通知公告实体（JPA 写模型）。
 */
@Entity
@Table(name = "sys_notice")
public class SysNotice extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 标题。
     */
    @Column(nullable = false, length = 200)
    private String title;
    /**
     * 正文内容。
     */
    @Column(nullable = false, length = 4000)
    private String content;
    /**
     * 类型：NOTICE / ANNOUNCE。
     */
    @Column(nullable = false, length = 16)
    private String type = "NOTICE";
    /**
     * 是否启用（停用后用户端不可见）。
     */
    @Column(nullable = false)
    private Boolean status = true;
    /**
     * 发布人用户主键。
     */
    @Column(name = "publisher_id")
    private Long publisherId;
    /**
     * 发布时间。
     */
    @Column(name = "publish_time")
    private Instant publishTime;
    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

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
     * 是否启用（停用后用户端不可见）。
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
     * 发布时间。
     */
    public Instant getPublishTime() {
        return this.publishTime;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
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
     * 是否启用（停用后用户端不可见）。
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
     * 发布时间。
     */
    public void setPublishTime(final Instant publishTime) {
        this.publishTime = publishTime;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
