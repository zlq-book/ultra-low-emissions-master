package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.vo.company.CompanyAllVo;
import com.park.biz.domain.vo.company.CompanyAreaVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 企业Service接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface ICompanyService extends IServicePlus<Company, CompanyVo> {
	/**
	 * 查询单个
	 * @return
	 */
	CompanyVo queryById(Long id);

    /**
	 * 查询详情
	 * @return
	 */
	CompanyVo info(Long id);

    /**
     * 查询企业详情
     */
	CompanyVo queryInfoByCreditCode(String creditCode);

	/**
	 * 查询列表
	 */
    TableDataInfo<CompanyVo> queryPageList(CompanyBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<CompanyVo> queryList(CompanyBo bo);

	/**
	 * 根据新增业务对象插入企业
	 * @param bo 企业新增业务对象
	 * @return
	 */
	Boolean insertByBo(CompanyBo bo);

	/**
	 * 根据编辑业务对象修改企业
	 * @param bo 企业编辑业务对象
	 * @return
	 */
	Boolean updateByBo(CompanyBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 全部
     * @return
     */
    List<CompanyAllVo> all();

    /**
     * 获取企业环保码信息
     * @param id
     * @return
     */
    CompanyGradedVo hbsInfo(Long id);

    /*
     * 获取所有企业区域
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.company.CompanyAreaVo>
     * @exception
     * @date 2023/10/12 16:22
     */
    List<CompanyAreaVo> getAllArea();
    /*
     * 获取所有企业区域(只有id和名称)
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.company.CompanyAreaVo>
     * @exception
     * @date 2023/10/13 9:44
     */
    List<CompanyAreaVo> getAreaNameAll();
}
