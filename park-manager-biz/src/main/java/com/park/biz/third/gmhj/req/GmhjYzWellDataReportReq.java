package com.park.biz.third.gmhj.req;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;

import lombok.Data;

/**
* @Description: 管迈接口返参-井下接口-设备数据上报
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjYzWellDataReportReq {


    /**
     * 液位:mm
     */
	private String wale;


    /**
     * 设备名称
     */
	private String name;


    /**
     * 酸碱度:ph
     */
	private String ph;


    /**
     * 设备序列号
     */
	private String id;


    /**
     * 降雨量:mm
     */
	private String raga;


    /**
     * 监测时间(时间戳)
     */
	private String monitorDt;


    /**
     * 流量: m³/min
     */
	private String flow;


    /**
     * 电导率:ms/cm
     */
	private String ec;

    public static SensorReportDataDto convertToSensorReportDataDto(GmhjYzWellDataReportReq req) {
        if (req == null) {
            return null;
        }
        SensorReportDataDto dto = new SensorReportDataDto();
        String deviceSerial = req.getId();
        Date reportTime = DateUtils.parseDate(req.getMonitorDt());
        dto.setDeviceSerial(deviceSerial);
        dto.setReportTime(reportTime);
        List<SensorReportDataContentDto> contentList = new ArrayList<>();
        if (StringUtils.isNotBlank(req.getWale())) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.WALE.getCode(), SensorUnitEnum.WALE.getName(), Double.valueOf(req.getWale())));
        }
        if (StringUtils.isNotBlank(req.getPh())) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(), Double.valueOf(req.getPh())));
        }
        if (StringUtils.isNotBlank(req.getRaga())) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.RAGA.getCode(), SensorUnitEnum.RAGA.getName(), Double.valueOf(req.getRaga())));
        }
        if (StringUtils.isNotBlank(req.getFlow())) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.FLOW.getCode(), SensorUnitEnum.FLOW.getName(), Double.valueOf(req.getFlow())));
        }
        if (StringUtils.isNotBlank(req.getEc())) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(), Double.valueOf(req.getEc())));
        }
        //dto.setContentList(contentList);
        return dto;
    }
}
