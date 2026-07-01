package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyGradedBo;
import com.park.biz.domain.entity.company.CompanyGraded;
import com.park.biz.domain.vo.alarm.AlarmTypeNumVo;
import com.park.biz.domain.vo.company.CompanyGradedLevelNumVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.domain.PageQuery;


import java.util.Collection;
import java.util.List;

/**
 * 企业Service接口
 *
 * @author cdl
 * @date 2024-05-20
 */
public interface ICompanyGradedService extends IServicePlus<CompanyGraded, CompanyGradedVo> {
	/**
	 * 查询单个
	 * @return
	 */
    CompanyGradedVo queryById(Long id);

    /**
	 * 查询详情
	 * @return
	 */
    CompanyGradedVo info(Long id);

    /**
	 * 根据公司id查询详情
	 * @return
	 */
    CompanyGraded queryByCompanyId(Long id);


	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyGradedVo> queryPageList(CompanyGradedBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyGradedVo> queryList(CompanyGradedBo bo);
    /**
     * 全部
     * @return
     */
    List<CompanyGradedVo> all();

	/**
	 * 根据新增业务对象插入企业分级信息
	 * @param bo 企业分级新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyGradedBo bo);

	/**
	 * 根据编辑业务对象修改企业分级信息
	 * @param bo 企业分级编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyGradedBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<CompanyGradedLevelNumVo> getCompanyGradedNums();


}
