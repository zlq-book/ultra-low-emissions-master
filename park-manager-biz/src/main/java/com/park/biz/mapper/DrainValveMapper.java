package com.park.biz.mapper;

import com.park.biz.domain.entity.valve.DrainValve;
import com.park.biz.third.Upstream.req.AssociatedDeviceDto;
import com.park.biz.third.Upstream.req.ValveMonitorInfoDto;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 智慧排水-阀门设备-阀门变换历史mapper
 *
 * @author whl
 * @date 2023-09-18
 */
public interface DrainValveMapper  extends BaseMapperPlus<DrainValve> {
    Long updateSwitcherByDeviceIdAndValveName(@Param("deviceId") Long deviceId,
                                              @Param("sensorId") String sensorId,
                                                  @Param("valveName") String valveName,
                                                  @Param("switcher") String switcher);

    //阀门监控信息
    List<ValveMonitorInfoDto> getValveOperationLog();

    //企业关联设备信息
    List<AssociatedDeviceDto> getValverelationInfo();
}
