package com.omni.scaffolding.modules.system.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.file.StoreRequest;
import com.omni.scaffolding.common.file.StoredObject;
import com.omni.scaffolding.common.file.StoredObjectRef;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.config.OmniFileProperties;
import com.omni.scaffolding.infra.file.FileContentSigner;
import com.omni.scaffolding.infra.file.FileStorageEngine;
import com.omni.scaffolding.modules.system.dto.file.FilePreviewUrlView;
import com.omni.scaffolding.modules.system.dto.file.FileView;
import com.omni.scaffolding.modules.system.entity.SysFile;
import com.omni.scaffolding.modules.system.mapper.SysFileQueryMapper;
import com.omni.scaffolding.modules.system.repository.SysFileRepository;
import com.omni.scaffolding.security.SecurityUtils;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/**
 * 统一文件服务：上传落库、分页查询、鉴权/签名内容下载、预览 URL、删除。
 *
 * <p>写路径：JPA + {@link FileStorageEngine}；列表读：MyBatis QueryMapper（从库约定）。
 * 内容访问：短时 HMAC 签名合法即可（供 {@code <img>} 等无 Bearer 场景）；
 * 否则须已登录且具备 {@code system:file:query} 或为上传者本人，禁止任意登录用户横向读文件。
 */
@Service
public class FileService {
    private static final Set<String> AVATAR_EXT = Set.of("jpg", "jpeg", "png", "gif", "webp");
    /** 允许浏览器 inline 预览的安全 MIME（其余一律 attachment）。 */
    private static final Set<String> SAFE_INLINE_TYPES = Set.of(
            "image/jpeg", "image/png", "image/gif", "image/webp", "application/pdf");
    /** 无论白名单如何配置都拒绝（可执行/脚本类内容）。 */
    private static final Set<String> BLOCKED_TYPES = Set.of(
            "text/html",
            "application/xhtml+xml",
            "image/svg+xml",
            "text/javascript",
            "application/javascript",
            "application/x-javascript",
            "text/jscript");
    /** 文件元数据 JPA 仓储。 */
    private final SysFileRepository fileRepository;
    /** 文件列表复杂读 Mapper。 */
    private final SysFileQueryMapper fileQueryMapper;
    /** 对象存储引擎（按类型路由）。 */
    private final FileStorageEngine storageEngine;
    /** 内容短时 HMAC 签名器。 */
    private final FileContentSigner contentSigner;
    /** 文件大小 / MIME / 签名等配置。 */
    private final OmniFileProperties fileProperties;

    /**
     * 分页查询文件元数据（不含签名 URL；预览请调 {@link #previewUrl}）。
     *
     * @param keyword           可选，文件名关键字
     * @param bizType           可选，业务类型
     * @param storageType       可选，存储类型
     * @param contentTypePrefix 可选，MIME 前缀
     * @param pageQuery         分页参数
     * @return 分页结果
     */
    public PageResult<FileView> page(String keyword, String bizType, String storageType, String contentTypePrefix, PageQuery pageQuery) {
        long total = fileQueryMapper.countFiles(keyword, bizType, storageType, contentTypePrefix);
        List<FileView> records = fileQueryMapper.searchFiles(keyword, bizType, storageType, contentTypePrefix, pageQuery.getSize(), pageQuery.getOffset());
        return pageQuery.toResult(total, records);
    }

    /**
     * 按主键获取未删除文件详情（不含签名 URL；预览请调 {@link #previewUrl}）。
     *
     * @param id 文件主键
     * @return 读模型
     */
    public FileView get(Long id) {
        return toView(requireFile(id));
    }

    /**
     * 校验大小/类型后写入对象存储，并保存 {@link SysFile} 元数据。
     *
     * @param file    上传文件
     * @param bizType 业务类型；空则 {@code common}；{@code avatar} 限制图片扩展名与大小
     * @return 含 id 与短时 previewUrl 的读模型（仅上传者刚上传场景签发）
     */
    @Transactional
    public FileView upload(MultipartFile file, String bizType) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "请上传文件");
        }
        String resolvedBiz = StringUtils.hasText(bizType) ? bizType.trim() : "common";
        validateSize(file, resolvedBiz);
        String originalName = file.getOriginalFilename() == null ? "file" : file.getOriginalFilename();
        String contentType = resolveEffectiveContentType(originalName, file.getContentType());
        validateContentType(contentType);
        String ext = resolveExtension(originalName, contentType);
        if ("avatar".equalsIgnoreCase(resolvedBiz) && !AVATAR_EXT.contains(ext)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "不支持的头像格式");
        }
        String objectKey = buildObjectKey(resolvedBiz, ext);
        long id = IdGenerator.nextId();
        try (InputStream in = file.getInputStream()) {
            StoredObject stored = storageEngine.store(new StoreRequest(objectKey, contentType, file.getSize(), in, originalName));
            SysFile entity = new SysFile();
            entity.setId(id);
            entity.setOriginalName(originalName);
            entity.setContentType(contentType);
            entity.setSizeBytes(file.getSize());
            entity.setStorageType(stored.storageType());
            entity.setOssProvider(stored.ossProvider());
            entity.setObjectKey(stored.objectKey());
            entity.setBizType(resolvedBiz);
            entity.setCreatedBy(SecurityUtils.getUserId());
            entity.setDeleted(0);
            fileRepository.save(entity);
            FileView view = toView(entity);
            fillPreviewUrl(view);
            return view;
        } catch (BusinessException ex) {
            throw ex;
        } catch (IOException ex) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "文件读取失败");
        }
    }

    /**
     * 签发短时预览 URL；须具备 {@code system:file:query} 或为上传者本人。
     *
     * @param id 文件主键
     * @return 预览地址与过期秒
     */
    public FilePreviewUrlView previewUrl(Long id) {
        SysFile file = requireFile(id);
        assertAuthorizedAccess(file);
        long expire = contentSigner.defaultExpireEpoch();
        String sign = contentSigner.sign(id, expire);
        return new FilePreviewUrlView(id, contentSigner.buildContentPath(id, expire, sign), expire);
    }

    /**
     * 流式输出文件内容；短时签名合法，或已登录且具备对象级读权限。
     *
     * @param id     文件主键
     * @param expire 签名过期时间（Unix 秒）
     * @param sign   HMAC 签名
     * @return 带 Content-Type / Disposition 的流式响应
     */
    public ResponseEntity<InputStreamResource> content(Long id, Long expire, String sign) {
        SysFile file = requireFile(id);
        assertReadable(file, expire, sign);
        InputStream stream = storageEngine.open(new StoredObjectRef(file.getStorageType(), file.getOssProvider(), file.getObjectKey()));
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        if (StringUtils.hasText(file.getContentType())) {
            try {
                mediaType = MediaType.parseMediaType(file.getContentType());
            } catch (Exception ignored) {
            }
        }
        String encoded = URLEncoder.encode(file.getOriginalName(), StandardCharsets.UTF_8).replace("+", "%20");
        String disposition = isSafeInline(mediaType) ? "inline" : "attachment";
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition + "; filename*=UTF-8''" + encoded)
                .contentType(mediaType)
                .contentLength(file.getSizeBytes() == null ? -1 : file.getSizeBytes())
                .body(new InputStreamResource(stream));
    }

    /**
     * 逻辑删除元数据；若开启 physical-delete 则尽力物理删除对象（失败不回滚元数据）。
     *
     * @param id 文件主键
     */
    @Transactional
    public void remove(Long id) {
        SysFile file = requireFile(id);
        file.setDeleted(1);
        fileRepository.save(file);
        if (fileProperties.isPhysicalDelete()) {
            try {
                storageEngine.delete(new StoredObjectRef(file.getStorageType(), file.getOssProvider(), file.getObjectKey()));
            } catch (BusinessException ex) {
            }
        }
        // 元数据已删；物理删除失败不回滚，避免残留阻断业务
    }

    /**
     * 断言可读：短时签名合法则放行；否则走 {@link #assertAuthorizedAccess}。
     *
     * @param file   文件元数据
     * @param expire 签名过期 Unix 秒；可为 {@code null}
     * @param sign   HMAC 签名；可为 {@code null}
     */
    private void assertReadable(SysFile file, Long expire, String sign) {
        if (contentSigner.verify(file.getId(), expire, sign)) {
            return;
        }
        assertAuthorizedAccess(file);
    }

    /**
     * 对象级读权限：须已登录（{@link com.omni.scaffolding.security.AuthUser}），
     * 且持有 {@code system:file:query} 或 {@code createdBy} 为本人。
     *
     * @param file 文件元数据
     */
    private void assertAuthorizedAccess(SysFile file) {
        var authUser = SecurityUtils.getAuthUser();
        if (authUser == null) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "无权访问文件或签名已失效");
        }
        boolean canQuery = authUser.getAuthorities().stream().anyMatch(a -> "system:file:query".equals(a.getAuthority()));
        if (canQuery) {
            return;
        }
        Long uid = authUser.getId();
        if (uid != null && uid.equals(file.getCreatedBy())) {
            return;
        }
        throw new BusinessException(ErrorCode.FORBIDDEN, "无权访问该文件");
    }

    /**
     * 加载未删除文件，不存在则抛出 {@link ErrorCode#NOT_FOUND}。
     *
     * @param id 文件主键
     * @return 实体
     */
    private SysFile requireFile(Long id) {
        return fileRepository.findByIdAndDeleted(id, 0).orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "文件不存在"));
    }

    /**
     * 按业务类型校验上传大小上限（avatar 使用更小上限）。
     *
     * @param file    上传文件
     * @param bizType 业务类型
     */
    private void validateSize(MultipartFile file, String bizType) {
        long max = "avatar".equalsIgnoreCase(bizType) ? fileProperties.getAvatarMaxBytes() : fileProperties.getMaxBytes();
        if (file.getSize() > max) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "文件过大");
        }
    }

    /**
     * 校验 Content-Type：拒绝危险类型；若配置了白名单则必须命中。
     *
     * @param contentType 已解析的有效 MIME（含扩展名回落）
     */
    private void validateContentType(String contentType) {
        String ct = normalizeContentType(contentType);
        if (!StringUtils.hasText(ct)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "缺少 Content-Type");
        }
        if (isBlockedType(ct)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "不支持的文件类型");
        }
        List<String> allowed = fileProperties.getAllowedContentTypes();
        if (allowed == null || allowed.isEmpty()) {
            return;
        }
        if (allowed.stream().map(FileService::normalizeContentType).noneMatch(ct::equalsIgnoreCase)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "不支持的文件类型");
        }
    }

    /**
     * 解析上传有效 MIME：空类型或 {@code application/octet-stream} 时按文件名扩展名回落；
     * {@code image/jpg} 归一为 {@code image/jpeg}。
     *
     * @param originalFilename 原始文件名，可空
     * @param rawContentType   浏览器上报的 Content-Type，可空
     * @return 规范化后的 MIME；无法推断时可能仍为空
     */
    private static String resolveEffectiveContentType(String originalFilename, String rawContentType) {
        String ct = normalizeContentType(rawContentType);
        if ("image/jpg".equals(ct)) {
            ct = "image/jpeg";
        }
        if (!StringUtils.hasText(ct) || "application/octet-stream".equals(ct)) {
            String ext = resolveExtension(originalFilename, null);
            String fromExt = contentTypeFromExtension(ext);
            if (StringUtils.hasText(fromExt)) {
                return fromExt;
            }
        }
        return ct;
    }

    /**
     * 常见扩展名 → MIME（与默认白名单对齐）。
     *
     * @param ext 小写扩展名，可空
     * @return MIME；未知扩展返回空串
     */
    private static String contentTypeFromExtension(String ext) {
        if (!StringUtils.hasText(ext)) {
            return "";
        }
        return switch (ext.toLowerCase(Locale.ROOT)) {
            case "jpg", "jpeg" -> "image/jpeg";
            case "png" -> "image/png";
            case "gif" -> "image/gif";
            case "webp" -> "image/webp";
            case "pdf" -> "application/pdf";
            case "doc" -> "application/msword";
            case "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "xls" -> "application/vnd.ms-excel";
            case "xlsx" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            case "zip" -> "application/zip";
            case "txt" -> "text/plain";
            default -> "";
        };
    }

    /**
     * 是否为硬拒绝的 MIME（HTML/SVG/JS 等，避免 inline XSS）。
     *
     * @param contentType 已规范化的 MIME，可空
     * @return {@code true} 表示禁止上传
     */
    private static boolean isBlockedType(String contentType) {
        if (!StringUtils.hasText(contentType)) {
            return true;
        }
        String ct = contentType.toLowerCase(Locale.ROOT);
        if (BLOCKED_TYPES.contains(ct)) {
            return true;
        }
        return ct.contains("html") || ct.contains("javascript") || ct.contains("svg");
    }

    /**
     * 是否允许 {@code Content-Disposition: inline}（仅常见图片与 PDF）。
     *
     * @param mediaType 解析后的媒体类型
     * @return {@code true} 可用 inline，否则应 attachment
     */
    private static boolean isSafeInline(MediaType mediaType) {
        if (mediaType == null) {
            return false;
        }
        return SAFE_INLINE_TYPES.contains(mediaType.toString().toLowerCase(Locale.ROOT));
    }

    /**
     * 去掉 charset 等参数并转小写，便于白名单比较。
     *
     * @param contentType 原始 Content-Type，可空
     * @return 规范化 MIME；空输入返回空串
     */
    private static String normalizeContentType(String contentType) {
        if (!StringUtils.hasText(contentType)) {
            return "";
        }
        String ct = contentType.trim();
        int semi = ct.indexOf(';');
        if (semi >= 0) {
            ct = ct.substring(0, semi).trim();
        }
        return ct.toLowerCase(Locale.ROOT);
    }

    /**
     * 为读模型填充短时 previewUrl（仅上传成功等受控场景调用）。
     *
     * @param view 读模型；id 为空则忽略
     */
    private void fillPreviewUrl(FileView view) {
        if (view == null || view.getId() == null) {
            return;
        }
        long expire = contentSigner.defaultExpireEpoch();
        String sign = contentSigner.sign(view.getId(), expire);
        view.setPreviewUrl(contentSigner.buildContentPath(view.getId(), expire, sign));
    }

    /**
     * 实体转读模型（不含 previewUrl）。
     *
     * @param file 元数据实体
     * @return 读模型
     */
    private static FileView toView(SysFile file) {
        FileView view = new FileView();
        view.setId(file.getId());
        view.setOriginalName(file.getOriginalName());
        view.setContentType(file.getContentType());
        view.setSizeBytes(file.getSizeBytes());
        view.setStorageType(file.getStorageType());
        view.setOssProvider(file.getOssProvider());
        view.setObjectKey(file.getObjectKey());
        view.setBizType(file.getBizType());
        view.setMd5(file.getMd5());
        view.setCreatedBy(file.getCreatedBy());
        view.setCreatedAt(file.getCreatedAt());
        return view;
    }

    /**
     * 生成对象键：{@code {bizType}/{uuid}[.ext]}；bizType 仅保留安全字符。
     *
     * @param bizType 业务类型
     * @param ext     扩展名，可空
     * @return 相对对象键
     */
    private static String buildObjectKey(String bizType, String ext) {
        String safeBiz = bizType.replaceAll("[^a-zA-Z0-9_-]", "_");
        String name = UUID.randomUUID().toString().replace("-", "");
        if (StringUtils.hasText(ext)) {
            return safeBiz + "/" + name + "." + ext;
        }
        return safeBiz + "/" + name;
    }

    /**
     * 从文件名或 Content-Type 解析扩展名；{@code jpeg} 归一为 {@code jpg}。
     *
     * @param originalFilename 原始文件名，可空
     * @param contentType      MIME，可空
     * @return 小写扩展名；无法解析时返回空串
     */
    private static String resolveExtension(String originalFilename, String contentType) {
        if (originalFilename != null && originalFilename.contains(".")) {
            String ext = originalFilename.substring(originalFilename.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
            if (!ext.isBlank() && ext.length() <= 16) {
                return "jpeg".equals(ext) ? "jpg" : ext;
            }
        }
        if (contentType == null) {
            return "";
        }
        return switch (contentType.toLowerCase(Locale.ROOT)) {
            case "image/jpeg" -> "jpg";
            case "image/png" -> "png";
            case "image/gif" -> "gif";
            case "image/webp" -> "webp";
            default -> "";
        };
    }

    /**
     * @param fileRepository  元数据仓储
     * @param fileQueryMapper 列表查询
     * @param storageEngine   存储引擎
     * @param contentSigner   签名器
     * @param fileProperties  文件配置
     */
    public FileService(final SysFileRepository fileRepository, final SysFileQueryMapper fileQueryMapper, final FileStorageEngine storageEngine, final FileContentSigner contentSigner, final OmniFileProperties fileProperties) {
        this.fileRepository = fileRepository;
        this.fileQueryMapper = fileQueryMapper;
        this.storageEngine = storageEngine;
        this.contentSigner = contentSigner;
        this.fileProperties = fileProperties;
    }
}
