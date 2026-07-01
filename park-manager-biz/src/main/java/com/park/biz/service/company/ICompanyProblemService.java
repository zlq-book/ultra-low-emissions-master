package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyProblemBo;
import com.park.biz.domain.entity.company.CompanyProblem;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 企业Service接口
 *
 * @author cdl
 * @date 2024-05-28
 */
public interface ICompanyProblemService extends IServicePlus<CompanyProblem, CompanyProblemVo> {
	/**
	 * 查询单个
	 * @return
	 */
    CompanyProblemVo queryById(Long id);

    /**
	 * 查询详情
	 * @return
	 */
    CompanyProblemVo info(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyProblemVo> queryPageList(CompanyProblemBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyProblemVo> queryList(CompanyProblemBo bo);
    /**
     * 全部
     * @return
     */
    List<CompanyProblemVo> all();

	/**
	 * 根据新增业务对象插入企业分级信息
	 * @param bo 企业分级新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyProblemBo bo);

	/**
	 * 根据编辑业务对象修改企业分级信息
	 * @param bo 企业分级编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyProblemBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 按公司id查询
     * @return
     */
    List<CompanyProblemVo> queryByCompanyId(Long id);


}
