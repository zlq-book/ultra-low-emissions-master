package com.park.biz.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.entity.company.CompanyWaterBalanceRecord;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 企业水平衡记录Mapper接口
 *
 * @author yz
 * @date 2022-04-05
 */
public interface CompanyWaterBalanceRecordMapper extends BaseMapperPlus<CompanyWaterBalanceRecord> {

    List<MonthStatsDto> countMonth(String year);

    /*
     * 查询某个企业的水平衡列表
     * @author fanxq
     * @param page
     * @param balance
     * @return com.baomidou.mybatisplus.extension.plugins.pagination.Page<com.park.biz.domain.entity.company.CompanyWaterBalance>
     * @exception
     * @date 2023/9/12 10:31
     */
    Page<CompanyWaterBalanceRecordVo> selectPageCompanyWaterBalanceRecordList(@Param("page") Page<CompanyWaterBalanceRecord> page, @Param("balance") CompanyWaterBalanceRecord balance);

    List<CompanyWaterBalanceRecordVo> selectPageCompanyWaterBalanceRecordList(@Param("balance") CompanyWaterBalanceRecord balance);
}
