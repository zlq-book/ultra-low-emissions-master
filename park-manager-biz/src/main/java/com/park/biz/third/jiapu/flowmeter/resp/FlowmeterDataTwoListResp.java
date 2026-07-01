package com.park.biz.third.jiapu.flowmeter.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.jiapu.FlowmeterSensorTwoEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 污水零直排-智慧河道-第三方接口列表返参
 *
 */
@Data
public class FlowmeterDataTwoListResp {

    /**
     * 状态码
     */
    private Boolean success;

    /**
     * 返回码：200 表示请求成功 否则其它均表示请求失败
     */
    private Integer code;

    /**
     * 消息
     */
    private String msg;

    /**
     * 数据列表
     */
    private List<FlowmeterData> data;

    /**
     * 时间戳
     */
    private long timestamp;


    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(DrainDevice device, FlowmeterDataTwoListResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = device.getDeviceSerial();
        //设备单传感器 数据过滤
        // 过滤出传感器最后上报时间不为null的数据，并返回
        FlowmeterData flowmeterData = req.getData().stream()
            .findAny().orElse(null);
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime =  DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();

        //瞬时流量
        FlowmeterData flowRateSensor = req.getData().stream()
            .filter(r -> FlowmeterSensorTwoEnum.FLOW_RATE.getName().equals(r.getDevice_q_type()))
            .findAny().orElse(null);
        if (flowRateSensor != null && StringUtils.isNotBlank(flowRateSensor.getDevice_q_type())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.FLOW_RATE.getCode(), SensorUnitEnum.FLOW_RATE.getName(),
                null,Double.valueOf(flowRateSensor.getQ())));
        }

        //累计流量
        FlowmeterData totalRateSensor = req.getData().stream()
            .filter(r -> FlowmeterSensorTwoEnum.TOTAL_RATE.getName().equals(r.getDevice_q_type()))
            .findAny().orElse(null);
        if (totalRateSensor != null && StringUtils.isNotBlank(totalRateSensor.getDevice_q_type())) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_RATE.getCode(), SensorUnitEnum.TOTAL_RATE.getName(),
                null,Double.valueOf(totalRateSensor.getQ())));
        }
        dto.setContentList(contentList);
        return dto;
    }
}
