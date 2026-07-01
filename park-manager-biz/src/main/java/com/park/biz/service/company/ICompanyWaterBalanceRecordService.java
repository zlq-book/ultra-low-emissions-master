package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyWaterBalanceRecordBo;
import com.park.biz.domain.entity.company.CompanyWaterBalanceRecord;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 企业水平衡记录Service接口
 *
 * @author yz
 * @date 2022-04-05
 */
public interface ICompanyWaterBalanceRecordService
    extends IServicePlus<CompanyWaterBalanceRecord, CompanyWaterBalanceRecordVo> {
    /**
     * 查询单个
     *
     * @return
     */
    CompanyWaterBalanceRecordVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<CompanyWaterBalanceRecordVo> queryPageList(CompanyWaterBalanceRecordBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<CompanyWaterBalanceRecordVo> queryList(CompanyWaterBalanceRecordBo bo);

    /**
     * 根据新增业务对象插入企业水平衡记录
     *
     * @param bo 企业水平衡记录新增业务对象
     * @return
     */
    Boolean insertByBo(CompanyWaterBalanceRecordBo bo);

    /**
     * 根据编辑业务对象修改企业水平衡记录
     *
     * @param bo 企业水平衡记录编辑业务对象
     * @return
     */
    Boolean updateByBo(CompanyWaterBalanceRecordBo bo);

    /**
     * 校验并删除数据
     *
     * @param ids     主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 水平衡列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo>
     * @exception
     * @date 2023/9/12 11:24
     */
    TableDataInfo<CompanyWaterBalanceRecordVo> selectPageCompanyWaterBalanceRecordList(CompanyWaterBalanceRecordBo bo, PageQuery pageQuery);

    /*
     * 水平衡列表
     * @author fanxq
     * @param bo
     * @return java.util.List<com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo>
     * @exception
     * @date 2023/9/12 14:08
     */
    List<CompanyWaterBalanceRecordVo> queryCompanyWaterBalanceRecordList(CompanyWaterBalanceRecordBo bo);
}
