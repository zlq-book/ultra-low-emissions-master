package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyGradedRulesBo;
import com.park.biz.domain.entity.company.CompanyGradedRules;
import com.park.biz.domain.vo.company.CompanyGradedRulesSummaryVo;
import com.park.biz.domain.vo.company.CompanyGradedRulesVo;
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
public interface ICompanyGradedRulesService extends IServicePlus<CompanyGradedRules, CompanyGradedRulesVo> {
	/**
	 * 查询单个
	 * @return
	 */
    CompanyGradedRulesVo queryById(Long id);

    /**
	 * 查询详情
	 * @return
	 */
    CompanyGradedRulesVo info(Long id);

	/**
	 * 查询列表
	 */
//    TableDataInfo<CompanyGradedRulesSummaryVo> queryPageList(CompanyGradedRulesBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyGradedRulesSummaryVo> queryList(CompanyGradedRulesBo bo);
    /**
     * 全部
     * @return
     */
    List<CompanyGradedRulesSummaryVo> all();

	/**
	 * 根据新增业务对象插入企业分级信息
	 * @param bo 企业分级新增业务对象
	 * @return
	 */
	Boolean insertByBo(List<CompanyGradedRulesBo> bo);

	/**
	 * 根据编辑业务对象修改企业分级信息
	 * @param bo 企业分级编辑业务对象
	 * @return
	 */
	Boolean updateByBo(List<CompanyGradedRulesSummaryVo> bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


}
