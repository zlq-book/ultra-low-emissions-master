package com.park.common.enums.device.haiNing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum RainSensorEnum {

    INSTANT_RAINFALL("瞬时降雨量",SensorUnitEnum.INSTANT_RAINFALL);

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    RainSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static RainSensorEnum getByName(String name) {
        for (RainSensorEnum codeEnum : RainSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

