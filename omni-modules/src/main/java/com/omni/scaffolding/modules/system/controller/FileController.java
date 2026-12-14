package com.omni.scaffolding.modules.system.controller;

import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.audit.OperLog;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.modules.system.dto.file.FilePreviewUrlView;
import com.omni.scaffolding.modules.system.dto.file.FileView;
import com.omni.scaffolding.modules.system.service.FileService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * 统一文件管理接口。
 *
 * <p>权限码：{@code system:file:list|query|upload|remove}；上传亦允许用户编辑权限以便头像场景。
 * {@code GET .../content} 在 security permit-all 中，由服务校验短时签名或 JWT 对象级读权限
 * （{@code system:file:query} / 上传者本人）。
 */
@RestController
@RequestMapping("/api/system/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    /**
     * 分页查询文件元数据。
     *
     * @param keyword           可选，文件名关键字
     * @param bizType           可选，业务类型
     * @param storageType       可选，存储类型
     * @param contentTypePrefix 可选，MIME 前缀
     * @param page              页码
     * @param size              每页条数
     * @return 分页结果（含 previewUrl）
     */
    @GetMapping
    @PreAuthorize("hasAuthority('system:file:list')")
    @RateLimiter(name = "api")
    public ApiResponse<PageResult<FileView>> page(@RequestParam(required = false) String keyword,
                                                  @RequestParam(required = false) String bizType,
                                                  @RequestParam(required = false) String storageType,
                                                  @RequestParam(required = false) String contentTypePrefix,
                                                  @RequestParam(required = false) Long page,
                                                  @RequestParam(required = false) Long size) {
        return ApiResponse.ok(fileService.page(keyword, bizType, storageType, contentTypePrefix,
                PageQuery.of(page, size)));
    }

    /**
     * 文件详情。
     *
     * @param id 文件主键
     * @return 元数据（含 previewUrl）
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('system:file:query')")
    @RateLimiter(name = "api")
    public ApiResponse<FileView> detail(@PathVariable Long id) {
        return ApiResponse.ok(fileService.get(id));
    }

    /**
     * 上传文件并落库元数据。
     *
     * @param file    multipart 文件，字段名 {@code file}
     * @param bizType 业务类型，默认 {@code common}；头像用 {@code avatar}
     * @return 含 id 与 previewUrl 的读模型
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAuthority('system:file:upload') or hasAnyAuthority('system:user:add','system:user:edit')")
    @OperLog(module = "文件管理", action = "上传")
    @RateLimiter(name = "api")
    @RepeatSubmit
    public ApiResponse<FileView> upload(@RequestPart("file") MultipartFile file,
                                        @RequestParam(required = false, defaultValue = "common") String bizType) {
        return ApiResponse.ok(fileService.upload(file, bizType));
    }

    /**
     * 生成短时预览 URL。
     *
     * <p>需登录；Service 内校验 {@code system:file:query} 或上传者本人后再签发 HMAC，
     * 防止低权限用户为任意文件造签。
     *
     * @param id 文件主键
     * @return 预览地址与过期时间
     */
    @GetMapping("/{id}/preview-url")
    @PreAuthorize("isAuthenticated()")
    @RateLimiter(name = "api")
    public ApiResponse<FilePreviewUrlView> previewUrl(@PathVariable Long id) {
        return ApiResponse.ok(fileService.previewUrl(id));
    }

    /**
     * 下载/内联预览文件内容。
     *
     * @param id     文件主键
     * @param expire 签名过期时间（Unix 秒），可与 sign 成对使用
     * @param sign   HMAC 签名；合法则匿名可读，否则需 JWT 对象级权限
     * @return 流式响应
     */
    @GetMapping("/{id}/content")
    @RateLimiter(name = "api")
    public ResponseEntity<InputStreamResource> content(@PathVariable Long id,
                                                       @RequestParam(required = false) Long expire,
                                                       @RequestParam(required = false) String sign) {
        return fileService.content(id, expire, sign);
    }

    /**
     * 逻辑删除文件（可配置同步物理删除）。
     *
     * @param id 文件主键
     * @return 空成功响应
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('system:file:remove')")
    @OperLog(module = "文件管理", action = "删除")
    @RateLimiter(name = "api")
    @RepeatSubmit
    public ApiResponse<Void> remove(@PathVariable Long id) {
        fileService.remove(id);
        return ApiResponse.ok();
    }
}
