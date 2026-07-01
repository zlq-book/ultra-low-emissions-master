package com.park.biz.third.shaoxing.wasteWater.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 绍兴-企业废水监测 水质自动站日数据接口
 *
 *
 * 设备中包含-传感器数据
 */
@Data
public class SXWasteWaterDataDeviceSensorResp {

    /**
     * 排放口编号
     */
    private String OUTPUTCODE;


    /**
     * 站点名称
     */
    private String psname;


    /**
     * 数据监测时间
     */
    private String MONITORTIME;


    /**
     * 总氮
     */
    private String ZD;

    /**
     * 总磷
     */
    private String ZL;

    /**
     * 氨氮
     */
    private String NH3;

    /**
     * 化学需氧量
     */
    private String COD;

    /**
     * 流量
     */
    private String AVGFLOW;

    /**
     * ph
     */
    private String PH;



    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(SXWasteWaterDataDeviceSensorResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getOUTPUTCODE();
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = req != null ?
            DateUtils.parseDate(req.getMONITORTIME()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
        //总氮
        if(req.getZD() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_NITROGEN.getCode(), SensorUnitEnum.TOTAL_NITROGEN.getName(),
                null,Double.valueOf(req.getZD())));
        }
        //总磷
        if(req.getZL() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TOTAL_PHOSPHOR.getCode(), SensorUnitEnum.TOTAL_PHOSPHOR.getName(),
                null,Double.valueOf(req.getZL())));
        }
        //氨氮
        if(req.getNH3() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(),
                null,Double.valueOf(req.getNH3())));
        }
        //COD
        if(req.getCOD() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.COD.getCode(), SensorUnitEnum.COD.getName(),
                null,Double.valueOf(req.getCOD())));
        }
        //流量
        if(req.getAVGFLOW() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.SX_FLOW.getCode(), SensorUnitEnum.SX_FLOW.getName(),
                null,Double.valueOf(req.getAVGFLOW())));
        }
        //pH
        if(req.getPH() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                null,Double.valueOf(req.getPH())));
        }
        dto.setContentList(contentList);
        return dto;
    }

}
