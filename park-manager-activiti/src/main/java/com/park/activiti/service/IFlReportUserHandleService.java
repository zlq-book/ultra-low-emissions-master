package com.park.activiti.service;

import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.bo.FlReportUserHandleBo;
import com.park.activiti.domain.vo.FlReportUserHandleVo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 问题上报用户处理数据Service接口
 *
 * @author wneweijing
 * @date 2022-01-18
 */
public interface IFlReportUserHandleService extends IServicePlus<FlReportUserHandle, FlReportUserHandleVo> {
	/**
	 * 查询单个
	 * @return
	 */
	FlReportUserHandleVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<FlReportUserHandleVo> queryPageList(FlReportUserHandleBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<FlReportUserHandleVo> queryList(FlReportUserHandleBo bo);

	/**
	 * 根据新增业务对象插入问题上报用户处理数据
	 * @param bo 问题上报用户处理数据新增业务对象
	 * @return
	 */
	Boolean insertByBo(FlReportUserHandleBo bo);

	/**
	 * 根据编辑业务对象修改问题上报用户处理数据
	 * @param bo 问题上报用户处理数据编辑业务对象
	 * @return
	 */
	Boolean updateByBo(FlReportUserHandleBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 查询上报数据列表
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<FlReportUserHandleVo> reportList(FlReportUserHandleBo bo, PageQuery pageQuery);
}
