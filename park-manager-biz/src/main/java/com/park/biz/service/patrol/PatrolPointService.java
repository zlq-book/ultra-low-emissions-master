package com.park.biz.service.patrol;

import com.park.biz.domain.bo.mobile.PatrolFinishBo;
import com.park.biz.domain.bo.mobile.PatrolPointIsInRangeBo;
import com.park.biz.domain.bo.mobile.PatrolStartBo;
import com.park.biz.domain.bo.mobile.PatrolUserTaskPointBo;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;

/**
 * 巡检点位Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface PatrolPointService {

    /**
     * 获取巡检用户任务点位列表
     */
    TableDataInfo<PatrolTaskPointVo> userTaskPointList(PatrolUserTaskPointBo bo, PageQuery pageQuery);

    /**
     * 获取巡检用户任务点位详情
     */
    PatrolTaskPointVo userTaskPointInfo(Long id);

    /**
     * 获取巡检任务详情（包含点位信息）
     */
    PatrolTaskVo taskPointInfo(Long id);

    /**
     * 获取巡检点位列表
     */
    TableDataInfo<PointVo> pointList( String searchValue,Long patrolCompanyId, Integer pointType,
        PageQuery pageQuery);

    /**
     * 是否处于点位范围内
     */
    Boolean isInPointRange(PatrolPointIsInRangeBo bo);

    /**
     * 开始巡检
     */
    PatrolTaskPointVo startPatrol(PatrolStartBo bo);


    /**
     * 完成任务巡检
     */
    Boolean finishPatrolTask(Long id);
    /**
     * 完成巡检
     */
    Long finishPatrol(PatrolFinishBo bo);

    /**
     * 获取巡检用户点位列表
     */
    TableDataInfo<PointVo> userPointList(PageQuery pageQuery);

}
