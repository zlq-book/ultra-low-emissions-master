package com.park.common.enums.device.haiNing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 阀门设备因子枚举
 */
@Getter
public enum ValveSensorEnum {
    PH("pH", SensorUnitEnum.PH),
    EC("电导率",SensorUnitEnum.EC),
    WALE("液位",SensorUnitEnum.WALE),
    ORP("ORP",SensorUnitEnum.ORP),
    VALVE_STATE_OPEN("阀门开到位",SensorUnitEnum.VALVE_STATE_OPEN),
    VALVE_STATE_CLOSED("阀门关到位",SensorUnitEnum.VALVE_STATE_CLOSED),
    VALVE_SWITCH_OPEN("阀门开",SensorUnitEnum.VALVE_SWITCH_OPEN),
    VALVE_SWITCH_CLOSED("阀门关",SensorUnitEnum.VALVE_SWITCH_CLOSED)
    ;


    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    ValveSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static ValveSensorEnum getByName(String name) {
        for (ValveSensorEnum codeEnum : ValveSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
