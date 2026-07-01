package com.park.activiti.service;

import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.bo.FlAlarmUserHandleBo;
import com.park.activiti.domain.vo.FlAlarmUserHandleVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 告警信息用户处理数据Service接口
 *
 * @author wenweijing
 * @date 2022-01-18
 */
public interface IFlAlarmUserHandleService extends IServicePlus<FlAlarmUserHandle, FlAlarmUserHandleVo> {
	/**
	 * 查询单个
	 * @return
	 */
	FlAlarmUserHandleVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<FlAlarmUserHandleVo> queryPageList(FlAlarmUserHandleBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<FlAlarmUserHandleVo> queryList(FlAlarmUserHandleBo bo);

	/**
	 * 根据新增业务对象插入告警信息用户处理数据
	 * @param bo 告警信息用户处理数据新增业务对象
	 * @return
	 */
	Boolean insertByBo(FlAlarmUserHandleBo bo);

	/**
	 * 根据编辑业务对象修改告警信息用户处理数据
	 * @param bo 告警信息用户处理数据编辑业务对象
	 * @return
	 */
	Boolean updateByBo(FlAlarmUserHandleBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
