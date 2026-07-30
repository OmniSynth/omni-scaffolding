package com.omni.scaffolding.modules.system.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.modules.system.dto.log.SlowSqlLogView;
import com.omni.scaffolding.modules.system.service.SlowSqlLogService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 慢 SQL 日志查询接口。
 *
 * <p>权限码：{@code system:slowSql:query/remove}。
 */
@Validated
@RestController
@RequestMapping("/api/system/slow-sql-logs")
@RequiredArgsConstructor
public class SlowSqlLogController {

    private final SlowSqlLogService slowSqlLogService;

    /**
     * 分页搜索慢 SQL 日志。
     *
     * @param keyword    可选，匹配 SQL 文本
     * @param minCostMs  可选，最小耗时（毫秒）
     * @param datasource 可选，master / slave
     * @param page       页码
     * @param size       每页条数
     * @return 分页结果
     */
    @GetMapping
    @PreAuthorize("hasAuthority('system:slowSql:query')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<SlowSqlLogView>> search(@RequestParam(required = false) String keyword,
                                                          @RequestParam(required = false) Long minCostMs,
                                                          @RequestParam(required = false) String datasource,
                                                          @RequestParam(required = false) Long page,
                                                          @RequestParam(required = false) Long size) {
        return ApiResponse.ok(slowSqlLogService.search(keyword, minCostMs, datasource, page, size));
    }

    /**
     * 慢 SQL 日志详情。
     *
     * @param id 主键
     * @return 读模型
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('system:slowSql:query')")
    @RateLimiter(name = "api")
    public ApiResponse<SlowSqlLogView> detail(@PathVariable Long id) {
        return ApiResponse.ok(slowSqlLogService.detail(id));
    }

    /**
     * 删除一条慢 SQL 日志。
     *
     * @param id 主键
     * @return 空成功响应
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('system:slowSql:remove')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "慢SQL日志", action = "删除")
    public ApiResponse<Void> remove(@PathVariable Long id) {
        slowSqlLogService.remove(id);
        return ApiResponse.ok();
    }

    /**
     * 批量删除慢 SQL 日志。
     *
     * @param ids 主键列表
     * @return 空成功响应
     */
    @DeleteMapping
    @PreAuthorize("hasAuthority('system:slowSql:remove')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "慢SQL日志", action = "批量删除")
    public ApiResponse<Void> removeBatch(@RequestBody @NotEmpty List<Long> ids) {
        slowSqlLogService.removeBatch(ids);
        return ApiResponse.ok();
    }
}
