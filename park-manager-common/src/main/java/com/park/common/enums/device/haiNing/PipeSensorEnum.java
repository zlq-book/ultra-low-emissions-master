package com.park.common.enums.device.haiNing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum PipeSensorEnum {

    PH("pH",SensorUnitEnum.PH),
    EC("电导率",SensorUnitEnum.EC),
    WALE("液位",SensorUnitEnum.WALE),
    WATER_TEMP("水温",SensorUnitEnum.WATER_TEMP)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    PipeSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static PipeSensorEnum getByName(String name) {
        for (PipeSensorEnum codeEnum : PipeSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

