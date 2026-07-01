package com.park.common.enums;

import lombok.Getter;

/**
 * 设备告警列表-设备类型枚举
 */
@Getter
public enum FlAlarmDeviceTypeEnum {
    PIPE(0, "雨水管网监控"),
    DRAIN(1, "雨排口控制"),
    WELL(2, "污水管网监控"),
    PUMP_STATION(3, "水质监控"),
    EXHAUST_GAS(4, "废气"),
    VOCS(5, "VOCs"),
    WASTEWATER_STANDARD_OUTLET(6, "废水标排口"),
    TOTAL_WASTE_WATER_OUTLET(7, "废水总排口"),
    ATMOSPHERE(8, "大气"),
    PIPETYPE_WATER(20, "雨水管网"),
    PIPETYPE_SEWAGE(21, "污水管网"),
    ;

    private final Integer code;
    private final String desc;

    FlAlarmDeviceTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Integer getCode(String desc) {
        for (FlAlarmDeviceTypeEnum codeEnum : FlAlarmDeviceTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static FlAlarmDeviceTypeEnum getByCode(Integer code) {
        for (FlAlarmDeviceTypeEnum codeEnum : FlAlarmDeviceTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
