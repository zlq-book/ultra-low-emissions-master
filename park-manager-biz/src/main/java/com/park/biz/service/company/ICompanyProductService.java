package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyProduct;
import com.park.biz.domain.vo.company.CompanyProductVo;
import com.park.biz.domain.bo.company.CompanyProductBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业生产信息Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyProductService extends IServicePlus<CompanyProduct, CompanyProductVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyProductVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyProductVo> queryPageList(CompanyProductBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyProductVo> queryList(CompanyProductBo bo);

	/**
	 * 根据新增业务对象插入企业生产信息
	 * @param bo 企业生产信息新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyProductBo bo);

	/**
	 * 根据编辑业务对象修改企业生产信息
	 * @param bo 企业生产信息编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyProductBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
