package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyEpFacility;
import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.domain.bo.company.CompanyEpFacilityBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业环保设施Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyEpFacilityService extends IServicePlus<CompanyEpFacility, CompanyEpFacilityVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyEpFacilityVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyEpFacilityVo> queryPageList(CompanyEpFacilityBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyEpFacilityVo> queryList(CompanyEpFacilityBo bo);

	/**
	 * 根据新增业务对象插入企业环保设施
	 * @param bo 企业环保设施新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyEpFacilityBo bo);

	/**
	 * 根据编辑业务对象修改企业环保设施
	 * @param bo 企业环保设施编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyEpFacilityBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
