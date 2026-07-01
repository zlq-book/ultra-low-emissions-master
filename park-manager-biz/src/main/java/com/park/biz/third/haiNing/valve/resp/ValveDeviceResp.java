package com.park.biz.third.haiNing.valve.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.third.haiNing.pipe.resp.PipeDeviceSensorDataResp;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.haiNing.PipeSensorEnum;
import com.park.common.enums.device.haiNing.RiverSensorEnum;
import com.park.common.enums.device.haiNing.ValveSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 海宁-企业雨排口阀门监测 接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class ValveDeviceResp {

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
    private List<ValveDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(ValveDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        ValveDeviceSensorDataResp riverSensorDataResp = req.getSensorsList().stream()
            .filter(r -> StringUtils.isNotBlank(r.getUpdateDate()))
            .findAny().orElse(null);
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = riverSensorDataResp != null ?
            DateUtils.parseDate(riverSensorDataResp.getUpdateDate()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();

        //PH
        ValveDeviceSensorDataResp phSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.PH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (phSensor != null && StringUtils.isNotBlank(phSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                phSensor.getSensorId(),Double.valueOf(phSensor.getValue())));
        }

        //电导率
        ValveDeviceSensorDataResp ecSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.EC.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (ecSensor != null && StringUtils.isNotBlank(ecSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),
                ecSensor.getSensorId(),Double.valueOf(ecSensor.getValue())));
        }

        //ORP
        ValveDeviceSensorDataResp orpSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.ORP.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (orpSensor != null && StringUtils.isNotBlank(orpSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.ORP.getCode(), SensorUnitEnum.ORP.getName(),
                orpSensor.getSensorId(),Double.valueOf(orpSensor.getValue())));
        }

        //液位
        ValveDeviceSensorDataResp waleSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.WALE.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (waleSensor != null && StringUtils.isNotBlank(waleSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WALE.getCode(), SensorUnitEnum.WALE.getName(),
                waleSensor.getSensorId(),Double.valueOf(waleSensor.getValue())));
        }

        //阀门开到位
        ValveDeviceSensorDataResp valveStateOpenSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.VALVE_STATE_OPEN.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveStateOpenSensor != null && StringUtils.isNotBlank(valveStateOpenSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_STATE_OPEN.getCode(), SensorUnitEnum.VALVE_STATE_OPEN.getName(),
                waleSensor.getSensorId(),Double.valueOf(valveStateOpenSensor.getSwitcher())));
        }

        //阀门关到位
        ValveDeviceSensorDataResp valveStateClosedSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.VALVE_STATE_CLOSED.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveStateClosedSensor != null && StringUtils.isNotBlank(valveStateClosedSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_STATE_CLOSED.getCode(), SensorUnitEnum.VALVE_STATE_CLOSED.getName(),
                waleSensor.getSensorId(),Double.valueOf(valveStateClosedSensor.getSwitcher())));
        }

        //阀门开
        ValveDeviceSensorDataResp valveSwitchOpenSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.VALVE_SWITCH_OPEN.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveSwitchOpenSensor != null && StringUtils.isNotBlank(valveSwitchOpenSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_SWITCH_OPEN.getCode(), SensorUnitEnum.VALVE_SWITCH_OPEN.getName(),
                waleSensor.getSensorId(),Double.valueOf(valveSwitchOpenSensor.getSwitcher())));
        }

        //阀门关
        ValveDeviceSensorDataResp valveSwitchClosedSensor = req.getSensorsList().stream()
            .filter(r -> ValveSensorEnum.VALVE_SWITCH_CLOSED.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveSwitchClosedSensor != null && StringUtils.isNotBlank(valveSwitchClosedSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode(), SensorUnitEnum.VALVE_SWITCH_CLOSED.getName(),
                waleSensor.getSensorId(),Double.valueOf(valveSwitchClosedSensor.getSwitcher())));
        }

        dto.setContentList(contentList);
        return dto;
    }

}
