package com.park.common.enums.device.jiapu;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 污水官网监测指标
 */
@Getter
public enum FlowmeterSensorOneEnum {
    FLOW_RATE("瞬一",SensorUnitEnum.FLOW_RATE),
    TOTAL_RATE("正一",SensorUnitEnum.TOTAL_RATE)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    FlowmeterSensorOneEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static FlowmeterSensorOneEnum getByName(String name) {
        for (FlowmeterSensorOneEnum codeEnum : FlowmeterSensorOneEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
