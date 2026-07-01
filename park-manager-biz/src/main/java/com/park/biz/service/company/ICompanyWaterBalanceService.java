package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyWaterBalanceCalculateBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceEditBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceListBo;
import com.park.biz.domain.entity.company.CompanyWaterBalance;
import com.park.biz.domain.vo.company.CompanyWaterBalanceCalculateVo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 企业水平衡Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyWaterBalanceService extends IServicePlus<CompanyWaterBalance, CompanyWaterBalanceVo> {
    /**
     * 根据公司查询水平衡配置
     * @return
     */
    CompanyWaterBalanceVo queryByCompanyId(Long companyId);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyWaterBalanceCalculateVo> queryPageList(CompanyWaterBalanceListBo bo, PageQuery pageQuery);


	/**
	 * 根据编辑业务对象修改企业水平衡
	 * @param bo 企业水平衡编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyWaterBalanceEditBo bo);

    /**
     * 水平衡测算
     * @param bo
     */
    CompanyWaterBalanceCalculateVo waterBalanceCalculate(CompanyWaterBalanceCalculateBo bo);
}
