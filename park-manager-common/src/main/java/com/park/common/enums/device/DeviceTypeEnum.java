package com.park.common.enums.device;

import java.util.Arrays;
import java.util.List;

import com.park.common.constant.ThirdDeviceSensorConstants;

import lombok.Getter;

/**
 * 设备类型枚举
 */
@Getter
public enum DeviceTypeEnum {
    PIPE(0, "雨水自动控制", null,ThirdDeviceSensorConstants.PIPE_DEVICE),
    DRAIN(1, "雨排口控制", Arrays.asList("5", "6"),
        SensorUnitEnum.listAdd(ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_FIVE,
            ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_SIX)),
    WELL(2, "污水管网监控", Arrays.asList("2"), ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_TWO),

    PUMP_STATION(3, "水质监控", null,ThirdDeviceSensorConstants.GWHJ_RIVER_LENGTH_DEVICE),
    EXHAUST_GAS(4, "废气", null, null),
    VOCS(5, "VOCs", null, null),
    //TVOC(10, "TVOC", null, ThirdDeviceSensorConstants.DTUIP_DEVICE),
    WASTEWATER_STANDARD_OUTLET(6, "废水标排口", null, ThirdDeviceSensorConstants.SJMH_WASTEWATER_DEVICE),
    TOTAL_WASTE_WATER_OUTLET(7, "废水总排口", null, null),
    DTUIP(10,"河道水质监测",null,ThirdDeviceSensorConstants.DaiXi_DEVICE),
    RIVER_DRAIN(11,"入河排口监控",null,ThirdDeviceSensorConstants.RIVER_DRAIN),
    RAIN_OUTLET(12,"雨水管控",null,ThirdDeviceSensorConstants.RAIN_OUTLET),

    //=========海宁设备类型分隔=======
    HaiNing_PIPE(20, "管网水质监测", null,ThirdDeviceSensorConstants.HaiNing_Pipe),
    HaiNing_Buoy(21, "浮标站", null,ThirdDeviceSensorConstants.HaiNing_Buoy),
    HaiNing_River(22, "河道微站", null,ThirdDeviceSensorConstants.HaiNing_River),
    HaiNing_Rainfall(23,"雨量计",null,ThirdDeviceSensorConstants.HaiNing_Rainfall),
    HaiNing_Valve(24,"企业雨排口阀门监测",null,ThirdDeviceSensorConstants.HaiNing_Valve),

    //==============绍兴黄酒小镇类型分隔================
    ShaoXing_River(30, "河道水质监测", null,ThirdDeviceSensorConstants.ShaoXing_River),
    ShaoXing_WasteWater(31, "企业废水监测", null,ThirdDeviceSensorConstants.ShaoXing_WasteWater),
    Shaoxing_RainWaterPipe(32, "雨水管网监测", null,ThirdDeviceSensorConstants.Shaoxing_RainWaterPipe),
    Shaoxing_SewagePipe(33, "污水管网监测", null,ThirdDeviceSensorConstants.Shaoxing_SewagePipe),

    //===========夹浦设备类型分隔========
    JiaPu_RainWaterPipe(41, "雨水管网监测", null,ThirdDeviceSensorConstants.JiaPu_RainWaterPipe),
    JiaPu_SewagePipe(42, "污水管网监测", null,ThirdDeviceSensorConstants.JiaPu_SewagePipe),
    JiaPu_Rainfall(43,"中水回用",null,ThirdDeviceSensorConstants.JiaPu_Rainfall),
//    JiaPu_River(49, "河道水质监测", null,ThirdDeviceSensorConstants.JiaPu_River),
    JiaPu_Video(44, "视频监控", null,null),
    JiaPu_PlayBackVideo(45, "历史视频监控", null,null),
    JiaPu_WasteWaterVideo(46, "夹浦污水管网视频", null,null),
    HLY_Device(49, "河道水质监测", null,ThirdDeviceSensorConstants.HLY_Device),
    ;

    private final Integer code;
    private final String desc;
    private final List<String> gmTypeList;
    private final List<SensorUnitEnum> sensorUnitEnumList;

    DeviceTypeEnum(Integer code, String desc, List<String> gmTypeList,
        List<SensorUnitEnum> sensorUnitEnumList) {
        this.code = code;
        this.desc = desc;
        this.gmTypeList = gmTypeList;
        this.sensorUnitEnumList = sensorUnitEnumList;
    }

    public static Integer getCode(String desc) {
        for (DeviceTypeEnum codeEnum : DeviceTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static Integer getCodeByGmType(String gmType) {
        for (DeviceTypeEnum codeEnum : DeviceTypeEnum.values()) {
            if (codeEnum.getGmTypeList().contains(gmType)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static DeviceTypeEnum getByCode(Integer code) {
        for (DeviceTypeEnum codeEnum : DeviceTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
