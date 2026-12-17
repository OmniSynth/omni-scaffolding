package com.omni.scaffolding.modules.system.slowsql;

import com.omni.scaffolding.common.slowsql.SlowSqlPersist;
import com.omni.scaffolding.common.slowsql.SlowSqlRecord;
import com.omni.scaffolding.modules.system.service.SlowSqlLogService;
import org.springframework.stereotype.Component;

/**
 * {@link SlowSqlPersist} 适配：转发到 {@link SlowSqlLogService#saveAsync}，保证 @Async 经代理生效。
 */
@Component
public class SlowSqlPersistAdapter implements SlowSqlPersist {
    private final SlowSqlLogService slowSqlLogService;

    /**
     * {@inheritDoc}
     */
    @Override
    public void record(SlowSqlRecord record) {
        if (record == null || record.sqlText() == null || record.sqlText().isBlank()) {
            return;
        }
        slowSqlLogService.saveAsync(record);
    }

    public SlowSqlPersistAdapter(final SlowSqlLogService slowSqlLogService) {
        this.slowSqlLogService = slowSqlLogService;
    }
}
