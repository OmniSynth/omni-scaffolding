package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 * 角色-菜单关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Entity
@Table(name = "sys_role_menu")
@IdClass(SysRoleMenu.Pk.class)
public class SysRoleMenu {
    /**
     * 角色 ID。
     */
    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;
    /**
     * 菜单 ID。
     */
    @Id
    @Column(name = "menu_id", nullable = false)
    private Long menuId;


    /**
     * 复合主键。
     */
    public static class Pk implements Serializable {
        /**
         * 角色 ID。
         */
        private Long roleId;
        /**
         * 菜单 ID。
         */
        private Long menuId;

        public Long getRoleId() {
            return this.roleId;
        }

        public Long getMenuId() {
            return this.menuId;
        }

        public void setRoleId(final Long roleId) {
            this.roleId = roleId;
        }

        public void setMenuId(final Long menuId) {
            this.menuId = menuId;
        }
    }

    public Long getRoleId() {
        return this.roleId;
    }

    public Long getMenuId() {
        return this.menuId;
    }

    public void setRoleId(final Long roleId) {
        this.roleId = roleId;
    }

    public void setMenuId(final Long menuId) {
        this.menuId = menuId;
    }
}
