package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyProject;
import com.park.biz.domain.vo.company.CompanyProjectVo;
import com.park.biz.domain.bo.company.CompanyProjectBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业建设项目Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyProjectService extends IServicePlus<CompanyProject, CompanyProjectVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyProjectVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyProjectVo> queryPageList(CompanyProjectBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyProjectVo> queryList(CompanyProjectBo bo);

	/**
	 * 根据新增业务对象插入企业建设项目
	 * @param bo 企业建设项目新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyProjectBo bo);

	/**
	 * 根据编辑业务对象修改企业建设项目
	 * @param bo 企业建设项目编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyProjectBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
