package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyEpAcceptance;
import com.park.biz.domain.vo.company.CompanyEpAcceptanceVo;
import com.park.biz.domain.bo.company.CompanyEpAcceptanceBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业环保验收Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyEpAcceptanceService extends IServicePlus<CompanyEpAcceptance, CompanyEpAcceptanceVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyEpAcceptanceVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyEpAcceptanceVo> queryPageList(CompanyEpAcceptanceBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyEpAcceptanceVo> queryList(CompanyEpAcceptanceBo bo);

	/**
	 * 根据新增业务对象插入企业环保验收
	 * @param bo 企业环保验收新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyEpAcceptanceBo bo);

	/**
	 * 根据编辑业务对象修改企业环保验收
	 * @param bo 企业环保验收编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyEpAcceptanceBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
