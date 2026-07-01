package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanySewage;
import com.park.biz.domain.vo.company.CompanySewageVo;
import com.park.biz.domain.bo.company.CompanySewageBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业排污信息Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanySewageService extends IServicePlus<CompanySewage, CompanySewageVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanySewageVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanySewageVo> queryPageList(CompanySewageBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanySewageVo> queryList(CompanySewageBo bo);

	/**
	 * 根据新增业务对象插入企业排污信息
	 * @param bo 企业排污信息新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanySewageBo bo);

	/**
	 * 根据编辑业务对象修改企业排污信息
	 * @param bo 企业排污信息编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanySewageBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
