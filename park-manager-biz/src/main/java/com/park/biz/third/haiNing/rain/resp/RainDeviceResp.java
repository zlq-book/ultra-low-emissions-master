package com.park.biz.third.haiNing.rain.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.haiNing.RainSensorEnum;
import com.park.common.enums.device.haiNing.RiverSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 海宁-雨量计 接口返参-单个设备数据（包含物联网传感器数据）
 *
 *
 * 设备中包含-物联网传感器数据
 */
@Data
public class RainDeviceResp {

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
    private List<RainDeviceSensorDataResp> sensorsList;

    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(RainDeviceResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getDeviceNo();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        RainDeviceSensorDataResp rainSensorDataResp = req.getSensorsList().stream()
            .filter(r -> StringUtils.isNotBlank(r.getUpdateDate()))
            .findAny().orElse(null);
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = rainSensorDataResp != null ?
            DateUtils.parseDate(rainSensorDataResp.getUpdateDate()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();

        //瞬时降雨量
        RainDeviceSensorDataResp instantRainfallSensor = req.getSensorsList().stream()
            .filter(r -> RainSensorEnum.INSTANT_RAINFALL.getName().equals(r.getSensorName()))
            .findAny().orElse(null);
        if (instantRainfallSensor != null && StringUtils.isNotBlank(instantRainfallSensor.getValue())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.INSTANT_RAINFALL.getCode(), SensorUnitEnum.INSTANT_RAINFALL.getName(),
                instantRainfallSensor.getSensorId(),Double.valueOf(instantRainfallSensor.getValue())));
        }

        dto.setContentList(contentList);
        return dto;
    }

}
