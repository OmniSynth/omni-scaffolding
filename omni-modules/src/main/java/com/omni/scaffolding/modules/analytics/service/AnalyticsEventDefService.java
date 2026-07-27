package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDefSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.event.AnalyticsEventDefView;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsEventDef;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppEnvRepository;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsEventDefRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 事件字典服务。
 *
 * <p>事件名按环境隔离；用于管理端展示与后续治理，上报侧不强制校验字典。
 * 事件名创建后不可改，避免历史聚合键漂移。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsEventDefService {

    private final AnalyticsEventDefRepository eventDefRepository;
    private final AnalyticsAppEnvRepository envRepository;

    /**
     * 列出环境下全部事件字典。
     *
     * @param envId 环境主键
     * @return 事件字典列表
     */
    @Transactional(readOnly = true)
    public List<AnalyticsEventDefView> list(Long envId) {
        ensureEnv(envId);
        return eventDefRepository.findByEnvIdAndDeletedOrderByEventNameAsc(envId, 0).stream()
                .map(this::toView)
                .toList();
    }

    /**
     * 在环境下创建事件字典；同环境内事件名唯一。
     *
     * @param envId   环境主键
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @Transactional
    public AnalyticsEventDefView create(Long envId, AnalyticsEventDefSaveRequest request) {
        ensureEnv(envId);
        String eventName = request.getEventName().trim();
        if (eventDefRepository.existsByEnvIdAndEventNameAndDeleted(envId, eventName, 0)) {
            throw new BusinessException(ErrorCode.CONFLICT, "事件名已存在");
        }
        AnalyticsEventDef entity = new AnalyticsEventDef();
        entity.setId(IdGenerator.nextId());
        entity.setEnvId(envId);
        entity.setEventName(eventName);
        entity.setDisplayName(request.getDisplayName().trim());
        entity.setRemark(request.getRemark());
        entity.setStatus(Boolean.TRUE.equals(request.getStatus()));
        entity.setDeleted(0);
        eventDefRepository.saveAndFlush(entity);
        return toView(entity);
    }

    /**
     * 更新事件字典（事件名不可改）。
     *
     * @param id      事件字典主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @Transactional
    public AnalyticsEventDefView update(Long id, AnalyticsEventDefSaveRequest request) {
        AnalyticsEventDef entity = eventDefRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "事件不存在"));
        entity.setDisplayName(request.getDisplayName().trim());
        entity.setRemark(request.getRemark());
        entity.setStatus(Boolean.TRUE.equals(request.getStatus()));
        eventDefRepository.saveAndFlush(entity);
        return toView(entity);
    }

    /**
     * 逻辑删除事件字典。
     *
     * @param id 事件字典主键
     */
    @Transactional
    public void remove(Long id) {
        AnalyticsEventDef entity = eventDefRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "事件不存在"));
        entity.setDeleted(1);
        eventDefRepository.saveAndFlush(entity);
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
     * @param entity 事件字典实体
     * @return 读模型
     */
    private AnalyticsEventDefView toView(AnalyticsEventDef entity) {
        AnalyticsEventDefView view = new AnalyticsEventDefView();
        view.setId(entity.getId());
        view.setEnvId(entity.getEnvId());
        view.setEventName(entity.getEventName());
        view.setDisplayName(entity.getDisplayName());
        view.setRemark(entity.getRemark());
        view.setStatus(entity.getStatus());
        return view;
    }
}

