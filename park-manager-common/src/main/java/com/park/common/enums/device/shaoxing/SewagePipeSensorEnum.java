package com.park.common.enums.device.shaoxing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum SewagePipeSensorEnum {
    HJ_SEWAGEPIPE_WALE("液位", SensorUnitEnum.HJ_SEWAGEPIPE_WALE),
    FLOW_VELOCITY("流速",SensorUnitEnum.FLOW_VELOCITY),
    FLOW_RATE("瞬时流量",SensorUnitEnum.FLOW_RATE),
    TOTAL_RATE("累计流量",SensorUnitEnum.TOTAL_RATE)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    SewagePipeSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static SewagePipeSensorEnum getByName(String name) {
        for (SewagePipeSensorEnum codeEnum : SewagePipeSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
