package com.omni.scaffolding.modules.system.mapper;

import com.omni.scaffolding.modules.system.dto.log.SlowSqlLogView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 慢 SQL 日志查询 Mapper。
 *
 * <p>对应 XML：{@code classpath:mapper/system/SysSlowSqlLogQueryMapper.xml}。
 */
@Mapper
public interface SysSlowSqlLogQueryMapper {

    /**
     * 条件统计。
     */
    long count(@Param("keyword") String keyword,
               @Param("minCostMs") Long minCostMs,
               @Param("datasource") String datasource);

    /**
     * 条件分页，按时间倒序。
     */
    List<SlowSqlLogView> search(@Param("keyword") String keyword,
                                @Param("minCostMs") Long minCostMs,
                                @Param("datasource") String datasource,
                                @Param("limit") long limit,
                                @Param("offset") long offset);

    /**
     * 按主键查详情。
     */
    SlowSqlLogView findById(@Param("id") Long id);

    /**
     * 按主键删除。
     */
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除。
     */
    int deleteByIds(@Param("ids") List<Long> ids);
}
