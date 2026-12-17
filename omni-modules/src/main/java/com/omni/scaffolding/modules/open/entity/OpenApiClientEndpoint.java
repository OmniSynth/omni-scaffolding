package com.omni.scaffolding.modules.open.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 * 开放 API 客户端-接口绑定表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Entity
@Table(name = "open_api_client_endpoint")
@IdClass(OpenApiClientEndpoint.Pk.class)
public class OpenApiClientEndpoint {
    /**
     * 客户端 ID。
     */
    @Id
    @Column(name = "client_id", nullable = false)
    private Long clientId;
    /**
     * 接口目录 ID。
     */
    @Id
    @Column(name = "endpoint_id", nullable = false)
    private Long endpointId;


    /**
     * 复合主键。
     */
    public static class Pk implements Serializable {
        /**
         * 客户端 ID。
         */
        private Long clientId;
        /**
         * 接口目录 ID。
         */
        private Long endpointId;

        public Long getClientId() {
            return this.clientId;
        }

        public Long getEndpointId() {
            return this.endpointId;
        }

        public void setClientId(final Long clientId) {
            this.clientId = clientId;
        }

        public void setEndpointId(final Long endpointId) {
            this.endpointId = endpointId;
        }
    }

    public Long getClientId() {
        return this.clientId;
    }

    public Long getEndpointId() {
        return this.endpointId;
    }

    public void setClientId(final Long clientId) {
        this.clientId = clientId;
    }

    public void setEndpointId(final Long endpointId) {
        this.endpointId = endpointId;
    }
}
