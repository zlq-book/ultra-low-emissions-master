package com.park.biz.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.park.biz.domain.dto.CompanyWaterRecordDto;
import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.entity.company.CompanyUsewaterRecord;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 企业用水量Mapper接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface CompanyUsewaterRecordMapper extends BaseMapperPlus<CompanyUsewaterRecord> {

    CompanyWaterRecordDto selectCompanyLatestWaterRecord(Long companyId);

    List<MonthStatsDto> countMonth(String year);

    Double sumByCompanyIdAndRecordMonth(@Param("companyId") Long companyId,
        @Param("recordMonth") String recordMonth);

}
