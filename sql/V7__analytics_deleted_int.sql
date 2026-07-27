-- Align analytics.deleted with other tables / JPA Integer (INT, not TINYINT)

ALTER TABLE analytics_app
    MODIFY COLUMN deleted INT NOT NULL DEFAULT 0 COMMENT '0正常 1删除';

ALTER TABLE analytics_app_env
    MODIFY COLUMN deleted INT NOT NULL DEFAULT 0 COMMENT '0正常 1删除';

ALTER TABLE analytics_app_key
    MODIFY COLUMN deleted INT NOT NULL DEFAULT 0 COMMENT '0正常 1删除';

ALTER TABLE analytics_event_def
    MODIFY COLUMN deleted INT NOT NULL DEFAULT 0 COMMENT '0正常 1删除';

ALTER TABLE analytics_dim_def
    MODIFY COLUMN deleted INT NOT NULL DEFAULT 0 COMMENT '0正常 1删除';
