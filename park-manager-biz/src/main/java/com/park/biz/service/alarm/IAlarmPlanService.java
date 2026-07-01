package com.park.biz.service.alarm;

import com.park.biz.domain.bo.alarm.AlarmPlanBo;
import com.park.biz.domain.entity.alarm.AlarmPlan;
import com.park.biz.domain.vo.alarm.AlarmPlanVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;

/**
 * @ClassName IAlarmPlanService
 * @Description TODO
 * @Author fanxq
 * @Date 2023/10/7 11:06
 * @Version 1.0
 */
public interface IAlarmPlanService extends IServicePlus<AlarmPlan, AlarmPlanVo> {

    /*
     * 新增预警计划
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/8 14:42
     */
    Boolean insertByBo(AlarmPlanBo bo);

    /*
     * 更新预警计划
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/8 14:59
     */
    Boolean updateByBo(AlarmPlanBo bo);

    /*
     * 预警计划列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.alarm.AlarmPlanVo>
     * @exception
     * @date 2023/10/8 16:32
     */
    TableDataInfo<AlarmPlanVo> queryPageList(AlarmPlanBo bo, PageQuery pageQuery);

    /*
     * 预警删除
     * @author fanxq
     * @param ids
     * @param isValid
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/9 13:53
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 根据id获取详情
     * @author fanxq
     * @param id
     * @return com.park.biz.domain.vo.alarm.AlarmPlanVo
     * @exception
     * @date 2023/10/9 15:09
     */
    AlarmPlanVo queryById(Long id);
}
