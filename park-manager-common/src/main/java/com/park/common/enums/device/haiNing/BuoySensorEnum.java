package com.park.common.enums.device.haiNing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum BuoySensorEnum {

    PH("pH",SensorUnitEnum.PH),
    EC("电导率",SensorUnitEnum.EC),
    DIO("溶解氧",SensorUnitEnum.DIO),
    TURB("浊度",SensorUnitEnum.TURB),
    WATER_TEMP("水温",SensorUnitEnum.WATER_TEMP),
    CODUV("CODuv",SensorUnitEnum.CODUV),
    NH3N("氨氮",SensorUnitEnum.NH3N),
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    BuoySensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static BuoySensorEnum getByName(String name) {
        for (BuoySensorEnum codeEnum : BuoySensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

