package com.omni.scaffolding.modules.system.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.slowsql.SlowSqlRecord;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.modules.system.dto.log.SlowSqlLogView;
import com.omni.scaffolding.modules.system.entity.SysSlowSqlLog;
import com.omni.scaffolding.modules.system.mapper.SysSlowSqlLogQueryMapper;
import com.omni.scaffolding.modules.system.repository.SysSlowSqlLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * 慢 SQL 日志服务：异步入库 + 管理端查询删除。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SlowSqlLogService {

    private final SysSlowSqlLogRepository slowSqlLogRepository;
    private final SysSlowSqlLogQueryMapper slowSqlLogQueryMapper;

    /**
     * 虚拟线程异步写入（独立事务）。
     *
     * @param record 采集快照
     */
    @Async("virtualThreadExecutor")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveAsync(SlowSqlRecord record) {
        try {
            SysSlowSqlLog row = new SysSlowSqlLog();
            row.setId(IdGenerator.nextId());
            row.setSqlText(record.sqlText());
            row.setCostMs(record.costMs());
            row.setDatasource(record.datasource());
            row.setTraceId(record.traceId());
            row.setRequestUri(truncate(record.requestUri(), 255));
            row.setUsername(truncate(record.username(), 64));
            row.setCreatedAt(Instant.now());
            slowSqlLogRepository.save(row);
        } catch (Exception ex) {
            log.warn("failed to persist slow sql log: {}", ex.getMessage());
        }
    }

    /**
     * 条件分页查询。
     */
    @Transactional(readOnly = true)
    public PageResult<SlowSqlLogView> search(String keyword, Long minCostMs, String datasource, Long page, Long size) {
        PageQuery pq = PageQuery.of(page, size);
        String kw = blankToNull(keyword);
        String ds = blankToNull(datasource);
        long total = slowSqlLogQueryMapper.count(kw, minCostMs, ds);
        if (total == 0) {
            return pq.toResult(0, List.of());
        }
        return pq.toResult(total, slowSqlLogQueryMapper.search(kw, minCostMs, ds, pq.getSize(), pq.getOffset()));
    }

    /**
     * 详情。
     */
    @Transactional(readOnly = true)
    public SlowSqlLogView detail(Long id) {
        SlowSqlLogView view = slowSqlLogQueryMapper.findById(id);
        if (view == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "慢 SQL 日志不存在");
        }
        return view;
    }

    /**
     * 删除一条。
     */
    @Transactional
    public void remove(Long id) {
        int n = slowSqlLogQueryMapper.deleteById(id);
        if (n == 0) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "慢 SQL 日志不存在");
        }
    }

    /**
     * 批量删除。
     */
    @Transactional
    public void removeBatch(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "请选择要删除的记录");
        }
        slowSqlLogQueryMapper.deleteByIds(ids);
    }

    private static String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private static String truncate(String value, int max) {
        if (value == null) {
            return null;
        }
        return value.length() > max ? value.substring(0, max) : value;
    }
}
