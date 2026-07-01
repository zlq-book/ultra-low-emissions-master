package com.park.activiti.service;

import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.bo.FlAlarmInfoBo;
import com.park.activiti.domain.dto.AlarmStat;
import com.park.activiti.domain.vo.ActivitiNameType;
import com.park.activiti.domain.vo.FlAlarmInfoVo;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 告警信息Service接口
 *
 * @author ruoyi
 * @date 2022-01-18
 */
public interface IFlAlarmInfoService extends IServicePlus<FlAlarmInfo, FlAlarmInfoVo> {
	/**
	 * 查询单个
	 * @return
	 */
	FlAlarmInfoVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<FlAlarmInfoVo> queryPageList(FlAlarmInfoBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<FlAlarmInfoVo> queryList(FlAlarmInfoBo bo);

	/**
	 * 根据新增业务对象插入告警信息
	 * @param bo 告警信息新增业务对象
	 * @return
	 */
	Boolean insertByBo(FlAlarmInfoBo bo);

	/**
	 * 根据编辑业务对象修改告警信息
	 * @param bo 告警信息编辑业务对象
	 * @return
	 */
	Boolean updateByBo(FlAlarmInfoBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    /**
     * 报警月份统计数据
     * @param date   月份时间
     * @return
     */
    AlarmStat stat(Date date);

    /**
     * 告警类别统计
     * @param type  1:7天，2:30天，3:90天
     * @return
     */
    AjaxResult<List<ActivitiNameType>> alarmStat(Integer type);

//    /**
//     * 添加设备告警记录次数
//     * @param alarmId   告警信息id
//     * @param add       添加次数
//     */
//    void addAlarmSize(Integer alarmId,Integer add);
}
