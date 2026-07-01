package com.park.common.enums.device.jiapu;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 雨水管网监测指标
 */
@Getter
public enum RainWaterPipeSensorEnum {
    HJ_RAINWATER_WALE("液位",SensorUnitEnum.HJ_RAINWATER_WALE),
    EC("电导率",SensorUnitEnum.EC),
    PH("pH",SensorUnitEnum.PH)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    RainWaterPipeSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static RainWaterPipeSensorEnum getByName(String name) {
        for (RainWaterPipeSensorEnum codeEnum : RainWaterPipeSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
