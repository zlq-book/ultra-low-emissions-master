package com.park.common.enums.device.jiapu;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum HLYSensorEnum {
    NH3N("氨氮",SensorUnitEnum.NH3N),
    TOTAL_PHOSPHOR("总磷",SensorUnitEnum.TOTAL_PHOSPHOR),
    CODMN("CODMn",SensorUnitEnum.CODMN),
    WATER_TEMP("水温",SensorUnitEnum.WATER_TEMP),
    PH("pH",SensorUnitEnum.PH),
    DIO("溶解氧",SensorUnitEnum.DIO),
    SESTON("悬浮物",SensorUnitEnum.SESTON)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    HLYSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static HLYSensorEnum getByName(String name) {
        for (HLYSensorEnum codeEnum : HLYSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

