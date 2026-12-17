package ${cfg.packageName}.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.excel.ExcelExportHelper;
import com.omni.scaffolding.common.web.RepeatSubmit;
import ${cfg.packageName}.dto.excel.${functionCamel}ExportRow;
import ${dtoPackage}.${functionCamel}SaveRequest;
import ${dtoPackage}.${functionCamel}View;
import ${subDtoPackage}.${subCamel}View;
import ${cfg.packageName}.service.${functionCamel}Service;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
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
<#if needInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.functionName}接口（主子表）。
 *
 * <p>权限：{@code ${perm}:query/add/edit/remove/export}
 *
 * @author ${cfg.author}
 */
@RestController
@RequestMapping("${apiPath}")
public class ${functionCamel}Controller {

    private final ${functionCamel}Service ${functionCamelLower}Service;

    public ${functionCamel}Controller(${functionCamel}Service ${functionCamelLower}Service) {
        this.${functionCamelLower}Service = ${functionCamelLower}Service;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('${perm}:query')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<${functionCamel}View>> list(<#list queryColumns as col><#if col.queryType == "BETWEEN">@RequestParam(required = false) ${col.javaType} ${col.javaField}From,
                                                              @RequestParam(required = false) ${col.javaType} ${col.javaField}To<#elseif col.queryType == "IN">@RequestParam(required = false) List<${col.javaType}> ${col.javaField}<#else>@RequestParam(required = false) ${col.javaType} ${col.javaField}</#if>,
                                                              </#list>@RequestParam(required = false) Long page,
                                                              @RequestParam(required = false) Long size) {
        return ApiResponse.ok(${functionCamelLower}Service.list(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaField}From, ${col.javaField}To<#else>${col.javaField}</#if>, </#list>page, size));
    }

    @GetMapping("/export")
    @PreAuthorize("hasAuthority('${perm}:export')")
    @RateLimiter(name = "api")
    @OperLog(module = "${cfg.functionName}", action = "导出")
    public void export(<#list queryColumns as col><#if col.queryType == "BETWEEN">@RequestParam(required = false) ${col.javaType} ${col.javaField}From,
                       @RequestParam(required = false) ${col.javaType} ${col.javaField}To<#elseif col.queryType == "IN">@RequestParam(required = false) List<${col.javaType}> ${col.javaField}<#else>@RequestParam(required = false) ${col.javaType} ${col.javaField}</#if>,
                       </#list>HttpServletResponse response) {
        ExcelExportHelper.write(response, "${cfg.functionName}数据.xlsx", ${functionCamel}ExportRow.class,
                ${functionCamelLower}Service.export(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaField}From, ${col.javaField}To<#else>${col.javaField}</#if><#if col_has_next>, </#if></#list>));
    }

    @GetMapping("/{${cfg.pkField}}")
    @PreAuthorize("hasAuthority('${perm}:query')")
    @RateLimiter(name = "api")
    public ApiResponse<${functionCamel}View> detail(@PathVariable ${cfg.pkJavaType} ${cfg.pkField}) {
        return ApiResponse.ok(${functionCamelLower}Service.detail(${cfg.pkField}));
    }

    @GetMapping("/{${cfg.pkField}}/children")
    @PreAuthorize("hasAuthority('${perm}:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<${subCamel}View>> children(@PathVariable ${cfg.pkJavaType} ${cfg.pkField}) {
        return ApiResponse.ok(${functionCamelLower}Service.listChildren(${cfg.pkField}));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('${perm}:add')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "${cfg.functionName}", action = "新增")
    public ApiResponse<${functionCamel}View> create(@Valid @RequestBody ${functionCamel}SaveRequest request) {
        return ApiResponse.ok(${functionCamelLower}Service.create(request));
    }

    @PutMapping("/{${cfg.pkField}}")
    @PreAuthorize("hasAuthority('${perm}:edit')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "${cfg.functionName}", action = "修改")
    public ApiResponse<${functionCamel}View> update(@PathVariable ${cfg.pkJavaType} ${cfg.pkField},
                                                    @Valid @RequestBody ${functionCamel}SaveRequest request) {
        return ApiResponse.ok(${functionCamelLower}Service.update(${cfg.pkField}, request));
    }

    @DeleteMapping("/{${cfg.pkField}}")
    @PreAuthorize("hasAuthority('${perm}:remove')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "${cfg.functionName}", action = "删除")
    public ApiResponse<Void> remove(@PathVariable ${cfg.pkJavaType} ${cfg.pkField}) {
        ${functionCamelLower}Service.remove(${cfg.pkField});
        return ApiResponse.ok();
    }
}
