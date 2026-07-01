package com.park.biz.service.drain;

import com.park.biz.domain.bo.drain.DeviceTotalFlowDataBo;
import com.park.biz.domain.entity.drain.DeviceFlowStatistics;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsChartVo;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 智慧排水-流量统计-排水设施智慧化感知抽象Service接口
 *
 * @author whl
 * @date 2024-12-05
 */
public interface IDeviceFlowStatisticsService extends IServicePlus<DeviceFlowStatistics, DeviceFlowStatistics> {
    TableDataInfo<DeviceFlowStatisticsVo> queryPageList(DeviceTotalFlowDataBo bo, PageQuery pageQuery);
    TableDataInfo<DeviceFlowStatisticsVo> selectFlowStatisticsByDeviceAndTimeRange(DeviceTotalFlowDataBo bo, PageQuery pageQuery);
    DeviceFlowStatisticsChartVo selectFlowStatisticsByDeviceAndTimeRangeChart(DeviceTotalFlowDataBo bo, PageQuery pageQuery);
}
