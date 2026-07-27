package com.omni.scaffolding.modules.analytics.mapper;

import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTopNView;
import com.omni.scaffolding.modules.analytics.dto.report.AnalyticsTrendPointView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * 埋点预聚合读写 Mapper（MyBatis）。
 *
 * <p>对应 XML：{@code classpath:mapper/analytics/AnalyticsRollupQueryMapper.xml}。
 * {@code upsert*} 走主库；{@code sum/list*} 走从库读模型。
 */
@Mapper
public interface AnalyticsRollupQueryMapper {

    /**
     * 小时桶 upsert（Redis 刷盘或补偿写入）。
     *
     * @param id         主键（雪花 ID）
     * @param envId      环境 ID
     * @param eventName  事件名
     * @param bucketHour 小时桶起点（Asia/Shanghai 整点对应的 Instant）
     * @param dimKey     维度键，全量合计时为占位键
     * @param dimValue   维度值
     * @param pv         页面浏览量
     * @param uvApprox   近似独立访客数（HLL）
     */
    void upsertHourly(@Param("id") Long id,
                      @Param("envId") Long envId,
                      @Param("eventName") String eventName,
                      @Param("bucketHour") Instant bucketHour,
                      @Param("dimKey") String dimKey,
                      @Param("dimValue") String dimValue,
                      @Param("pv") long pv,
                      @Param("uvApprox") long uvApprox);

    /**
     * 日桶 upsert（由小时桶汇总或直写）。
     *
     * @param id        主键
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param bucketDay 自然日
     * @param dimKey    维度键
     * @param dimValue  维度值
     * @param pv        页面浏览量
     * @param uvApprox  近似 UV
     */
    void upsertDaily(@Param("id") Long id,
                     @Param("envId") Long envId,
                     @Param("eventName") String eventName,
                     @Param("bucketDay") LocalDate bucketDay,
                     @Param("dimKey") String dimKey,
                     @Param("dimValue") String dimValue,
                     @Param("pv") long pv,
                     @Param("uvApprox") long uvApprox);

    /**
     * 日聚合 PV 合计（指定事件与日期区间）。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param fromDay   起始日（含）
     * @param toDay     结束日（含）
     * @return PV 合计，无数据时为 {@code null}
     */
    Long sumDailyPv(@Param("envId") Long envId,
                    @Param("eventName") String eventName,
                    @Param("fromDay") LocalDate fromDay,
                    @Param("toDay") LocalDate toDay);

    /**
     * 日聚合近似 UV 合计（指定事件与日期区间）。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param fromDay   起始日（含）
     * @param toDay     结束日（含）
     * @return 近似 UV 合计
     */
    Long sumDailyUv(@Param("envId") Long envId,
                    @Param("eventName") String eventName,
                    @Param("fromDay") LocalDate fromDay,
                    @Param("toDay") LocalDate toDay);

    /**
     * 按日趋势序列（PV / 近似 UV）。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param fromDay   起始日
     * @param toDay     结束日
     * @return 趋势点列表
     */
    List<AnalyticsTrendPointView> listDailyTrend(@Param("envId") Long envId,
                                                 @Param("eventName") String eventName,
                                                 @Param("fromDay") LocalDate fromDay,
                                                 @Param("toDay") LocalDate toDay);

    /**
     * 按小时趋势序列（PV / 近似 UV）。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param fromHour  起始小时
     * @param toHour    结束小时
     * @return 趋势点列表
     */
    List<AnalyticsTrendPointView> listHourlyTrend(@Param("envId") Long envId,
                                                  @Param("eventName") String eventName,
                                                  @Param("fromHour") Instant fromHour,
                                                  @Param("toHour") Instant toHour);

    /**
     * 指定维度 TopN（按 PV 降序，小时桶区间）。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param dimKey    维度键
     * @param fromHour  起始小时
     * @param toHour    结束小时
     * @param limit     返回条数上限
     * @return TopN 行列表
     */
    List<AnalyticsTopNView> listDailyTopN(@Param("envId") Long envId,
                                          @Param("eventName") String eventName,
                                          @Param("dimKey") String dimKey,
                                          @Param("fromHour") Instant fromHour,
                                          @Param("toHour") Instant toHour,
                                          @Param("limit") int limit);
}
