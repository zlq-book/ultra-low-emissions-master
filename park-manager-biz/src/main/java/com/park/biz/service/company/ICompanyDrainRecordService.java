package com.park.biz.service.company;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.company.CompanyDrainRecordBo;
import com.park.biz.domain.entity.company.CompanyDrainRecord;
import com.park.biz.domain.vo.company.CompanyDrainRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterTrendVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 企业排水量Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyDrainRecordService extends IServicePlus<CompanyDrainRecord, CompanyDrainRecordVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyDrainRecordVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyDrainRecordVo> queryPageList(CompanyDrainRecordBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyDrainRecordVo> queryList(CompanyDrainRecordBo bo);

	/**
	 * 根据新增业务对象插入企业排水量
	 * @param bo 企业排水量新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyDrainRecordBo bo);

	/**
	 * 根据编辑业务对象修改企业排水量
	 * @param bo 企业排水量编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyDrainRecordBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 排水趋势
     * @return
     */
    List<CompanyWaterTrendVo> drainTrend(CompanyDrainRecordBo bo);
}
