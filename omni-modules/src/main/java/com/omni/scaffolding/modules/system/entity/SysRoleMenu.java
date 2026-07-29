package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 角色-菜单关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Getter
@Setter
@Entity
@Table(name = "sys_role_menu")
@IdClass(SysRoleMenu.Pk.class)
public class SysRoleMenu {

    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Id
    @Column(name = "menu_id", nullable = false)
    private Long menuId;

    /**
     * 复合主键。
     */
    @Getter
    @Setter
    public static class Pk implements Serializable {
        private Long roleId;
        private Long menuId;
    }
}
