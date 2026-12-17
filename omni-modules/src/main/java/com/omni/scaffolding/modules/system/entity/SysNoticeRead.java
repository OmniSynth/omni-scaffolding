package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 公告已读记录。
 */
@Entity
@Table(name = "sys_notice_read")
public class SysNoticeRead {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 公告主键。
     */
    @Column(name = "notice_id", nullable = false)
    private Long noticeId;
    /**
     * 用户主键。
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    /**
     * 已读时间。
     */
    @Column(name = "read_time", nullable = false)
    private Instant readTime;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 公告主键。
     */
    public Long getNoticeId() {
        return this.noticeId;
    }

    /**
     * 用户主键。
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * 已读时间。
     */
    public Instant getReadTime() {
        return this.readTime;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 公告主键。
     */
    public void setNoticeId(final Long noticeId) {
        this.noticeId = noticeId;
    }

    /**
     * 用户主键。
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * 已读时间。
     */
    public void setReadTime(final Instant readTime) {
        this.readTime = readTime;
    }
}
