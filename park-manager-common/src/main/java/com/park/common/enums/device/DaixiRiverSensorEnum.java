package com.park.common.enums.device;

import lombok.Getter;

/**
 * 污水零直排-智慧河道-设备因子枚举（埭溪环境接口）
 */
@Getter
public enum DaixiRiverSensorEnum {

    //埭溪传感器类型（测试）
    TOTAL_PHOSPHOR("总磷",SensorUnitEnum.TOTAL_PHOSPHOR),
    CODMN("CODmn",SensorUnitEnum.CODMN),
    NH3N("氨氮",SensorUnitEnum.NH3N),
    TEMP("温度",SensorUnitEnum.TEMP),
    PH("PH",SensorUnitEnum.PH),
    DIO("溶解氧",SensorUnitEnum.DIO),
    EC("电导率",SensorUnitEnum.EC),
    TURB("浊度",SensorUnitEnum.TURB)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    DaixiRiverSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static DaixiRiverSensorEnum getByName(String name) {
        for (DaixiRiverSensorEnum codeEnum : DaixiRiverSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

