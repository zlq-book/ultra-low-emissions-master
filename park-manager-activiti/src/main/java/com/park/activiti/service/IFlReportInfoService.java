package com.park.activiti.service;

import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.bo.FlReportInfoBo;
import com.park.activiti.domain.dto.ProblemStat;
import com.park.activiti.domain.vo.FlReportInfoVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 问题上报Service接口
 *
 * @author wenweijing
 * @date 2022-01-18
 */
public interface IFlReportInfoService extends IServicePlus<FlReportInfo, FlReportInfoVo> {
	/**
	 * 查询单个
	 * @return
	 */
	FlReportInfoVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<FlReportInfoVo> queryPageList(FlReportInfoBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<FlReportInfoVo> queryList(FlReportInfoBo bo);

	/**
	 * 根据新增业务对象插入问题上报
	 * @param bo 问题上报新增业务对象
	 * @return
	 */
	Boolean insertByBo(FlReportInfoBo bo);

	/**
	 * 根据编辑业务对象修改问题上报
	 * @param bo 问题上报编辑业务对象
	 * @return
	 */
	Boolean updateByBo(FlReportInfoBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    /**
     * 问题上报月份统计数据
     * @param date   月份时间
     * @return
     */
    ProblemStat stat(Date date);
}
