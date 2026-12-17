package ${cfg.packageName}.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.web.RepeatSubmit;
import ${dtoPackage}.${functionCamel}SaveRequest;
import ${dtoPackage}.${functionCamel}View;
import ${cfg.packageName}.service.${functionCamel}Service;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * ${cfg.functionName}接口（树）。
 *
 * <p>权限：{@code ${perm}:query/add/edit/remove}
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

    /**
     * 树列表。
     */
    @GetMapping("/tree")
    @PreAuthorize("hasAuthority('${perm}:query')")
    @RateLimiter(name = "api")
    public ApiResponse<List<${functionCamel}View>> tree() {
        return ApiResponse.ok(${functionCamelLower}Service.tree());
    }

    /**
     * 详情。
     */
    @GetMapping("/{${cfg.pkField}}")
    @PreAuthorize("hasAuthority('${perm}:query')")
    @RateLimiter(name = "api")
    public ApiResponse<${functionCamel}View> detail(@PathVariable ${cfg.pkJavaType} ${cfg.pkField}) {
        return ApiResponse.ok(${functionCamelLower}Service.detail(${cfg.pkField}));
    }

    /**
     * 新增。
     */
    @PostMapping
    @PreAuthorize("hasAuthority('${perm}:add')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "${cfg.functionName}", action = "新增")
    public ApiResponse<${functionCamel}View> create(@Valid @RequestBody ${functionCamel}SaveRequest request) {
        return ApiResponse.ok(${functionCamelLower}Service.create(request));
    }

    /**
     * 修改。
     */
    @PutMapping("/{${cfg.pkField}}")
    @PreAuthorize("hasAuthority('${perm}:edit')")
    @RateLimiter(name = "api")
    @RepeatSubmit
    @OperLog(module = "${cfg.functionName}", action = "修改")
    public ApiResponse<${functionCamel}View> update(@PathVariable ${cfg.pkJavaType} ${cfg.pkField},
                                                    @Valid @RequestBody ${functionCamel}SaveRequest request) {
        return ApiResponse.ok(${functionCamelLower}Service.update(${cfg.pkField}, request));
    }

    /**
     * 删除。
     */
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
