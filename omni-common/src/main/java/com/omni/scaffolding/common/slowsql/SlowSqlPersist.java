package com.omni.scaffolding.common.slowsql;

/**
 * 慢 SQL 持久化 SPI。
 *
 * <p>由 framework 的 Druid Filter 在超阈值时调用；业务模块提供实现写入库表。
 * 实现应尽快返回（建议异步），且自行吞掉持久化异常，避免影响原 SQL。
 */
public interface SlowSqlPersist {

    /**
     * 记录一条慢 SQL。
     *
     * @param record 采集快照
     */
    void record(SlowSqlRecord record);
}
