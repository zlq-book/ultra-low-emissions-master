package com.park.biz.third.jiapu.henLanYun.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeDeviceSensorDataResp;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.jiapu.HLYSensorEnum;
import com.park.common.enums.device.jiapu.RainWaterPipeSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 夹浦 接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class HLYDeviceResp {

    /**
     * 设备名称
     */
    private String devName;

    /**
     * 设备编号
     */
    private String devGId;

    /**
     * 设备状态
     */
    private String devStatus;

    /**
     * 创建时间
     */
    private String devCreateTime;

    /**
     * 总在线时长 LONG时间型
     */
    private String totalOnlineTime;

    /**
     * 总离线时长 LONG时间型
     */
    private String totalOfflineTime;

    /**
     * 最近在线时长
     */
    private String lastOnlineTime;

    /**
     * 最近离线时间
     */
    private String lastOfflineTime;


    /**
     * 传感器列表 传感器设备列表
     */
    private List<HLYDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(HLYDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDevGId();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        HLYDeviceSensorDataResp hlySensorDataResp = req.getSensorsList().stream()
            .filter(r -> StringUtils.isNotBlank(r.getCheckDataName()))
            .findAny().orElse(null);
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = hlySensorDataResp != null ?
            DateUtils.parseDate(hlySensorDataResp.getCheckTime()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
        //氨氮
        HLYDeviceSensorDataResp nh3nSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.NH3N.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (nh3nSensor != null && StringUtils.isNotBlank(nh3nSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(),
                null,Double.valueOf(nh3nSensor.getCheckDataValue())));
        }
        //总磷
        HLYDeviceSensorDataResp total_phosphorSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.TOTAL_PHOSPHOR.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (total_phosphorSensor != null && StringUtils.isNotBlank(total_phosphorSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_PHOSPHOR.getCode(), SensorUnitEnum.TOTAL_PHOSPHOR.getName(),
                null,Double.valueOf(total_phosphorSensor.getCheckDataValue())));
        }
        //CODMn
        HLYDeviceSensorDataResp codmnSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.CODMN.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (codmnSensor != null && StringUtils.isNotBlank(codmnSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.CODMN.getCode(), SensorUnitEnum.CODMN.getName(),
                null,Double.valueOf(codmnSensor.getCheckDataValue())));
        }
        //水温
        HLYDeviceSensorDataResp water_tempSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.WATER_TEMP.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (water_tempSensor != null && StringUtils.isNotBlank(water_tempSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WATER_TEMP.getCode(), SensorUnitEnum.WATER_TEMP.getName(),
                null,Double.valueOf(water_tempSensor.getCheckDataValue())));
        }
        //pH
        HLYDeviceSensorDataResp phSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.PH.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (phSensor != null && StringUtils.isNotBlank(phSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                null,Double.valueOf(phSensor.getCheckDataValue())));
        }
        //溶解氧
        HLYDeviceSensorDataResp dioSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.DIO.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (dioSensor != null && StringUtils.isNotBlank(dioSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.DIO.getCode(), SensorUnitEnum.DIO.getName(),
                null,Double.valueOf(dioSensor.getCheckDataValue())));
        }
        //悬浮物
        HLYDeviceSensorDataResp sestonSensor = req.getSensorsList().stream()
            .filter(r -> HLYSensorEnum.SESTON.getName().equals(r.getCheckDataName()))
            .findAny().orElse(null);
        if (sestonSensor != null && StringUtils.isNotBlank(sestonSensor.getCheckDataValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.SESTON.getCode(), SensorUnitEnum.SESTON.getName(),
                null,Double.valueOf(sestonSensor.getCheckDataValue())));
        }


        dto.setContentList(contentList);
        return dto;
    }

}
