package com.park.common.enums.device.jiapu;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 污水官网监测指标
 */
@Getter
public enum FlowmeterSensorTwoEnum {
    FLOW_RATE("瞬二",SensorUnitEnum.FLOW_RATE),
    TOTAL_RATE("正二",SensorUnitEnum.TOTAL_RATE)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    FlowmeterSensorTwoEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static FlowmeterSensorTwoEnum getByName(String name) {
        for (FlowmeterSensorTwoEnum codeEnum : FlowmeterSensorTwoEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}
