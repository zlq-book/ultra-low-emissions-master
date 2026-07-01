package com.park.common.enums.device;

import lombok.Getter;

/**
 * 污水零直排-智慧河道-设备因子枚举（正式环境接口）
 */
@Getter
public enum StenchSensorEnum {
    //设备枚举常量
    TVOC("TVOC", SensorUnitEnum.TVOC),
    TEMPERATURE("温度", SensorUnitEnum.TEMPERATURE),
    WIND_SPEED("风速", SensorUnitEnum.WIND_SPEED),
    WIND_DIRECTION("风向", SensorUnitEnum.WIND_DIRECTION),
    TVOC_AIR_PRESSURE("大气压", SensorUnitEnum.TVOC_AIR_PRESSURE),
    TVOC_HUMIDITY("相对湿度", SensorUnitEnum.TVOC_HUMIDITY)

    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    StenchSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static StenchSensorEnum getByName(String name) {
        for (StenchSensorEnum codeEnum : StenchSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
