package com.omni.scaffolding.modules.tool.gen.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.modules.ops.dto.MysqlTableView;
import com.omni.scaffolding.modules.system.dto.dict.DictTypeView;
import com.omni.scaffolding.modules.system.service.DictService;
import com.omni.scaffolding.modules.tool.gen.dto.GenConfigSummary;
import com.omni.scaffolding.modules.tool.gen.dto.GenEntityRef;
import com.omni.scaffolding.modules.tool.gen.dto.GenFileView;
import com.omni.scaffolding.modules.tool.gen.dto.GenTableConfig;
import com.omni.scaffolding.modules.tool.gen.service.GenConfigPersistService;
import com.omni.scaffolding.modules.tool.gen.service.GenService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Profile;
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
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 在线 CRUD 代码生成接口。
 *
 * <p>权限：{@code tool:gen:query/preview/code/edit/remove}。仅预览/下载 ZIP，不写服务器磁盘。
 * 非 test、非 prod 环境注册（与文档「非 prod」一致）。
 */
@RestController
@RequestMapping("/api/tool/gen")
@Profile("!test & !prod")
public class GenController {
    private final GenService genService;
    private final GenConfigPersistService persistService;
    private final DictService dictService;

    /**
     * 可生成的业务表列表（始终排除 QRTZ_*）。
     */
    @GetMapping("/tables")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<MysqlTableView>> tables(@RequestParam(required = false) String keyword, @RequestParam(required = false) Long page, @RequestParam(required = false) Long size, @RequestParam(required = false) Boolean hideSysTables) {
        return ApiResponse.ok(genService.listTables(keyword, page, size, hideSysTables));
    }

    /**
     * 代码生成字段可选的启用字典类型。
     */
    @GetMapping("/dict-types")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<List<DictTypeView>> dictTypes() {
        List<DictTypeView> types = dictService.listTypes(null, 1L, 200L).getRecords().stream().filter(type -> Boolean.TRUE.equals(type.getStatus())).toList();
        return ApiResponse.ok(types);
    }

    /**
     * 按表名返回默认生成配置（含列推断）。
     */
    @GetMapping("/tables/{table}/columns")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<GenTableConfig> columns(@PathVariable String table) {
        return ApiResponse.ok(genService.defaultConfig(table));
    }

    /**
     * 已保存的生成配置列表。
     */
    @GetMapping("/configs")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<List<GenConfigSummary>> listConfigs() {
        return ApiResponse.ok(persistService.listSaved());
    }

    /**
     * 加载已保存配置。
     */
    @GetMapping("/configs/{table}")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<GenTableConfig> loadConfig(@PathVariable String table) {
        return ApiResponse.ok(persistService.load(table));
    }

    /**
     * 保存生成配置。
     */
    @PutMapping("/configs")
    @PreAuthorize("hasAuthority(\'tool:gen:edit\')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "代码生成", action = "保存配置")
    public ApiResponse<GenConfigSummary> saveConfig(@Valid @RequestBody GenTableConfig config) {
        return ApiResponse.ok(persistService.save(config));
    }

    /**
     * 删除已保存配置。
     */
    @DeleteMapping("/configs/{table}")
    @PreAuthorize("hasAuthority(\'tool:gen:remove\')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "代码生成", action = "删除配置")
    public ApiResponse<Void> removeConfig(@PathVariable String table) {
        persistService.remove(table);
        return ApiResponse.ok();
    }

    /**
     * 可反向生成的 Entity 列表。
     */
    @GetMapping("/entities")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<List<GenEntityRef>> entities() {
        return ApiResponse.ok(genService.listEntities());
    }

    /**
     * 从 Entity 反推默认配置。
     *
     * @param className 全限定类名
     */
    @GetMapping("/entities/config")
    @PreAuthorize("hasAuthority(\'tool:gen:query\')")
    @RateLimiter(name = "api")
    public ApiResponse<GenTableConfig> entityConfig(@RequestParam String className) {
        return ApiResponse.ok(genService.configFromEntity(className));
    }

    /**
     * 预览全部生成文件。
     */
    @PostMapping("/preview")
    @PreAuthorize("hasAuthority(\'tool:gen:preview\')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    public ApiResponse<List<GenFileView>> preview(@Valid @RequestBody GenTableConfig config) {
        return ApiResponse.ok(genService.preview(config));
    }

    /**
     * 下载生成代码 ZIP。
     */
    @PostMapping("/download")
    @PreAuthorize("hasAuthority(\'tool:gen:code\')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    public void download(@Valid @RequestBody GenTableConfig config, HttpServletResponse response) {
        byte[] zip = genService.downloadZip(config);
        String filename = config.getClassName() + "-gen.zip";
        try {
            response.setContentType("application/zip");
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            String encoded = URLEncoder.encode(filename, StandardCharsets.UTF_8).replace("+", "%20");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8\'\'" + encoded);
            response.getOutputStream().write(zip);
            response.flushBuffer();
        } catch (Exception ex) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "下载 ZIP 失败: " + ex.getMessage());
        }
    }

    public GenController(final GenService genService, final GenConfigPersistService persistService, final DictService dictService) {
        this.genService = genService;
        this.persistService = persistService;
        this.dictService = dictService;
    }
}
