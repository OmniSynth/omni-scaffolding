package com.omni.scaffolding.modules.analytics.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.modules.analytics.dto.app.AnalyticsAppSaveRequest;
import com.omni.scaffolding.modules.analytics.dto.app.AnalyticsAppView;
import com.omni.scaffolding.modules.analytics.entity.AnalyticsApp;
import com.omni.scaffolding.modules.analytics.mapper.AnalyticsAppQueryMapper;
import com.omni.scaffolding.modules.analytics.repository.AnalyticsAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 埋点应用领域服务。
 *
 * <p>维护应用编码、名称、启停与备注；编码在未删除范围内全局唯一。
 * 写后立刻 MyBatis 回读详情，故使用 {@code saveAndFlush}。
 */
@Service
@RequiredArgsConstructor
public class AnalyticsAppService {

    private final AnalyticsAppRepository appRepository;
    private final AnalyticsAppQueryMapper appQueryMapper;

    /**
     * 应用分页列表；{@code keyword} 匹配编码或名称，可为空。
     *
     * @param keyword 可选，匹配编码 / 名称
     * @param page    页码
     * @param size    每页条数
     * @return 分页结果
     */
    @Transactional(readOnly = true)
    public PageResult<AnalyticsAppView> list(String keyword, Long page, Long size) {
        PageQuery pq = PageQuery.of(page, size);
        long total = appQueryMapper.countApps(keyword);
        if (total == 0) {
            return pq.toResult(0, List.of());
        }
        return pq.toResult(total, appQueryMapper.listApps(keyword, pq.getSize(), pq.getOffset()));
    }

    /**
     * 应用详情；不存在则 404。
     *
     * @param id 应用主键
     * @return 读模型
     */
    @Transactional(readOnly = true)
    public AnalyticsAppView detail(Long id) {
        AnalyticsAppView view = appQueryMapper.findAppById(id);
        if (view == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "应用不存在");
        }
        return view;
    }

    /**
     * 创建应用；编码在未删除范围内唯一。
     *
     * @param request 保存请求
     * @return 创建后的读模型
     */
    @Transactional
    public AnalyticsAppView create(AnalyticsAppSaveRequest request) {
        String code = request.getCode().trim();
        if (appRepository.existsByCodeAndDeleted(code, 0)) {
            throw new BusinessException(ErrorCode.CONFLICT, "应用编码已存在");
        }
        AnalyticsApp app = new AnalyticsApp();
        app.setId(IdGenerator.nextId());
        app.setCode(code);
        app.setName(request.getName().trim());
        app.setRemark(request.getRemark());
        app.setStatus(Boolean.TRUE.equals(request.getStatus()));
        app.setDeleted(0);
        appRepository.saveAndFlush(app);
        return detail(app.getId());
    }

    /**
     * 更新应用；编码在未删除范围内唯一（排除自身）。
     *
     * @param id      应用主键
     * @param request 保存请求
     * @return 更新后的读模型
     */
    @Transactional
    public AnalyticsAppView update(Long id, AnalyticsAppSaveRequest request) {
        AnalyticsApp app = appRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "应用不存在"));
        String code = request.getCode().trim();
        if (appRepository.existsByCodeAndDeletedAndIdNot(code, 0, id)) {
            throw new BusinessException(ErrorCode.CONFLICT, "应用编码已存在");
        }
        app.setCode(code);
        app.setName(request.getName().trim());
        app.setRemark(request.getRemark());
        app.setStatus(Boolean.TRUE.equals(request.getStatus()));
        appRepository.saveAndFlush(app);
        return detail(id);
    }

    /**
     * 逻辑删除应用。
     *
     * @param id 应用主键
     */
    @Transactional
    public void remove(Long id) {
        AnalyticsApp app = appRepository.findByIdAndDeleted(id, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "应用不存在"));
        app.setDeleted(1);
        appRepository.saveAndFlush(app);
    }
}

