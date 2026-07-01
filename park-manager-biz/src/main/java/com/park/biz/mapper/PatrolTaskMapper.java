package com.park.biz.mapper;

import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.entity.patrol.PatrolTask;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 巡检任务管理Mapper接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface PatrolTaskMapper extends BaseMapperPlus<PatrolTask> {


    public List<MonthStatsDto> countMonthPatrolTask();

    List<PatrolTask> getList24();
}
