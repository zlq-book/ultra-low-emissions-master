package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanySpecialBo;
import com.park.biz.domain.entity.company.CompanySpecial;
import com.park.biz.domain.vo.company.CompanySpecialVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 企业Service接口
 *
 * @author cdl
 * @date 2024-05-20
 */
public interface ICompanySpecialService extends IServicePlus<CompanySpecial, CompanySpecialVo> {
	/**
	 * 查询单个
	 * @return
	 */
    CompanySpecialVo queryById(Long id);

    /**
	 * 查询详情
	 * @return
	 */
    CompanySpecialVo info(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanySpecialVo> queryPageList(CompanySpecialBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanySpecialVo> queryList(CompanySpecialBo bo);
    /**
     * 全部
     * @return
     */
    List<CompanySpecialVo> all();

	/**
	 * 根据新增业务对象插入企业分级信息
	 * @param bo 企业分级新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanySpecialBo bo);

	/**
	 * 根据编辑业务对象修改企业分级信息
	 * @param bo 企业分级编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanySpecialBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


}
