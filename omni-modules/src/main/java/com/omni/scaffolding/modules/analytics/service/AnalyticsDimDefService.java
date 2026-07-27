package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.modules.analytics.dto.dim.AnalyticsDimDefSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.dim.AnalyticsDimDefView;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsDimDef;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppEnvRepository;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsDimDefRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 受控维度字典服务。
 *
 * <p>维度按环境隔离；仅启用的维度键会参与消费侧预聚合与 TopN 报表。
 * 维度键创建后不可改，避免历史聚合字段漂移。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsDimDefService {

    private final AnalyticsDimDefRepository dimDefRepository;
    private final AnalyticsAppEnvRepository envRepository;

    /**
     * 列出环境下全部维度字典（含停用项）。
     *
     * @param envId 环境主键
     * @return 维度字典列表
     */
    @Transactional(readOnly = true)
    public List<AnalyticsDimDefView> list(Long envId) {
        ensureEnv(envId);
        return dimDefRepository.findByEnvIdAndDeletedOrderByDimKeyAsc(envId, 0).stream()
                .map(this::toView)
                .toList();
    }

    /**
     * 列出环境下已启用的维度键（供消费侧提取维度值）。
     *
     * @param envId 环境主键
     * @return 维度键列表
     */
    @Transactional(readOnly = true)
    public List<String> listEnabledKeys(Long envId) {
        return dimDefRepository.findByEnvIdAndDeletedAndStatusOrderByDimKeyAsc(envId, 0, true).stream()
                .map(AnalyticsDimDef::getDimKey)
                .toList();
    }

    /**
     * 在环境下创建维度字典；同环境内维度键唯一。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @Transactional
    public AnalyticsDimDefView create(Long envId, AnalyticsDimDefSaveRequest request) {
        ensureEnv(envId);
        String dimKey = request.getDimKey().trim();
        if (dimDefRepository.existsByEnvIdAndDimKeyAndDeleted(envId, dimKey, 0)) {
            throw new BusinessException(ErrorCode.CONFLICT, "维度键已存在");
        }
        AnalyticsDimDef entity = new AnalyticsDimDef();
        entity.setId(IdGenerator.nextId());
        entity.setEnvId(envId);
        entity.setDimKey(dimKey);
        entity.setDisplayName(request.getDisplayName().trim());
        entity.setRemark(request.getRemark());
        entity.setStatus(Boolean.TRUE.equals(request.getStatus()));
        entity.setDeleted(0);
        dimDefRepository.saveAndFlush(entity);
        return toView(entity);
    }

    /**
     * 更新维度字典（维度键不可改）。
     *
     * @param id      维度字典主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @Transactional
    public AnalyticsDimDefView update(Long id, AnalyticsDimDefSaveRequest request) {
        AnalyticsDimDef entity = dimDefRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "维度不存在"));
        entity.setDisplayName(request.getDisplayName().trim());
        entity.setRemark(request.getRemark());
        entity.setStatus(Boolean.TRUE.equals(request.getStatus()));
        dimDefRepository.saveAndFlush(entity);
        return toView(entity);
    }

    /**
     * 逻辑删除维度字典。
     *
     * @param id 维度字典主键
     */
    @Transactional
    public void remove(Long id) {
        AnalyticsDimDef entity = dimDefRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "维度不存在"));
        entity.setDeleted(1);
        dimDefRepository.saveAndFlush(entity);
    }

    /**
     * 校验环境存在；不存在则 404。
     *
     * @param envId 环境主键
     */
    private void ensureEnv(Long envId) {
        envRepository.findByIdAndDeleted(envId, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "环境不存在"));
    }

    /**
     * 实体转读模型。
     *
     * @param entity 维度字典实体
     * @return 读模型
     */
    private AnalyticsDimDefView toView(AnalyticsDimDef entity) {
        AnalyticsDimDefView view = new AnalyticsDimDefView();
        view.setId(entity.getId());
        view.setEnvId(entity.getEnvId());
        view.setDimKey(entity.getDimKey());
        view.setDisplayName(entity.getDisplayName());
        view.setRemark(entity.getRemark());
        view.setStatus(entity.getStatus());
        return view;
    }
}
