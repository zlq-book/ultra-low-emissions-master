package com.park.biz.third.gmhj.req;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;

import lombok.Data;

/**
 * @Description: 管迈接口返参-河长接口-设备数据上报
 * @Author: park
 * @Date: 2022/1/5
 */
@Data
public class GmhjBizMonitorReportReq {

    /**
     * 设备序列号
     */
    private String id;

    /**
     * 设备名称
     */
    private String tabname;

    /**
     * 化学需氧量:mg/l
     */
    private Double cod;

    /**
     * 氨氮:mg/l
     */
    private Double nh3n;

    /**
     * 浊度:ntu
     */
    private Double turb;

    /**
     * 电导率:ms/cm
     */
    private Double ec;

    /**
     * 酸碱度:ph
     */
    private Double ph;

    /**
     * 溶解氧:mg/l
     */
    private Double dio;

    /**
     * 温度:°c
     */
    private Double temp;

    /**
     * gps位置
     */
    private String gps;

    /**
     * 监测时间
     */
    private String monitor_dt;

    public static SensorReportDataDto convertToSensorReportDataDto(GmhjBizMonitorReportReq req) {
        if (req == null) {
            return null;
        }
        SensorReportDataDto dto = new SensorReportDataDto();
        String deviceSerial = req.getId();
        Date reportTime = new Date(Long.valueOf(req.getMonitor_dt()) * 1000L);
        dto.setDeviceSerial(deviceSerial);
        dto.setReportTime(reportTime);
        List<SensorReportDataContentDto> contentList = new ArrayList<>();
        if (req.getCod() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.COD.getCode(), SensorUnitEnum.COD.getName(), req.getCod()));
        }
        if (req.getNh3n() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(), req.getNh3n()));
        }
        if (req.getTurb() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.TURB.getCode(), SensorUnitEnum.TURB.getName(), req.getTurb()));
        }
        if (req.getEc() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(), req.getEc()));
        }
        if (req.getPh() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(), req.getPh()));
        }
        if (req.getDio() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.DIO.getCode(), SensorUnitEnum.DIO.getName(), req.getDio()));
        }
        if (req.getTemp() != null) {
            contentList.add(new SensorReportDataContentDto(
                SensorUnitEnum.TEMP.getCode(), SensorUnitEnum.TEMP.getName(), req.getTemp()));
        }
        //dto.setContentList(contentList);
        return dto;
    }

}
