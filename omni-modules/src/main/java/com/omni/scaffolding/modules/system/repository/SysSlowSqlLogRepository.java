package com.omni.scaffolding.modules.system.repository;

import com.omni.scaffolding.modules.system.entity.SysSlowSqlLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 慢 SQL 日志写仓储。
 */
public interface SysSlowSqlLogRepository extends JpaRepository<SysSlowSqlLog, Long> {
}
