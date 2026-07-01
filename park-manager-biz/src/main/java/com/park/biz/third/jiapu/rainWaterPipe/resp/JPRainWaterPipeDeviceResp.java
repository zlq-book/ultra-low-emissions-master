package com.park.biz.third.jiapu.rainWaterPipe.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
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
public class JPRainWaterPipeDeviceResp {

    /**
     * id
     */
    private Integer id;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编号
     */
    private String deviceNo;

    /**
     * /是否在线 0 否 1 是
     */
    private Integer isLine;

    /**
     * 纬度
     */
    private String lat;

    /**
     * 经度
     */
    private String lng;

    /**
     * 传感器列表 传感器设备列表
     */
    private List<JPRainWaterPipeDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(JPRainWaterPipeDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        JPRainWaterPipeDeviceSensorDataResp pipeSensorDataResp = req.getSensorsList().stream()
            .filter(r -> StringUtils.isNotBlank(r.getUpdateDate()))
            .findAny().orElse(null);
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = pipeSensorDataResp != null ?
            DateUtils.parseDate(pipeSensorDataResp.getUpdateDate()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
        //液位
        JPRainWaterPipeDeviceSensorDataResp waleSensor = req.getSensorsList().stream()
            .filter(r -> RainWaterPipeSensorEnum.HJ_RAINWATER_WALE.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (waleSensor != null && StringUtils.isNotBlank(waleSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.HJ_RAINWATER_WALE.getCode(), SensorUnitEnum.HJ_RAINWATER_WALE.getName(),
                waleSensor.getSensorId(),Double.valueOf(waleSensor.getValue())));
        }
        //电导率
        JPRainWaterPipeDeviceSensorDataResp ecSensor = req.getSensorsList().stream()
            .filter(r -> RainWaterPipeSensorEnum.EC.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (ecSensor != null && StringUtils.isNotBlank(ecSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),
                ecSensor.getSensorId(),Double.valueOf(ecSensor.getValue())));
        }
        //pH
        JPRainWaterPipeDeviceSensorDataResp phSensor = req.getSensorsList().stream()
            .filter(r -> RainWaterPipeSensorEnum.PH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (phSensor != null && StringUtils.isNotBlank(phSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                phSensor.getSensorId(),Double.valueOf(phSensor.getValue())));
        }


        dto.setContentList(contentList);
        return dto;
    }

}
