package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyEmergencyPlan;
import com.park.biz.domain.vo.company.CompanyEmergencyPlanVo;
import com.park.biz.domain.bo.company.CompanyEmergencyPlanBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业应急预案Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyEmergencyPlanService extends IServicePlus<CompanyEmergencyPlan, CompanyEmergencyPlanVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyEmergencyPlanVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyEmergencyPlanVo> queryPageList(CompanyEmergencyPlanBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyEmergencyPlanVo> queryList(CompanyEmergencyPlanBo bo);

	/**
	 * 根据新增业务对象插入企业应急预案
	 * @param bo 企业应急预案新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyEmergencyPlanBo bo);

	/**
	 * 根据编辑业务对象修改企业应急预案
	 * @param bo 企业应急预案编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyEmergencyPlanBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
