-- Analytics: app/env/key, event & dim defs, rollup tables, menus, open endpoint

CREATE TABLE analytics_app (
    id              BIGINT       NOT NULL COMMENT '主键',
    code            VARCHAR(64)  NOT NULL COMMENT '应用编码',
    name            VARCHAR(128) NOT NULL COMMENT '应用名称',
    remark          VARCHAR(255) NULL COMMENT '备注',
    status          TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
    deleted         INT          NOT NULL DEFAULT 0 COMMENT '0正常 1删除',
    created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    version         BIGINT       NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_app_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='埋点应用';

CREATE TABLE analytics_app_env (
    id              BIGINT       NOT NULL COMMENT '主键',
    app_id          BIGINT       NOT NULL COMMENT '应用ID',
    env_code        VARCHAR(32)  NOT NULL COMMENT '环境编码 dev/staging/prod',
    name            VARCHAR(128) NOT NULL COMMENT '环境名称',
    remark          VARCHAR(255) NULL COMMENT '备注',
    status          TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
    deleted         INT          NOT NULL DEFAULT 0 COMMENT '0正常 1删除',
    created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    version         BIGINT       NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_app_env (app_id, env_code),
    KEY idx_analytics_app_env_app (app_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='埋点应用环境';

CREATE TABLE analytics_app_key (
    id              BIGINT       NOT NULL COMMENT '主键',
    env_id          BIGINT       NOT NULL COMMENT '环境ID',
    open_client_id  BIGINT       NOT NULL COMMENT '开放API客户端ID',
    remark          VARCHAR(255) NULL COMMENT '备注',
    status          TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
    deleted         INT          NOT NULL DEFAULT 0 COMMENT '0正常 1删除',
    created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    version         BIGINT       NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_app_key_client (open_client_id),
    KEY idx_analytics_app_key_env (env_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='环境与开放客户端绑定';

CREATE TABLE analytics_event_def (
    id              BIGINT       NOT NULL COMMENT '主键',
    env_id          BIGINT       NOT NULL COMMENT '环境ID',
    event_name      VARCHAR(128) NOT NULL COMMENT '事件名',
    display_name    VARCHAR(128) NOT NULL COMMENT '显示名',
    remark          VARCHAR(255) NULL COMMENT '备注',
    status          TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
    deleted         INT          NOT NULL DEFAULT 0 COMMENT '0正常 1删除',
    created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    version         BIGINT       NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_event_def (env_id, event_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='事件字典';

CREATE TABLE analytics_dim_def (
    id              BIGINT       NOT NULL COMMENT '主键',
    env_id          BIGINT       NOT NULL COMMENT '环境ID',
    dim_key         VARCHAR(64)  NOT NULL COMMENT '维度键',
    display_name    VARCHAR(128) NOT NULL COMMENT '显示名',
    remark          VARCHAR(255) NULL COMMENT '备注',
    status          TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
    deleted         INT          NOT NULL DEFAULT 0 COMMENT '0正常 1删除',
    created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    version         BIGINT       NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_dim_def (env_id, dim_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='受控维度字典';

CREATE TABLE analytics_rollup_hourly (
    id              BIGINT       NOT NULL COMMENT '主键',
    env_id          BIGINT       NOT NULL COMMENT '环境ID',
    event_name      VARCHAR(128) NOT NULL COMMENT '事件名',
    bucket_hour     DATETIME     NOT NULL COMMENT '小时桶',
    dim_key         VARCHAR(64)  NOT NULL COMMENT '维度键，_total_表示全量',
    dim_value       VARCHAR(256) NOT NULL COMMENT '维度值',
    pv              BIGINT       NOT NULL DEFAULT 0 COMMENT 'PV',
    uv_approx       BIGINT       NOT NULL DEFAULT 0 COMMENT '近似UV(HLL)',
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_rollup_hourly (env_id, event_name, bucket_hour, dim_key, dim_value),
    KEY idx_analytics_rollup_hourly_env_time (env_id, bucket_hour)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='埋点小时预聚合';

CREATE TABLE analytics_rollup_daily (
    id              BIGINT       NOT NULL COMMENT '主键',
    env_id          BIGINT       NOT NULL COMMENT '环境ID',
    event_name      VARCHAR(128) NOT NULL COMMENT '事件名',
    bucket_day      DATE         NOT NULL COMMENT '日桶',
    dim_key         VARCHAR(64)  NOT NULL COMMENT '维度键，_total_表示全量',
    dim_value       VARCHAR(256) NOT NULL COMMENT '维度值',
    pv              BIGINT       NOT NULL DEFAULT 0 COMMENT 'PV',
    uv_approx       BIGINT       NOT NULL DEFAULT 0 COMMENT '近似UV(HLL)',
    updated_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
    PRIMARY KEY (id),
    UNIQUE KEY uk_analytics_rollup_daily (env_id, event_name, bucket_day, dim_key, dim_value),
    KEY idx_analytics_rollup_daily_env_time (env_id, bucket_day)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='埋点日预聚合';

INSERT INTO open_api_endpoint (id, code, name, http_method, path_pattern, remark, status, deleted, created_at, updated_at, version)
VALUES (2, 'open.analytics.track', '埋点批量上报', 'POST', '/api/open/analytics/track', '第三方埋点接入', 1, 0, NOW(3), NOW(3), 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (600, 0, 'DIR', '数据统计', '/analytics', NULL, 'DataAnalysis', NULL, 5, 1, 1, 0, NOW(3), NOW(3), 0),
    (610, 600, 'MENU', '应用管理', 'app', 'analytics/app/index', 'Grid', 'analytics:app:list', 1, 1, 1, 0, NOW(3), NOW(3), 0),
    (611, 610, 'BUTTON', '应用查询', NULL, NULL, NULL, 'analytics:app:query', 1, 1, 1, 0, NOW(3), NOW(3), 0),
    (612, 610, 'BUTTON', '应用新增', NULL, NULL, NULL, 'analytics:app:add', 2, 1, 1, 0, NOW(3), NOW(3), 0),
    (613, 610, 'BUTTON', '应用修改', NULL, NULL, NULL, 'analytics:app:edit', 3, 1, 1, 0, NOW(3), NOW(3), 0),
    (614, 610, 'BUTTON', '应用删除', NULL, NULL, NULL, 'analytics:app:remove', 4, 1, 1, 0, NOW(3), NOW(3), 0),
    (620, 600, 'MENU', '数据报表', 'report', 'analytics/report/index', 'TrendCharts', 'analytics:report:list', 2, 1, 1, 0, NOW(3), NOW(3), 0),
    (621, 620, 'BUTTON', '报表查询', NULL, NULL, NULL, 'analytics:report:query', 1, 1, 1, 0, NOW(3), NOW(3), 0),
    (630, 600, 'MENU', '事件明细', 'event', 'analytics/event/index', 'List', 'analytics:event:list', 3, 1, 1, 0, NOW(3), NOW(3), 0),
    (631, 630, 'BUTTON', '事件查询', NULL, NULL, NULL, 'analytics:event:query', 1, 1, 1, 0, NOW(3), NOW(3), 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES
    (1, 600), (1, 610), (1, 611), (1, 612), (1, 613), (1, 614),
    (1, 620), (1, 621), (1, 630), (1, 631);
