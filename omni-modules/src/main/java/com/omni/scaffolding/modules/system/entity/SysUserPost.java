package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 * 用户-岗位关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Entity
@Table(name = "sys_user_post")
@IdClass(SysUserPost.Pk.class)
public class SysUserPost {
    /**
     * 用户 ID。
     */
    @Id
    @Column(name = "user_id", nullable = false)
    private Long userId;
    /**
     * 岗位 ID。
     */
    @Id
    @Column(name = "post_id", nullable = false)
    private Long postId;


    /**
     * 复合主键。
     */
    public static class Pk implements Serializable {
        /**
         * 用户 ID。
         */
        private Long userId;
        /**
         * 岗位 ID。
         */
        private Long postId;

        public Long getUserId() {
            return this.userId;
        }

        public Long getPostId() {
            return this.postId;
        }

        public void setUserId(final Long userId) {
            this.userId = userId;
        }

        public void setPostId(final Long postId) {
            this.postId = postId;
        }
    }

    public Long getUserId() {
        return this.userId;
    }

    public Long getPostId() {
        return this.postId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public void setPostId(final Long postId) {
        this.postId = postId;
    }
}
