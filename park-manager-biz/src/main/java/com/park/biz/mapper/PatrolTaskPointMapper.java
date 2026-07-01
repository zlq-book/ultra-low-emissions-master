package com.park.biz.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.mobile.PatrolUserTaskPointBo;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 巡检任务点位Mapper接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface PatrolTaskPointMapper extends BaseMapperPlus<PatrolTaskPoint> {

    /**
     * 分页查询用户巡检任务点位列表
     */
    Page<PatrolTaskPointVo> selectPageUserTaskPointList(@Param("page") Page<PatrolTaskPoint> page,
        @Param("bo") PatrolUserTaskPointBo bo);

    /**
     * 查询用户巡检任务点位数量
     */
    Integer countUserTaskPointList(@Param("bo") PatrolUserTaskPointBo bo);

    /*
     * 获取最近12月的巡检次数
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/9/14 16:27
     */
    List<NameValue> getLast12MonthsTaskData();

    /*
     * 本年巡检次数
     * @author fanxq
     * @return java.lang.Integer
     * @exception
     * @date 2023/9/15 13:53
     */
    Integer getTaskThisYear();

    /*
     * 累计巡检次数
     * @author fanxq
     * @return java.lang.Integer
     * @exception
     * @date 2023/9/15 13:53
     */
    Integer getTaskAll();

    /**
     * 分页查询用户巡检任务点位列表（根据点位编号分组）
     */
    Page<PointVo> selectPageUserTaskPointListGroupPointNo(@Param("page") Page<PatrolTaskPoint> page,
        @Param("bo") PatrolUserTaskPointBo bo);

}
