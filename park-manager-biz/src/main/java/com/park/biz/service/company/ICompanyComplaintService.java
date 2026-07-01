package com.park.biz.service.company;

import com.park.biz.domain.entity.company.CompanyComplaint;
import com.park.biz.domain.vo.company.CompanyComplaintVo;
import com.park.biz.domain.bo.company.CompanyComplaintBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业信访投诉Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyComplaintService extends IServicePlus<CompanyComplaint, CompanyComplaintVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyComplaintVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyComplaintVo> queryPageList(CompanyComplaintBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyComplaintVo> queryList(CompanyComplaintBo bo);

	/**
	 * 根据新增业务对象插入企业信访投诉
	 * @param bo 企业信访投诉新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyComplaintBo bo);

	/**
	 * 根据编辑业务对象修改企业信访投诉
	 * @param bo 企业信访投诉编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyComplaintBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
