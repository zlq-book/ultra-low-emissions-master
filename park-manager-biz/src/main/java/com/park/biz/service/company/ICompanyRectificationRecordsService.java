package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyRectificationRecordsBo;
import com.park.biz.domain.entity.company.CompanyRectificationRecords;
import com.park.biz.domain.vo.company.CompanyRectificationRecordsVo;
import com.park.common.core.mybatisplus.core.IServicePlus;

import java.util.Collection;
import java.util.List;

/**
 * 企业Service接口
 *
 * @author cdl
 * @date 2024-05-20
 */
public interface ICompanyRectificationRecordsService extends IServicePlus<CompanyRectificationRecords, CompanyRectificationRecordsVo> {
	/**
	 * 查询单个
	 * @return
	 */
    CompanyRectificationRecordsVo queryById(Long id);
    /**
	 * 根据问题id或者专项整治id查询整改记录
	 * @return
	 */
    List<CompanyRectificationRecordsVo> queryByIndexId(Long id,int index);

    /**
	 * 查询详情
	 * @return
	 */
    CompanyRectificationRecordsVo info(Long id);

	/**
	 * 查询列表
	 */
//    TableDataInfo<CompanyRectificationRecordsSummaryVo> queryPageList(CompanyRectificationRecordsBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyRectificationRecordsVo> queryList(CompanyRectificationRecordsBo bo);
    /**
     * 全部
     * @return
     */
    List<CompanyRectificationRecordsVo> all();

	/**
	 * 根据新增业务对象插入整改记录信息
	 * @param bo 企业分级整改记录对象
	 * @return
	 */
	Boolean insertByBo(CompanyRectificationRecordsBo bo);

	/**
	 * 根据编辑业务对象修改企业分级整改记录信息
	 * @param bo 企业分级编辑业整改记录务对象
	 * @return
	 */
	Boolean updateByBo(CompanyRectificationRecordsBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


}
