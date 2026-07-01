package com.park.activiti.service;

import com.park.activiti.domain.WorkflowFormdata;
import com.park.activiti.domain.bo.WorkflowFormdataBo;
import com.park.activiti.domain.vo.WorkflowFormdataVo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 动态单Service接口
 *
 * @author wenweijing
 * @date 2022-01-18
 */
public interface IWorkflowFormdataService extends IServicePlus<WorkflowFormdata, WorkflowFormdataVo> {
	/**
	 * 查询单个
	 * @return
	 */
	WorkflowFormdataVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<WorkflowFormdataVo> queryPageList(WorkflowFormdataBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<WorkflowFormdataVo> queryList(WorkflowFormdataBo bo);

	/**
	 * 根据新增业务对象插入动态单
	 * @param bo 动态单新增业务对象
	 * @return
	 */
	Boolean insertByBo(WorkflowFormdataBo bo);

	/**
	 * 根据编辑业务对象修改动态单
	 * @param bo 动态单编辑业务对象
	 * @return
	 */
	Boolean updateByBo(WorkflowFormdataBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
