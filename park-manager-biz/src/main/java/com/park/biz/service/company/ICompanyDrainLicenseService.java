package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyDrainLicense;
import com.park.biz.domain.vo.company.CompanyDrainLicenseVo;
import com.park.biz.domain.bo.company.CompanyDrainLicenseBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业排水许可Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyDrainLicenseService extends IServicePlus<CompanyDrainLicense, CompanyDrainLicenseVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyDrainLicenseVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyDrainLicenseVo> queryPageList(CompanyDrainLicenseBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyDrainLicenseVo> queryList(CompanyDrainLicenseBo bo);

	/**
	 * 根据新增业务对象插入企业排水许可
	 * @param bo 企业排水许可新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyDrainLicenseBo bo);

	/**
	 * 根据编辑业务对象修改企业排水许可
	 * @param bo 企业排水许可编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyDrainLicenseBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
