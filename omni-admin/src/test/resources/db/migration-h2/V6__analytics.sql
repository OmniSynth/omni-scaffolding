-- H2 mirror: analytics app/env/key, event & dim defs, rollup tables, menus, open endpoint

CREATE TABLE analytics_app (
    id              BIGINT       NOT NULL PRIMARY KEY,
    code            VARCHAR(64)  NOT NULL,
    name            VARCHAR(128) NOT NULL,
    remark          VARCHAR(255),
    status          BOOLEAN      NOT NULL DEFAULT TRUE,
    deleted         INT          NOT NULL DEFAULT 0,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version         BIGINT       NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX uk_analytics_app_code ON analytics_app (code);

CREATE TABLE analytics_app_env (
    id              BIGINT       NOT NULL PRIMARY KEY,
    app_id          BIGINT       NOT NULL,
    env_code        VARCHAR(32)  NOT NULL,
    name            VARCHAR(128) NOT NULL,
    remark          VARCHAR(255),
    status          BOOLEAN      NOT NULL DEFAULT TRUE,
    deleted         INT          NOT NULL DEFAULT 0,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version         BIGINT       NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX uk_analytics_app_env ON analytics_app_env (app_id, env_code);

CREATE TABLE analytics_app_key (
    id              BIGINT       NOT NULL PRIMARY KEY,
    env_id          BIGINT       NOT NULL,
    open_client_id  BIGINT       NOT NULL,
    remark          VARCHAR(255),
    status          BOOLEAN      NOT NULL DEFAULT TRUE,
    deleted         INT          NOT NULL DEFAULT 0,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version         BIGINT       NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX uk_analytics_app_key_client ON analytics_app_key (open_client_id);
CREATE INDEX idx_analytics_app_key_env ON analytics_app_key (env_id);

CREATE TABLE analytics_event_def (
    id              BIGINT       NOT NULL PRIMARY KEY,
    env_id          BIGINT       NOT NULL,
    event_name      VARCHAR(128) NOT NULL,
    display_name    VARCHAR(128) NOT NULL,
    remark          VARCHAR(255),
    status          BOOLEAN      NOT NULL DEFAULT TRUE,
    deleted         INT          NOT NULL DEFAULT 0,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version         BIGINT       NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX uk_analytics_event_def ON analytics_event_def (env_id, event_name);

CREATE TABLE analytics_dim_def (
    id              BIGINT       NOT NULL PRIMARY KEY,
    env_id          BIGINT       NOT NULL,
    dim_key         VARCHAR(64)  NOT NULL,
    display_name    VARCHAR(128) NOT NULL,
    remark          VARCHAR(255),
    status          BOOLEAN      NOT NULL DEFAULT TRUE,
    deleted         INT          NOT NULL DEFAULT 0,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version         BIGINT       NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX uk_analytics_dim_def ON analytics_dim_def (env_id, dim_key);

CREATE TABLE analytics_rollup_hourly (
    id              BIGINT       NOT NULL PRIMARY KEY,
    env_id          BIGINT       NOT NULL,
    event_name      VARCHAR(128) NOT NULL,
    bucket_hour     TIMESTAMP    NOT NULL,
    dim_key         VARCHAR(64)  NOT NULL,
    dim_value       VARCHAR(256) NOT NULL,
    pv              BIGINT       NOT NULL DEFAULT 0,
    uv_approx       BIGINT       NOT NULL DEFAULT 0,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE UNIQUE INDEX uk_analytics_rollup_hourly ON analytics_rollup_hourly (env_id, event_name, bucket_hour, dim_key, dim_value);
CREATE INDEX idx_analytics_rollup_hourly_env_time ON analytics_rollup_hourly (env_id, bucket_hour);

CREATE TABLE analytics_rollup_daily (
    id              BIGINT       NOT NULL PRIMARY KEY,
    env_id          BIGINT       NOT NULL,
    event_name      VARCHAR(128) NOT NULL,
    bucket_day      DATE         NOT NULL,
    dim_key         VARCHAR(64)  NOT NULL,
    dim_value       VARCHAR(256) NOT NULL,
    pv              BIGINT       NOT NULL DEFAULT 0,
    uv_approx       BIGINT       NOT NULL DEFAULT 0,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE UNIQUE INDEX uk_analytics_rollup_daily ON analytics_rollup_daily (env_id, event_name, bucket_day, dim_key, dim_value);
CREATE INDEX idx_analytics_rollup_daily_env_time ON analytics_rollup_daily (env_id, bucket_day);

INSERT INTO open_api_endpoint (id, code, name, http_method, path_pattern, remark, status, deleted, created_at, updated_at, version)
VALUES (2, 'open.analytics.track', '埋点批量上报', 'POST', '/api/open/analytics/track', '第三方埋点接入', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (600, 0, 'DIR', '数据统计', '/analytics', NULL, 'DataAnalysis', NULL, 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (610, 600, 'MENU', '应用管理', 'app', 'analytics/app/index', 'Grid', 'analytics:app:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (611, 610, 'BUTTON', '应用查询', NULL, NULL, NULL, 'analytics:app:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (612, 610, 'BUTTON', '应用新增', NULL, NULL, NULL, 'analytics:app:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (613, 610, 'BUTTON', '应用修改', NULL, NULL, NULL, 'analytics:app:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (614, 610, 'BUTTON', '应用删除', NULL, NULL, NULL, 'analytics:app:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (620, 600, 'MENU', '数据报表', 'report', 'analytics/report/index', 'TrendCharts', 'analytics:report:list', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (621, 620, 'BUTTON', '报表查询', NULL, NULL, NULL, 'analytics:report:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (630, 600, 'MENU', '事件明细', 'event', 'analytics/event/index', 'List', 'analytics:event:list', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (631, 630, 'BUTTON', '事件查询', NULL, NULL, NULL, 'analytics:event:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES
    (1, 600), (1, 610), (1, 611), (1, 612), (1, 613), (1, 614),
    (1, 620), (1, 621), (1, 630), (1, 631);
