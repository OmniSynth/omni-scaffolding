-- H2 mirror: align analytics.deleted to INT (idempotent if already INT)

ALTER TABLE analytics_app ALTER COLUMN deleted INT NOT NULL DEFAULT 0;
ALTER TABLE analytics_app_env ALTER COLUMN deleted INT NOT NULL DEFAULT 0;
ALTER TABLE analytics_app_key ALTER COLUMN deleted INT NOT NULL DEFAULT 0;
ALTER TABLE analytics_event_def ALTER COLUMN deleted INT NOT NULL DEFAULT 0;
ALTER TABLE analytics_dim_def ALTER COLUMN deleted INT NOT NULL DEFAULT 0;
