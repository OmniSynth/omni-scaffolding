package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 * 用户-角色关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Entity
@Table(name = "sys_user_role")
@IdClass(SysUserRole.Pk.class)
public class SysUserRole {
    /**
     * 用户 ID。
     */
    @Id
    @Column(name = "user_id", nullable = false)
    private Long userId;
    /**
     * 角色 ID。
     */
    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;


    /**
     * 复合主键。
     */
    public static class Pk implements Serializable {
        /**
         * 用户 ID。
         */
        private Long userId;
        /**
         * 角色 ID。
         */
        private Long roleId;

        public Long getUserId() {
            return this.userId;
        }

        public Long getRoleId() {
            return this.roleId;
        }

        public void setUserId(final Long userId) {
            this.userId = userId;
        }

        public void setRoleId(final Long roleId) {
            this.roleId = roleId;
        }
    }

    public Long getUserId() {
        return this.userId;
    }

    public Long getRoleId() {
        return this.roleId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public void setRoleId(final Long roleId) {
        this.roleId = roleId;
    }
}
