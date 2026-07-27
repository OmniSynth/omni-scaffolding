package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.modules.analytics.dto.dim.AnalyticsDimDefSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsAppKeyBindRequest;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsAppKeyView;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsEnvSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsEnvView;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsAppKey;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsAppEnv;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsAppQueryMapper;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppEnvRepository;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppKeyRepository;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppRepository;
import com.omni.scaffolding.modules.open.repository.OpenApiClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 埋点环境与开放 Key 绑定服务。
 *
 * <p>环境按应用隔离；开放客户端与环境的绑定关系用于上报鉴权。
 * 新建环境时自动初始化默认维度字典（channel、os 等）。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsEnvService {

    private static final String[] DEFAULT_DIMS = {
            "channel:渠道",
            "os:操作系统",
            "platform:平台",
            "appVersion:应用版本"
    };

    private final AnalyticsAppRepository appRepository;
    private final AnalyticsAppEnvRepository envRepository;
    private final AnalyticsAppKeyRepository keyRepository;
    private final AnalyticsAppQueryMapper appQueryMapper;
    private final OpenApiClientRepository openApiClientRepository;
    private final AnalyticsDimDefService dimDefService;

    /**
     * 列出应用下全部环境，并填充已绑定的开放 Key。
     *
     * @param appId 应用主键
     * @return 环境列表（含 keys）
     */
    @Transactional(readOnly = true)
    public List<AnalyticsEnvView> listByApp(Long appId) {
        ensureApp(appId);
        List<AnalyticsEnvView> envs = appQueryMapper.listEnvsByAppId(appId);
        for (AnalyticsEnvView env : envs) {
            env.setKeys(appQueryMapper.listKeysByEnvId(env.getId()));
        }
        return envs;
    }

    /**
     * 环境详情；不存在则 404。
     *
     * @param envId 环境主键
     * @return 读模型（含 keys）
     */
    @Transactional(readOnly = true)
    public AnalyticsEnvView detail(Long envId) {
        AnalyticsEnvView view = appQueryMapper.findEnvById(envId);
        if (view == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "环境不存在");
        }
        view.setKeys(appQueryMapper.listKeysByEnvId(envId));
        return view;
    }

    /**
     * 在应用下创建环境；同应用内环境编码唯一，并初始化默认维度。
     *
     * @param appId   应用主键
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @Transactional
    public AnalyticsEnvView create(Long appId, AnalyticsEnvSaveRequest request) {
        ensureApp(appId);
        String envCode = request.getEnvCode().trim();
        if (envRepository.existsByAppIdAndEnvCodeAndDeleted(appId, envCode, 0)) {
            throw new BusinessException(ErrorCode.CONFLICT, "环境编码已存在");
        }
        AnalyticsAppEnv env = new AnalyticsAppEnv();
        env.setId(IdGenerator.nextId());
        env.setAppId(appId);
        env.setEnvCode(envCode);
        env.setName(request.getName().trim());
        env.setRemark(request.getRemark());
        env.setStatus(Boolean.TRUE.equals(request.getStatus()));
        env.setDeleted(0);
        envRepository.saveAndFlush(env);
        seedDefaultDims(env.getId());
        return detail(env.getId());
    }

    /**
     * 更新环境；环境编码创建后不可改，避免历史聚合键漂移。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @Transactional
    public AnalyticsEnvView update(Long envId, AnalyticsEnvSaveRequest request) {
        AnalyticsAppEnv env = envRepository.findByIdAndDeleted(envId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "环境不存在"));
        env.setName(request.getName().trim());
        env.setRemark(request.getRemark());
        env.setStatus(Boolean.TRUE.equals(request.getStatus()));
        // envCode 创建后不可改，避免历史数据键漂移
        envRepository.saveAndFlush(env);
        return detail(envId);
    }

    /**
     * 逻辑删除环境。
     *
     * @param envId 环境主键
     */
    @Transactional
    public void remove(Long envId) {
        AnalyticsAppEnv env = envRepository.findByIdAndDeleted(envId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "环境不存在"));
        env.setDeleted(1);
        envRepository.saveAndFlush(env);
    }

    /**
     * 将开放 API 客户端绑定到环境；一客户端全局仅可绑定一个环境。
     *
     * @param envId   环境主键
     * @param request 绑定请求
     * @return 绑定后的 Key 读模型
     */
    @Transactional
    public AnalyticsAppKeyView bindKey(Long envId, AnalyticsAppKeyBindRequest request) {
        AnalyticsAppEnv env = envRepository.findByIdAndDeleted(envId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "环境不存在"));
        if (!Boolean.TRUE.equals(env.getStatus())) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "环境已停用");
        }
        openApiClientRepository.findByIdAndDeleted(request.getOpenClientId(), 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "开放客户端不存在"));
        if (keyRepository.existsByOpenClientIdAndDeleted(request.getOpenClientId(), 0)) {
            throw new BusinessException(ErrorCode.CONFLICT, "该开放客户端已绑定其他环境");
        }
        AnalyticsAppKey key = new AnalyticsAppKey();
        key.setId(IdGenerator.nextId());
        key.setEnvId(envId);
        key.setOpenClientId(request.getOpenClientId());
        key.setRemark(request.getRemark());
        key.setStatus(true);
        key.setDeleted(0);
        keyRepository.saveAndFlush(key);
        return appQueryMapper.listKeysByEnvId(envId).stream()
                .filter(k -> k.getId().equals(key.getId()))
                .findFirst()
                .orElseThrow(() -> new BusinessException(ErrorCode.INTERNAL_ERROR, "绑定读取失败"));
    }

    /**
     * 解绑环境的开放 Key。
     *
     * @param envId 环境主键
     * @param keyId 绑定主键
     */
    @Transactional
    public void unbindKey(Long envId, Long keyId) {
        AnalyticsAppKey key = keyRepository.findByIdAndDeleted(keyId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "绑定不存在"));
        if (!key.getEnvId().equals(envId)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "绑定不属于该环境");
        }
        key.setDeleted(1);
        keyRepository.saveAndFlush(key);
    }

    /**
     * 上报链路：由开放客户端 ID 解析并校验埋点环境。
     *
     * @param openClientId 开放客户端主键
     * @return 已启用且未删除的环境实体
     */
    @Transactional(readOnly = true)
    public AnalyticsAppEnv resolveEnvByClientId(Long openClientId) {
        AnalyticsAppKey key = keyRepository.findByOpenClientIdAndDeletedAndStatus(openClientId, 0, true)
                .orElseThrow(() -> new BusinessException(ErrorCode.FORBIDDEN, "当前客户端未绑定埋点环境"));
        AnalyticsAppEnv env = envRepository.findByIdAndDeleted(key.getEnvId(), 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.FORBIDDEN, "埋点环境不存在或已删除"));
        if (!Boolean.TRUE.equals(env.getStatus())) {
            throw new BusinessException(ErrorCode.FORBIDDEN, "埋点环境已停用");
        }
        return env;
    }

    /**
     * 校验应用存在；不存在则 404。
     *
     * @param appId 应用主键
     */
    private void ensureApp(Long appId) {
        appRepository.findByIdAndDeleted(appId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "应用不存在"));
    }

    /**
     * 为新环境写入默认维度字典（channel、os、platform、appVersion）。
     *
     * @param envId 环境主键
     */
    private void seedDefaultDims(Long envId) {
        for (String item : DEFAULT_DIMS) {
            String[] parts = item.split(":", 2);
            AnalyticsDimDefSaveRequest req = new AnalyticsDimDefSaveRequest();
            req.setDimKey(parts[0]);
            req.setDisplayName(parts[1]);
            req.setStatus(true);
            dimDefService.create(envId, req);
        }
    }
}

