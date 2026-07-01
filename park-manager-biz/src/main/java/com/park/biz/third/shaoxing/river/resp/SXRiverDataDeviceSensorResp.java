package com.park.biz.third.shaoxing.river.resp;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.device.shaoxing.RiverSensorEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description: 绍兴-河道水质监测 水质自动站日数据接口
 *
 *
 * 设备中包含-传感器数据
 */
@Data
public class SXRiverDataDeviceSensorResp {

    /**
     * 站点id
     */
    private String ZDID;


    /**
     * 站点名称
     */
    private String zdmc;


    /**
     * 数据监测时间
     */
    private String JCSJ;


    /**
     * 高猛酸盐指数
     */
    private String GMSYZS;

    /**
     * 溶解氧
     */
    private String RJY;

    /**
     * 氨氮
     */
    private String AD;

    /**
     * 水温
     */
    private String SHUIWEN;

    /**
     * 总氮
     */
    private String ZD;

    /**
     * 总磷
     */
    private String ZL;

    /**
     * 电导率
     */
    private String DDL;

    /**
     * 浊度
     */
    private String ZHUOD;

    /**
     * ph
     */
    private String PH;



    //转化为传感器上报数据对象
    //用于存储在本地数据库与时序数据库中
    public static SensorReportDataDto convertToSensorReportDataDto(SXRiverDataDeviceSensorResp req) {
        if (req == null) {
            return null;
        }
        //传感器上报对象
        SensorReportDataDto dto = new SensorReportDataDto();
        //获取设备编号
        String deviceSerial = req.getZDID();
        //更改只获取系统最新时间
        //上报时间 为接口返回的时间，或者当前时间
        Date reportTime = req != null ?
            DateUtils.parseDate(req.getJCSJ()) : DateUtils.getNowDate();
        //设置传感器名称
        dto.setDeviceSerial(deviceSerial);
        //设置上报时间
        dto.setReportTime(reportTime);
        //传感器数据
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
        //pH
        if(req.getPH() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(),
                null,Double.valueOf(req.getPH())));
        }
        //溶解氧
        if(req.getRJY() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.DIO.getCode(), SensorUnitEnum.DIO.getName(),
                null,Double.valueOf(req.getRJY())));
        }
        //电导率
        if(req.getDDL() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),
                null,Double.valueOf(req.getDDL())));
        }
        //氨氮
        if(req.getAD() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.NH3N.getCode(), SensorUnitEnum.NH3N.getName(),
                null,Double.valueOf(req.getAD())));
        }
        //CODmn
        if(req.getGMSYZS() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.CODMN.getCode(), SensorUnitEnum.CODMN.getName(),
                null,Double.valueOf(req.getGMSYZS())));
        }
        //水温
        if(req.getSHUIWEN() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WATER_TEMP.getCode(), SensorUnitEnum.WATER_TEMP.getName(),
                null,Double.valueOf(req.getSHUIWEN())));
        }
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
        //浊度
        if(req.getZHUOD() != null){
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.TURB.getCode(), SensorUnitEnum.TURB.getName(),
                null,Double.valueOf(req.getZHUOD())));
        }
        dto.setContentList(contentList);
        return dto;
    }

}
