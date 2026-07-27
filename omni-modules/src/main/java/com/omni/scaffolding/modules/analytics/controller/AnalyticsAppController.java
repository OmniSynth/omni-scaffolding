package com.omni.scaffolding.modules.analytics.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.modules.analytics.dto.app.AnalyticsAppSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.app.AnalyticsAppView;
import com.omni.scaffolding.modules.analytics.dto.dim.AnalyticsDimDefSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.dim.AnalyticsDimDefView;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsAppKeyBindRequest;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsAppKeyView;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsEnvSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsEnvView;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDefSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDefView;
import com.omni.scaffolding.modules.analytics.service.AnalyticsAppService;
import com.omni.scaffolding.modules.analytics.service.AnalyticsDimDefService;
import com.omni.scaffolding.modules.analytics.service.AnalyticsEnvService;
import com.omni.scaffolding.modules.analytics.service.AnalyticsEventDefService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 埋点应用 / 环境 / 字典管理接口。
 *
 * <p>权限码：{@code analytics:app:query/add/edit/remove}。
 * 环境、事件字典、维度字典均按环境隔离；开放 Key 绑定用于上报鉴权。
 */
@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsAppController {

    private final AnalyticsAppService appService;
    private final AnalyticsEnvService envService;
    private final AnalyticsEventDefService eventDefService;
    private final AnalyticsDimDefService dimDefService;

    /**
     * 埋点应用分页列表。
     *
     * @param keyword 可选，匹配编码 / 名称
     * @param page    页码
     * @param size    每页条数
     * @return 分页结果
     */
    @GetMapping("/apps")
    @PreAuthorize("hasAuthority('analytics:app:query')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<AnalyticsAppView>> listApps(@RequestParam(required = false) String keyword,
                                                              @RequestParam(required = false) Long page,
                                                              @RequestParam(required = false) Long size) {
        return ApiResponse.ok(appService.list(keyword, page, size));
    }

    /**
     * 埋点应用详情。
     *
     * @param id 应用主键
     * @return 读模型
     */
    @GetMapping("/apps/{id}")
    @PreAuthorize("hasAuthority('analytics:app:query')")
    @RateLimiter(name = "api")
    public ApiResponse<AnalyticsAppView> appDetail(@PathVariable Long id) {
        return ApiResponse.ok(appService.detail(id));
    }

    /**
     * 新增埋点应用。
     *
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @PostMapping("/apps")
    @PreAuthorize("hasAuthority('analytics:app:add')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点应用", action = "新增")
    public ApiResponse<AnalyticsAppView> createApp(@Valid @RequestBody AnalyticsAppSaveRequest request) {
        return ApiResponse.ok(appService.create(request));
    }

    /**
     * 修改埋点应用。
     *
     * @param id      应用主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @PutMapping("/apps/{id}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点应用", action = "修改")
    public ApiResponse<AnalyticsAppView> updateApp(@PathVariable Long id,
                                                   @Valid @RequestBody AnalyticsAppSaveRequest request) {
        return ApiResponse.ok(appService.update(id, request));
    }

    /**
     * 逻辑删除埋点应用。
     *
     * @param id 应用主键
     * @return 空响应
     */
    @DeleteMapping("/apps/{id}")
    @PreAuthorize("hasAuthority('analytics:app:remove')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点应用", action = "删除")
    public ApiResponse<Void> removeApp(@PathVariable Long id) {
        appService.remove(id);
        return ApiResponse.ok();
    }

    /**
     * 列出应用下全部环境（含已绑定的开放 Key）。
     *
     * @param appId 应用主键
     * @return 环境列表
     */
    @GetMapping("/apps/{appId}/envs")
    @PreAuthorize("hasAuthority('analytics:app:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<AnalyticsEnvView>> listEnvs(@PathVariable Long appId) {
        return ApiResponse.ok(envService.listByApp(appId));
    }

    /**
     * 在应用下新增环境；创建时自动初始化默认维度字典。
     *
     * @param appId   应用主键
     * @param request 保存请求
     * @return 创建后的环境读模型
     */
    @PostMapping("/apps/{appId}/envs")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点环境", action = "新增")
    public ApiResponse<AnalyticsEnvView> createEnv(@PathVariable Long appId,
                                                   @Valid @RequestBody AnalyticsEnvSaveRequest request) {
        return ApiResponse.ok(envService.create(appId, request));
    }

    /**
     * 修改环境（环境编码创建后不可改）。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 更新后的环境读模型
     */
    @PutMapping("/envs/{envId}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点环境", action = "修改")
    public ApiResponse<AnalyticsEnvView> updateEnv(@PathVariable Long envId,
                                                   @Valid @RequestBody AnalyticsEnvSaveRequest request) {
        return ApiResponse.ok(envService.update(envId, request));
    }

    /**
     * 逻辑删除环境。
     *
     * @param envId 环境主键
     * @return 空响应
     */
    @DeleteMapping("/envs/{envId}")
    @PreAuthorize("hasAuthority('analytics:app:remove')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点环境", action = "删除")
    public ApiResponse<Void> removeEnv(@PathVariable Long envId) {
        envService.remove(envId);
        return ApiResponse.ok();
    }

    /**
     * 将开放 API 客户端绑定到环境（一客户端仅可绑定一个环境）。
     *
     * @param envId   环境主键
     * @param request 绑定请求
     * @return 绑定后的 Key 读模型
     */
    @PostMapping("/envs/{envId}/keys")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点环境", action = "绑定Key")
    public ApiResponse<AnalyticsAppKeyView> bindKey(@PathVariable Long envId,
                                                    @Valid @RequestBody AnalyticsAppKeyBindRequest request) {
        return ApiResponse.ok(envService.bindKey(envId, request));
    }

    /**
     * 解绑环境的开放 Key。
     *
     * @param envId 环境主键
     * @param keyId 绑定主键
     * @return 空响应
     */
    @DeleteMapping("/envs/{envId}/keys/{keyId}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点环境", action = "解绑Key")
    public ApiResponse<Void> unbindKey(@PathVariable Long envId, @PathVariable Long keyId) {
        envService.unbindKey(envId, keyId);
        return ApiResponse.ok();
    }

    /**
     * 列出环境下的受控事件字典。
     *
     * @param envId 环境主键
     * @return 事件字典列表
     */
    @GetMapping("/envs/{envId}/events")
    @PreAuthorize("hasAuthority('analytics:app:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<AnalyticsEventDefView>> listEvents(@PathVariable Long envId) {
        return ApiResponse.ok(eventDefService.list(envId));
    }

    /**
     * 在环境下新增事件字典项。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @PostMapping("/envs/{envId}/events")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点事件字典", action = "新增")
    public ApiResponse<AnalyticsEventDefView> createEvent(@PathVariable Long envId,
                                                          @Valid @RequestBody AnalyticsEventDefSaveRequest request) {
        return ApiResponse.ok(eventDefService.create(envId, request));
    }

    /**
     * 修改事件字典项（事件名创建后不可改）。
     *
     * @param id      事件字典主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @PutMapping("/event-defs/{id}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点事件字典", action = "修改")
    public ApiResponse<AnalyticsEventDefView> updateEvent(@PathVariable Long id,
                                                          @Valid @RequestBody AnalyticsEventDefSaveRequest request) {
        return ApiResponse.ok(eventDefService.update(id, request));
    }

    /**
     * 逻辑删除事件字典项。
     *
     * @param id 事件字典主键
     * @return 空响应
     */
    @DeleteMapping("/event-defs/{id}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点事件字典", action = "删除")
    public ApiResponse<Void> removeEvent(@PathVariable Long id) {
        eventDefService.remove(id);
        return ApiResponse.ok();
    }

    /**
     * 列出环境下的受控维度字典。
     *
     * @param envId 环境主键
     * @return 维度字典列表
     */
    @GetMapping("/envs/{envId}/dims")
    @PreAuthorize("hasAuthority('analytics:app:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<AnalyticsDimDefView>> listDims(@PathVariable Long envId) {
        return ApiResponse.ok(dimDefService.list(envId));
    }

    /**
     * 在环境下新增维度字典项。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @PostMapping("/envs/{envId}/dims")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点维度字典", action = "新增")
    public ApiResponse<AnalyticsDimDefView> createDim(@PathVariable Long envId,
                                                      @Valid @RequestBody AnalyticsDimDefSaveRequest request) {
        return ApiResponse.ok(dimDefService.create(envId, request));
    }

    /**
     * 修改维度字典项（维度键创建后不可改）。
     *
     * @param id      维度字典主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @PutMapping("/dim-defs/{id}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点维度字典", action = "修改")
    public ApiResponse<AnalyticsDimDefView> updateDim(@PathVariable Long id,
                                                      @Valid @RequestBody AnalyticsDimDefSaveRequest request) {
        return ApiResponse.ok(dimDefService.update(id, request));
    }

    /**
     * 逻辑删除维度字典项。
     *
     * @param id 维度字典主键
     * @return 空响应
     */
    @DeleteMapping("/dim-defs/{id}")
    @PreAuthorize("hasAuthority('analytics:app:edit')")
    @RateLimiter(name = "api")
    @OperLog(module = "埋点维度字典", action = "删除")
    public ApiResponse<Void> removeDim(@PathVariable Long id) {
        dimDefService.remove(id);
        return ApiResponse.ok();
    }
}
