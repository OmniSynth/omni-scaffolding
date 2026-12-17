package com.omni.scaffolding.modules.open.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 * 开放 API 客户端 IP 白名单关联表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Entity
@Table(name = "open_api_client_ip")
@IdClass(OpenApiClientIp.Pk.class)
public class OpenApiClientIp {
    /**
     * 客户端 ID。
     */
    @Id
    @Column(name = "client_id", nullable = false)
    private Long clientId;
    /**
     * 白名单 IP（支持单 IP 或网段字符串，具体规则由业务校验）。
     */
    @Id
    @Column(name = "ip_addr", nullable = false, length = 64)
    private String ipAddr;


    /**
     * 复合主键。
     */
    public static class Pk implements Serializable {
        /**
         * 客户端 ID。
         */
        private Long clientId;
        /**
         * 白名单 IP。
         */
        private String ipAddr;

        public Long getClientId() {
            return this.clientId;
        }

        public String getIpAddr() {
            return this.ipAddr;
        }

        public void setClientId(final Long clientId) {
            this.clientId = clientId;
        }

        public void setIpAddr(final String ipAddr) {
            this.ipAddr = ipAddr;
        }
    }

    public Long getClientId() {
        return this.clientId;
    }

    public String getIpAddr() {
        return this.ipAddr;
    }

    public void setClientId(final Long clientId) {
        this.clientId = clientId;
    }

    public void setIpAddr(final String ipAddr) {
        this.ipAddr = ipAddr;
    }
}
