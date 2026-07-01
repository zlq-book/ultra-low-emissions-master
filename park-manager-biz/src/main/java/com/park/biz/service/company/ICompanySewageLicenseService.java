package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanySewageLicense;
import com.park.biz.domain.vo.company.CompanySewageLicenseVo;
import com.park.biz.domain.bo.company.CompanySewageLicenseBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业排污许可Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanySewageLicenseService extends IServicePlus<CompanySewageLicense, CompanySewageLicenseVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanySewageLicenseVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanySewageLicenseVo> queryPageList(CompanySewageLicenseBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanySewageLicenseVo> queryList(CompanySewageLicenseBo bo);

	/**
	 * 根据新增业务对象插入企业排污许可
	 * @param bo 企业排污许可新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanySewageLicenseBo bo);

	/**
	 * 根据编辑业务对象修改企业排污许可
	 * @param bo 企业排污许可编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanySewageLicenseBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
