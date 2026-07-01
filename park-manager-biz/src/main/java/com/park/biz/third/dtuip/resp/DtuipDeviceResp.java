package com.park.biz.third.dtuip.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.DtuipSensorEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.StenchSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 污水零直排-智慧河道-埭溪接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class DtuipDeviceResp {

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
    private List<DtuipDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(DtuipDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        DtuipDeviceSensorDataResp dtuipDeviceSensorDataResp = req.getSensorsList().stream()
            .filter(r -> StringUtils.isNotBlank(r.getUpdateDate()))
            .findAny().orElse(null);
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = dtuipDeviceSensorDataResp != null ?
            DateUtils.parseDate(dtuipDeviceSensorDataResp.getUpdateDate()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
//        //TVOC(空气质量检测器)
//        RainDeviceSensorDataResp tvocSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.TVOC.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (tvocSensor != null && StringUtils.isNotBlank(tvocSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.TVOC.getCode(), SensorUnitEnum.TVOC.getName(), Double.valueOf(tvocSensor.getValue())));
//        }
//
//
//
//        //温度
//        RainDeviceSensorDataResp tempSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.TEMPERATURE.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (tempSensor != null && StringUtils.isNotBlank(tempSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.TEMPERATURE.getCode(), SensorUnitEnum.TEMPERATURE.getName(), Double.valueOf(tempSensor.getValue())));
//        }
//
//
//        //风速
//        RainDeviceSensorDataResp speedSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.WIND_SPEED.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (speedSensor != null && StringUtils.isNotBlank(speedSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.WIND_SPEED.getCode(), SensorUnitEnum.WIND_SPEED.getName(), Double.valueOf(speedSensor.getValue())));
//        }
//
//
//        //风向
//        RainDeviceSensorDataResp direSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.WIND_DIRECTION.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (direSensor != null && StringUtils.isNotBlank(direSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.WIND_DIRECTION.getCode(), SensorUnitEnum.WIND_DIRECTION.getName(), Double.valueOf(direSensor.getValue())));
//        }
//
//
//        //大气压
//        RainDeviceSensorDataResp presSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.TVOC_AIR_PRESSURE.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (presSensor != null && StringUtils.isNotBlank(presSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.TVOC_AIR_PRESSURE.getCode(), SensorUnitEnum.TVOC_AIR_PRESSURE.getName(), Double.valueOf(presSensor.getValue())));
//        }
//
//
//        //相对湿度
//        RainDeviceSensorDataResp humiSensor = req.getSensorsList().stream()
//            .filter(r -> StenchSensorEnum.TVOC_HUMIDITY.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (humiSensor != null && StringUtils.isNotBlank(humiSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.TVOC_HUMIDITY.getCode(), SensorUnitEnum.TVOC_HUMIDITY.getName(), Double.valueOf(humiSensor.getValue())));

        //PH
        //对单设备下的所有传感器数据就行 因子类型匹配
        //通过SensorName 为化学需氧量的 过滤出来
        DtuipDeviceSensorDataResp phSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.PH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        //如果 化学需氧量（cod） 类型不为null，且该传感器的值不为null
        if (phSensor != null && StringUtils.isNotBlank(phSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                //COD code 名称 和传感器值到list中
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                phSensor.getId().toString(), Double.valueOf(phSensor.getValue())));
        }
        //电导率
        DtuipDeviceSensorDataResp ecSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.EC.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (ecSensor != null && StringUtils.isNotBlank(ecSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),
                ecSensor.getId().toString(), Double.valueOf(ecSensor.getValue())));
        }
//        //总磷
//        DtuipDeviceSensorDataResp totalPhosphorSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.TOTAL_PHOSPHOR.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (totalPhosphorSensor != null && StringUtils.isNotBlank(totalPhosphorSensor.getValue())) {
//            contentList.add(new SensorAndValveReportDataContentDto(
//                SensorUnitEnum.TOTAL_PHOSPHOR.getCode(), SensorUnitEnum.TOTAL_PHOSPHOR.getName(),
//                totalPhosphorSensor.getId().toString(), Double.valueOf(totalPhosphorSensor.getValue())));
//        }
//        //总铬
//        DtuipDeviceSensorDataResp totalChromiumSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.TOTAL_CHROMIUM.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (totalChromiumSensor != null && StringUtils.isNotBlank(totalChromiumSensor.getValue())) {
//            contentList.add(new SensorAndValveReportDataContentDto(
//                SensorUnitEnum.TOTAL_CHROMIUM.getCode(), SensorUnitEnum.TOTAL_CHROMIUM.getName(),
//                totalChromiumSensor.getId().toString(), Double.valueOf(totalChromiumSensor.getValue())));
//        }
        //ORP
        DtuipDeviceSensorDataResp orpSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.ORP.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (orpSensor != null && StringUtils.isNotBlank(orpSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.ORP.getCode(), SensorUnitEnum.ORP.getName(),
                orpSensor.getId().toString(),Double.valueOf(orpSensor.getValue())));
        }
        //液位
        DtuipDeviceSensorDataResp waleSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.WALE.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (waleSensor != null && StringUtils.isNotBlank(waleSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WALE.getCode(), SensorUnitEnum.WALE.getName(),
                waleSensor.getId().toString(),Double.valueOf(waleSensor.getValue())));
        }
        //阀门状态
        DtuipDeviceSensorDataResp valveStateSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.VALVE_STATE.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveStateSensor != null && StringUtils.isNotBlank(valveStateSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_STATE.getCode(), SensorUnitEnum.VALVE_STATE.getName(),
                valveStateSensor.getId().toString(), Double.valueOf(valveStateSensor.getSwitcher())));
        }
        //阀门操作
        DtuipDeviceSensorDataResp valveSwitchSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.VALVE_SWITCH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (valveSwitchSensor != null && StringUtils.isNotBlank(valveSwitchSensor.getSwitcher())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.VALVE_SWITCH.getCode(), SensorUnitEnum.VALVE_SWITCH.getName(),
                valveSwitchSensor.getId().toString(),Double.valueOf(valveSwitchSensor.getSwitcher())));
        }
        //园区累计降雨量
        DtuipDeviceSensorDataResp parkRainfallSensor = req.getSensorsList().stream()
            .filter(r -> DtuipSensorEnum.PARK_RAINFALL.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (parkRainfallSensor != null && StringUtils.isNotBlank(parkRainfallSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PARK_RAINFALL.getCode(), SensorUnitEnum.PARK_RAINFALL.getName(),
                parkRainfallSensor.getId().toString(),Double.valueOf(parkRainfallSensor.getValue())));
        }
//
//        //阀门开度
//        RainDeviceSensorDataResp valveOpeningSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.VALVE_OPENING.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (valveOpeningSensor != null && StringUtils.isNotBlank(valveOpeningSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.VALVE_OPENING.getCode(), SensorUnitEnum.VALVE_OPENING.getName(),
//                Double.valueOf(valveOpeningSensor.getSwitcher())));
//        }
//
//        //阀门全开
//        RainDeviceSensorDataResp valveWideOpenSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.VALVE_WIDE_OPEN.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (valveWideOpenSensor != null && StringUtils.isNotBlank(valveWideOpenSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.VALVE_WIDE_OPEN.getCode(), SensorUnitEnum.VALVE_WIDE_OPEN.getName(),
//                Double.valueOf(valveWideOpenSensor.getSwitcher())));
//        }
//
//        //阀门全关
//        RainDeviceSensorDataResp valveFullyClosedSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.VALVE_FULLY_CLOSED.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (valveFullyClosedSensor != null && StringUtils.isNotBlank(valveFullyClosedSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.VALVE_FULLY_CLOSED.getCode(), SensorUnitEnum.VALVE_FULLY_CLOSED.getName(),
//                Double.valueOf(valveFullyClosedSensor.getSwitcher())));
//        }
//
//        //开阀
//        RainDeviceSensorDataResp openValveSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.OPEN_VALVE.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (openValveSensor != null && StringUtils.isNotBlank(openValveSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.OPEN_VALVE.getCode(), SensorUnitEnum.OPEN_VALVE.getName(),
//                Double.valueOf(openValveSensor.getSwitcher())));
//        }
//
//        //关阀
//        RainDeviceSensorDataResp closeValveSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.CLOSE_VALVE.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (closeValveSensor != null && StringUtils.isNotBlank(closeValveSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.CLOSE_VALVE.getCode(), SensorUnitEnum.CLOSE_VALVE.getName(),
//                Double.valueOf(closeValveSensor.getSwitcher())));
//        }
//
//        //停阀
//        RainDeviceSensorDataResp stopValveSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.STOP_VALVE.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (stopValveSensor != null && StringUtils.isNotBlank(stopValveSensor.getSwitcher())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.STOP_VALVE.getCode(), SensorUnitEnum.STOP_VALVE.getName(),
//                Double.valueOf(stopValveSensor.getSwitcher())));
//        }
//        //COD
//        //对单设备下的所有传感器数据就行 因子类型匹配
//        //通过SensorName 为化学需氧量的 过滤出来
//        RainDeviceSensorDataResp codSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.COD.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        //如果 化学需氧量（cod） 类型不为null，且该传感器的值不为null
//        if (codSensor != null && StringUtils.isNotBlank(codSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                //COD code 名称 和传感器值到list中
//                SensorUnitEnum.COD.getCode(), SensorUnitEnum.COD.getName(), Double.valueOf(codSensor.getValue())));
//        }
//        //氨氮
//        RainDeviceSensorDataResp nh3nSensor = req.getSensorsList().stream()
//            .filter(r -> DtuipSensorEnum.NH3N.getName().equals(r.getSensorName()))
//            .findAny().orElse(null);
//        if (nh3nSensor != null && StringUtils.isNotBlank(nh3nSensor.getValue())) {
//            contentList.add(new SensorReportDataContentDto(
//                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(), Double.valueOf(nh3nSensor.getValue())));
//
//
//        }
        dto.setContentList(contentList);
        return dto;
    }

}
