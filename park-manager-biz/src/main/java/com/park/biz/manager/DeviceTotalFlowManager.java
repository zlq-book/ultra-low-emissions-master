package com.park.biz.manager;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.dto.DeviceTotalFlowDataDto;
import com.park.biz.domain.entity.drain.DeviceFlowStatistics;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.mapper.DeviceFlowStatisticsMapper;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @Description: 设备数据处理
 * @Author: 王海林
 * @Date: 2024/12/5
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceTotalFlowManager {
    private final DrainDeviceMapper drainDeviceMapper;
    private final DeviceFlowStatisticsMapper deviceFlowStatisticsMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;


    private final InfluxDbManager influxDbManager;

    /**
     * 累计流量数据同步策略
     */
    public void syncDeviceTotalFlowTodayData(){
        //累计流量设备统计
        List<DrainDevice> drainDevices = drainDeviceMapper.selectList(Wrappers.<DrainDevice>query().lambda()
            .in(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_SewagePipe.getCode(), DeviceTypeEnum.JiaPu_Rainfall.getCode())
            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()));
        if (!drainDevices.isEmpty()){
            drainDevices.forEach(device -> {
                List<DeviceTotalFlowDataDto> flowDataDtoList = influxDbManager.deviceTotalFlowDataList(device.getId());
                if (!flowDataDtoList.isEmpty()){
                    DeviceTotalFlowDataDto totalFlowStart = flowDataDtoList.get(0);
                    DeviceTotalFlowDataDto totalFlowEnd = flowDataDtoList.get(flowDataDtoList.size() - 1);
                    //该设备当日累计流量
                    DeviceFlowStatistics flowStatistics = new DeviceFlowStatistics();
                    flowStatistics.setDeviceId(device.getId());
                    flowStatistics.setDeviceName(device.getDeviceName());
                    //查询设备已有关联的企业数据
                    DrainDeviceRelation relation = drainDeviceRelationMapper.selectOne(
                        Wrappers.<DrainDeviceRelation>query().lambda()
                            .eq(DrainDeviceRelation::getDeviceId, device.getId())
                            .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                            .eq(DrainDeviceRelation::getDelFlag, 0));
                    if (Objects.nonNull(relation)){
                        flowStatistics.setCompanyId(relation.getTargetId());
                        flowStatistics.setCompanyName(relation.getTargetName());
                    }
                    if (totalFlowStart != null &&
                    totalFlowEnd != null &&
                    totalFlowStart.getTotal_rate() != null &&
                    totalFlowEnd.getTotal_rate() != null){
                        double v = totalFlowEnd.getTotal_rate() - totalFlowStart.getTotal_rate();
                        if(v > 0){
                            flowStatistics.setTotalRate(totalFlowEnd.getTotal_rate() - totalFlowStart.getTotal_rate());
                            deviceFlowStatisticsMapper.insert(flowStatistics);
                        }
                    }
                }
            });
        }
    }
}
