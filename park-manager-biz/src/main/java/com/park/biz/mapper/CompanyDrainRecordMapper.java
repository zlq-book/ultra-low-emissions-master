package com.park.biz.mapper;

import java.util.List;

import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.entity.company.CompanyDrainRecord;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 企业排水量Mapper接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface CompanyDrainRecordMapper extends BaseMapperPlus<CompanyDrainRecord> {

    List<MonthStatsDto> countMonth(String year);

}
