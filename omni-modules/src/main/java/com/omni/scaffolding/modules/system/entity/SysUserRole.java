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
 * 用户-角色关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Getter
@Setter
@Entity
@Table(name = "sys_user_role")
@IdClass(SysUserRole.Pk.class)
public class SysUserRole {

    @Id
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    /**
     * 复合主键。
     */
    @Getter
    @Setter
    public static class Pk implements Serializable {
        private Long userId;
        private Long roleId;
    }
}
