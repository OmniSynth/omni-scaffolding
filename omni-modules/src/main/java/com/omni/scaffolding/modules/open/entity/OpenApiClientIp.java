package com.omni.scaffolding.modules.open.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 开放 API 客户端 IP 白名单关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Getter
@Setter
@Entity
@Table(name = "open_api_client_ip")
@IdClass(OpenApiClientIp.Pk.class)
public class OpenApiClientIp {

    @Id
    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Id
    @Column(name = "ip_addr", nullable = false, length = 64)
    private String ipAddr;

    /**
     * 复合主键。
     */
    @Getter
    @Setter
    public static class Pk implements Serializable {
        private Long clientId;
        private String ipAddr;
    }
}
