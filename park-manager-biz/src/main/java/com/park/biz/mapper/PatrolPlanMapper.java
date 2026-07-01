package com.park.biz.mapper;

import com.park.biz.domain.entity.patrol.PatrolPlan;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 巡检计划管理Mapper接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface PatrolPlanMapper extends BaseMapperPlus<PatrolPlan> {
    /*
     * 获取最大编号
     * @author fanxq
     * @return com.park.biz.domain.entity.patrol.PatrolPlan
     * @exception
     * @date 2023/9/5 15:03
     */
    String selectLastNo();
}
