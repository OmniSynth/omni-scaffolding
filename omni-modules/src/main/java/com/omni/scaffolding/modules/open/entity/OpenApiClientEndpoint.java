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
 * 开放 API 客户端-接口绑定表（仅供 JPA ddl-auto 建表；写路径仍走 MyBatis）。
 */
@Getter
@Setter
@Entity
@Table(name = "open_api_client_endpoint")
@IdClass(OpenApiClientEndpoint.Pk.class)
public class OpenApiClientEndpoint {

    @Id
    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Id
    @Column(name = "endpoint_id", nullable = false)
    private Long endpointId;

    /**
     * 复合主键。
     */
    @Getter
    @Setter
    public static class Pk implements Serializable {
        private Long clientId;
        private Long endpointId;
    }
}
