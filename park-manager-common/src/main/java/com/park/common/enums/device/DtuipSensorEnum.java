package com.park.common.enums.device;

import lombok.Getter;

/**
 * 污水零直排-雨水监控-设备因子枚举（埭溪环境接口）
 */
@Getter
public enum DtuipSensorEnum {

    //埭溪传感器类型（测试）
    PH("PH",SensorUnitEnum.PH),
    EC("电导率",SensorUnitEnum.EC),
    ORP("ORP",SensorUnitEnum.ORP),
    WALE("液位",SensorUnitEnum.WALE),
    VALVE_STATE("阀门状态",SensorUnitEnum.VALVE_STATE),
    VALVE_SWITCH("阀门操作",SensorUnitEnum.VALVE_SWITCH),
    PARK_RAINFALL("园区累计降雨量",SensorUnitEnum.PARK_RAINFALL)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    DtuipSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static DtuipSensorEnum getByName(String name) {
        for (DtuipSensorEnum codeEnum : DtuipSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
