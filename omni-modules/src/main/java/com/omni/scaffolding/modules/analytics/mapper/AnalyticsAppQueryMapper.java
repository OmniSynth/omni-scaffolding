package com.omni.scaffolding.modules.analytics.mapper;

import com.omni.scaffolding.modules.analytics.dto.app.AnalyticsAppView;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsAppKeyView;
import com.omni.scaffolding.modules.analytics.dto.env.AnalyticsEnvView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 埋点应用/环境复杂读 Mapper（MyBatis）。
 *
 * <p>对应 XML：{@code classpath:mapper/analytics/AnalyticsAppQueryMapper.xml}。
 * 主表写入走 JPA；本接口负责分页列表、环境树与开放客户端绑定明细。
 */
@Mapper
public interface AnalyticsAppQueryMapper {

    /**
     * 应用总数；{@code keyword} 模糊匹配编码或名称。
     *
     * @param keyword 可选，匹配编码 / 名称
     * @return 总数
     */
    long countApps(@Param("keyword") String keyword);

    /**
     * 应用分页列表，含环境下数量统计。
     *
     * @param keyword 可选，匹配编码 / 名称
     * @param limit   每页条数
     * @param offset  偏移量
     * @return 读模型列表
     */
    List<AnalyticsAppView> listApps(@Param("keyword") String keyword,
                                    @Param("limit") long limit,
                                    @Param("offset") long offset);

    /**
     * 按应用 ID 查询读模型；不存在或已删除返回 {@code null}。
     *
     * @param id 应用主键
     * @return 读模型
     */
    AnalyticsAppView findAppById(@Param("id") Long id);

    /**
     * 列出应用下全部环境（不含绑定明细）。
     *
     * @param appId 应用 ID
     * @return 环境读模型列表
     */
    List<AnalyticsEnvView> listEnvsByAppId(@Param("appId") Long appId);

    /**
     * 按环境 ID 查询读模型。
     *
     * @param envId 环境 ID
     * @return 环境读模型
     */
    AnalyticsEnvView findEnvById(@Param("envId") Long envId);

    /**
     * 列出环境下绑定的开放客户端（含客户端名称与 AccessKey）。
     *
     * @param envId 环境 ID
     * @return 绑定读模型列表
     */
    List<AnalyticsAppKeyView> listKeysByEnvId(@Param("envId") Long envId);
}
