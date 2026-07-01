package com.park.common.enums.device.haiNing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum RiverSensorEnum {

    TOTAL_PHOSPHOR("总磷",SensorUnitEnum.TOTAL_PHOSPHOR),
    CODMN("CODmn",SensorUnitEnum.CODMN),
    NH3N("氨氮",SensorUnitEnum.NH3N),
    TEMP("温度",SensorUnitEnum.TEMP),
    River_PH("PH",SensorUnitEnum.River_PH),
    DIO("溶解氧",SensorUnitEnum.DIO),
    EC("电导率",SensorUnitEnum.EC),
    TURB("浊度",SensorUnitEnum.TURB)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    RiverSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static RiverSensorEnum getByName(String name) {
        for (RiverSensorEnum codeEnum : RiverSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

