package com.park.biz.third.haiNing.pipe.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.haiNing.PipeSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 海宁-管网水质监测 接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class PipeDeviceResp {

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
    private List<PipeDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(PipeDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        PipeDeviceSensorDataResp pipeSensorDataResp = req.getSensorsList().stream()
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

        //PH
        //对单设备下的所有传感器数据就行 因子类型匹配
        //通过SensorName 为化学需氧量的 过滤出来
        PipeDeviceSensorDataResp phSensor = req.getSensorsList().stream()
            .filter(r -> PipeSensorEnum.PH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        //如果 化学需氧量（cod） 类型不为null，且该传感器的值不为null
        if (phSensor != null && StringUtils.isNotBlank(phSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                //COD code 名称 和传感器值到list中
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                phSensor.getSensorId(),Double.valueOf(phSensor.getValue())));
        }
        //电导率
        PipeDeviceSensorDataResp ecSensor = req.getSensorsList().stream()
            .filter(r -> PipeSensorEnum.EC.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (ecSensor != null && StringUtils.isNotBlank(ecSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),
                ecSensor.getSensorId(),Double.valueOf(ecSensor.getValue())));
        }
        //液位
        PipeDeviceSensorDataResp waleSensor = req.getSensorsList().stream()
            .filter(r -> PipeSensorEnum.WALE.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (waleSensor != null && StringUtils.isNotBlank(waleSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WALE.getCode(), SensorUnitEnum.WALE.getName(),
                waleSensor.getSensorId(),Double.valueOf(waleSensor.getValue())));
        }

        //水温
        PipeDeviceSensorDataResp waterTempSensor = req.getSensorsList().stream()
            .filter(r -> PipeSensorEnum.WATER_TEMP.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (waterTempSensor != null && StringUtils.isNotBlank(waterTempSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WATER_TEMP.getCode(), SensorUnitEnum.WATER_TEMP.getName(),
                waterTempSensor.getSensorId(),Double.valueOf(waterTempSensor.getValue())));
        }

        dto.setContentList(contentList);
        return dto;
    }

}
