package com.park.common.constant;

import java.util.Arrays;
import java.util.List;

import com.park.common.enums.device.SensorUnitEnum;

/**
 * @Description: 第三方设备传感器常量
 * @Author: park
 * @Date: 2022/2/20
 */
public interface ThirdDeviceSensorConstants {

    /**
     * 管迈-河长设备
     */
    List<SensorUnitEnum> GWHJ_RIVER_LENGTH_DEVICE = Arrays.asList(
        SensorUnitEnum.COD, SensorUnitEnum.NH3N, SensorUnitEnum.TURB,
        SensorUnitEnum.EC, SensorUnitEnum.PH, SensorUnitEnum.DIO
        , SensorUnitEnum.TEMP);

    /**
     * 管迈-井下设备类型1
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_ONE = Arrays.asList(
        SensorUnitEnum.WALE);
    /**
     * 管迈-井下设备类型2
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_TWO = Arrays.asList(
        SensorUnitEnum.FLOW);
    /**
     * 管迈-井下设备类型3
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_THREE = Arrays.asList(
        SensorUnitEnum.WALE, SensorUnitEnum.EC);
    /**
     * 管迈-井下设备类型4
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_FOUR = Arrays.asList(
        SensorUnitEnum.WALE, SensorUnitEnum.PH);
    /**
     * 管迈-井下设备类型5
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_FIVE = Arrays.asList(
        SensorUnitEnum.WALE, SensorUnitEnum.EC, SensorUnitEnum.RAGA);
    /**
     * 管迈-井下设备类型6
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_SIX = Arrays.asList(
        SensorUnitEnum.WALE, SensorUnitEnum.PH, SensorUnitEnum.RAGA);
    /**
     * 管迈-井下设备类型7
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_SEVEN = Arrays.asList(
        SensorUnitEnum.EC);
    /**
     * 管迈-井下设备类型8
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_EIGHT = Arrays.asList(
        SensorUnitEnum.FLOW, SensorUnitEnum.EC);
    /**
     * 管迈-井下设备类型9
     */
    List<SensorUnitEnum> GWHJ_DOWNHOLE_DEVICE_NINE = Arrays.asList(
        SensorUnitEnum.FLOW, SensorUnitEnum.PH);

    /**
     * 生态环境厅-废水设备
     */
    List<SensorUnitEnum> SJMH_WASTEWATER_DEVICE = Arrays.asList(
        SensorUnitEnum.FLOW, SensorUnitEnum.PH, SensorUnitEnum.COD,
        SensorUnitEnum.NH3N, SensorUnitEnum.TOTAL_PHOSPHOR, SensorUnitEnum.TOTAL_NITROGEN);


    /**
     * TVOC恶臭
     */
    List<SensorUnitEnum> TVOC_DEVICE = Arrays.asList(
        SensorUnitEnum.TVOC, SensorUnitEnum.TEMPERATURE, SensorUnitEnum.WIND_SPEED,
        SensorUnitEnum.WIND_DIRECTION, SensorUnitEnum.TVOC_AIR_PRESSURE, SensorUnitEnum.TVOC_HUMIDITY );


    /**
     * 污水零直排-智慧河道-埭溪 河道设备列表集合
     */
    List<SensorUnitEnum> DaiXi_DEVICE = Arrays.asList(
        SensorUnitEnum.TOTAL_PHOSPHOR, SensorUnitEnum.CODMN, SensorUnitEnum.NH3N, SensorUnitEnum.TEMP,
        SensorUnitEnum.PH,SensorUnitEnum.DIO,SensorUnitEnum.EC,SensorUnitEnum.TURB);



    /**
     * 污水零直排-雨水管控-埭溪 雨水阀门设备(数据+阀门状态+阀门开关+降雨量)
     */
    List<SensorUnitEnum> PIPE_DEVICE = Arrays.asList(
        SensorUnitEnum.PH, SensorUnitEnum.EC, SensorUnitEnum.ORP, SensorUnitEnum.WALE, SensorUnitEnum.VALVE_STATE
    ,SensorUnitEnum.VALVE_SWITCH,SensorUnitEnum.PARK_RAINFALL);


//    /**
//     * 污水零直排-雨水管控-埭溪(测试) 雨水阀门设备(数据+阀门状态+阀门开关)
//     */
//    List<SensorUnitEnum> PIPE_DEVICE = Arrays.asList(
//        SensorUnitEnum.PH, SensorUnitEnum.EC, SensorUnitEnum.TOTAL_PHOSPHOR, SensorUnitEnum.TOTAL_CHROMIUM,
//        SensorUnitEnum.VALVE_STATE,SensorUnitEnum.VALVE_SWITCH);

    /**
     * 入河排口监控
     */
    List<SensorUnitEnum> RIVER_DRAIN = Arrays.asList(
        SensorUnitEnum.EC, SensorUnitEnum.WALE);
    /**
     * 雨排口监控
     */
    List<SensorUnitEnum> RAIN_OUTLET = Arrays.asList(
        SensorUnitEnum.EC, SensorUnitEnum.WALE, SensorUnitEnum.PH);
    //===============================海宁设备分隔============================
    /**
     * 管网设备
     */
    List<SensorUnitEnum> HaiNing_Pipe = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.EC, SensorUnitEnum.WALE,SensorUnitEnum.WATER_TEMP);

    /**
     * 浮标站设备
     */
    List<SensorUnitEnum> HaiNing_Buoy = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.EC, SensorUnitEnum.DIO,SensorUnitEnum.TURB,
        SensorUnitEnum.WATER_TEMP,SensorUnitEnum.CODUV,SensorUnitEnum.NH3N);


    /**
     * 河道微站设备
     */
    List<SensorUnitEnum> HaiNing_River = Arrays.asList(
        SensorUnitEnum.TOTAL_PHOSPHOR,SensorUnitEnum.CODMN, SensorUnitEnum.NH3N,SensorUnitEnum.TEMP,
        SensorUnitEnum.River_PH,SensorUnitEnum.DIO,SensorUnitEnum.EC,SensorUnitEnum.TURB);

    /**
     * 雨量计设备
     */
    List<SensorUnitEnum> HaiNing_Rainfall = Arrays.asList(
        SensorUnitEnum.INSTANT_RAINFALL);



    /**
     * 企业雨排口阀门监测
     */
    List<SensorUnitEnum> HaiNing_Valve = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.EC,SensorUnitEnum.WALE,SensorUnitEnum.ORP,
        SensorUnitEnum.VALVE_STATE_OPEN,SensorUnitEnum.VALVE_STATE_CLOSED,SensorUnitEnum.VALVE_SWITCH_OPEN,SensorUnitEnum.VALVE_SWITCH_CLOSED);
    //===============================海宁设备分隔============================


    //===============================绍兴黄酒小镇设备分隔============================

    /**
     * 河道水质监测设备
     */
    List<SensorUnitEnum> ShaoXing_River = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.DIO, SensorUnitEnum.EC,SensorUnitEnum.NH3N,
        SensorUnitEnum.CODMN,SensorUnitEnum.WATER_TEMP,SensorUnitEnum.TOTAL_PHOSPHOR,
        SensorUnitEnum.TOTAL_NITROGEN,SensorUnitEnum.TURB);



    /**
     * 企业废水监测设备
     */
    List<SensorUnitEnum> ShaoXing_WasteWater = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.COD,SensorUnitEnum.NH3N,SensorUnitEnum.TOTAL_PHOSPHOR,
        SensorUnitEnum.TOTAL_NITROGEN,SensorUnitEnum.SX_FLOW);


    /**
     * 雨水管网监测设备
     */
    List<SensorUnitEnum> Shaoxing_RainWaterPipe = Arrays.asList(
        SensorUnitEnum.HJ_RAINWATER_WALE,SensorUnitEnum.EC);



    /**
     * 污水管网监测设备
     */
    List<SensorUnitEnum> Shaoxing_SewagePipe = Arrays.asList(
        SensorUnitEnum.HJ_SEWAGEPIPE_WALE,SensorUnitEnum.FLOW_VELOCITY,
        SensorUnitEnum.FLOW_RATE,SensorUnitEnum.TOTAL_RATE);

    //===============================绍兴黄酒小镇设备分隔============================


    //===============================夹浦设备分隔============================

    /**
     * 雨水管网监测设备
     */
    List<SensorUnitEnum> JiaPu_RainWaterPipe = Arrays.asList(
        SensorUnitEnum.HJ_RAINWATER_WALE,SensorUnitEnum.EC,SensorUnitEnum.PH);



    /**
     * 污水管网监测设备
     */
    List<SensorUnitEnum> JiaPu_SewagePipe = Arrays.asList(
        SensorUnitEnum.HJ_SEWAGEPIPE_WALE,SensorUnitEnum.FLOW_VELOCITY,
        SensorUnitEnum.FLOW_RATE,SensorUnitEnum.TOTAL_RATE);

    /**
     * 中水回用
     */
    List<SensorUnitEnum> JiaPu_Rainfall = Arrays.asList(SensorUnitEnum.FLOW_RATE,SensorUnitEnum.TOTAL_RATE);

    /**
     * 河道水质
     */
    List<SensorUnitEnum> JiaPu_River = Arrays.asList(
        SensorUnitEnum.PH,SensorUnitEnum.NH3N,
        SensorUnitEnum.COD,SensorUnitEnum.TOTAL_PHOSPHOR,
        SensorUnitEnum.TOTAL_NITROGEN);


    /**
     * 恒蓝云
     */
    List<SensorUnitEnum> HLY_Device = Arrays.asList(
            SensorUnitEnum.NH3N,SensorUnitEnum.TOTAL_PHOSPHOR,
            SensorUnitEnum.CODMN,SensorUnitEnum.WATER_TEMP,
            SensorUnitEnum.PH,SensorUnitEnum.DIO,
            SensorUnitEnum.SESTON);
}
