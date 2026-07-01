package com.park.biz.mapper;

import com.park.biz.domain.entity.drain.DeviceFlowStatistics;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 * @author whl
 * @date 2024-10-5
 */
public interface DeviceFlowStatisticsMapper extends BaseMapperPlus<DeviceFlowStatistics> {
    List<DeviceFlowStatisticsVo> selectMonthlyFlowStatistics(@Param("recordMonth") String recordMonth,
                                                             @Param("companyId") Long companyId);

    List<DeviceFlowStatisticsVo> selectFlowStatisticsByDeviceAndTimeRange(
        @Param("deviceId") Long deviceId,
        @Param("startRecordMonth") String startRecordMonth,
        @Param("endRecordMonth") String endRecordMonth
    );
}
