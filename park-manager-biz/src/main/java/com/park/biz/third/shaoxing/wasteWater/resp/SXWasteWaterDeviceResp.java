package com.park.biz.third.shaoxing.wasteWater.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.shaoxing.RiverSensorEnum;
import com.park.common.enums.device.shaoxing.WasteWaterSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 绍兴-企业废水监测 接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class SXWasteWaterDeviceResp {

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
    private List<SXWasteWaterDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(SXWasteWaterDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        SXWasteWaterDeviceSensorDataResp riverSensorDataResp = req.getSensorsList().stream()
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
        //总氮
        SXWasteWaterDeviceSensorDataResp totalNitrogenSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.TOTAL_NITROGEN.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (totalNitrogenSensor != null && StringUtils.isNotBlank(totalNitrogenSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_NITROGEN.getCode(), SensorUnitEnum.TOTAL_NITROGEN.getName(),
                totalNitrogenSensor.getSensorId(),Double.valueOf(totalNitrogenSensor.getValue())));
        }
        //总磷
        SXWasteWaterDeviceSensorDataResp totalPhosphorSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.TOTAL_PHOSPHOR.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (totalPhosphorSensor != null && StringUtils.isNotBlank(totalPhosphorSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_PHOSPHOR.getCode(), SensorUnitEnum.TOTAL_PHOSPHOR.getName(),
                totalPhosphorSensor.getSensorId(),Double.valueOf(totalPhosphorSensor.getValue())));
        }
        //氨氮
        SXWasteWaterDeviceSensorDataResp nh3nSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.NH3N.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (nh3nSensor != null && StringUtils.isNotBlank(nh3nSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(),
                nh3nSensor.getSensorId(),Double.valueOf(nh3nSensor.getValue())));
        }
        //COD
        SXWasteWaterDeviceSensorDataResp codSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.COD.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (codSensor != null && StringUtils.isNotBlank(codSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.COD.getCode(), SensorUnitEnum.COD.getName(),
                codSensor.getSensorId(),Double.valueOf(codSensor.getValue())));
        }
        //pH
        SXWasteWaterDeviceSensorDataResp phTempSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.PH.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (phTempSensor != null && StringUtils.isNotBlank(phTempSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                phTempSensor.getSensorId(),Double.valueOf(phTempSensor.getValue())));
        }
        //流量
        SXWasteWaterDeviceSensorDataResp flowSensor = req.getSensorsList().stream()
            .filter(r -> WasteWaterSensorEnum.SX_FLOW.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (flowSensor != null && StringUtils.isNotBlank(flowSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.SX_FLOW.getCode(), SensorUnitEnum.SX_FLOW.getName(),
                flowSensor.getSensorId(),Double.valueOf(flowSensor.getValue())));
        }
        dto.setContentList(contentList);
        return dto;
    }

}
