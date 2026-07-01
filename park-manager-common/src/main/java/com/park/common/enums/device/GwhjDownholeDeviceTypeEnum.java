package com.park.common.enums.device;

import java.util.List;

import com.park.common.constant.ThirdDeviceSensorConstants;

import lombok.Getter;

/**
 * 管迈环境井下设备类型枚举
 */
@Getter
public enum GwhjDownholeDeviceTypeEnum {
    ONE(1, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_ONE),
    TWO(2, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_TWO),
    THREE(3, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_THREE),
    FOUR(4, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_FOUR),
    FIVE(5, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_FIVE),
    SIX(6, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_SIX),
    SEVEN(7, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_SEVEN),
    EIGHT(8, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_EIGHT),
    NINE(9, ThirdDeviceSensorConstants.GWHJ_DOWNHOLE_DEVICE_NINE),

    ;

    private final Integer type;
    private final List<SensorUnitEnum> sensorUnitEnumList;

    GwhjDownholeDeviceTypeEnum(Integer type, List<SensorUnitEnum> sensorUnitEnumList) {
        this.type = type;
        this.sensorUnitEnumList = sensorUnitEnumList;
    }

    public static GwhjDownholeDeviceTypeEnum getByType(Integer type) {
        for (GwhjDownholeDeviceTypeEnum codeEnum : GwhjDownholeDeviceTypeEnum.values()) {
            if (codeEnum.getType().equals(type)) {
                return codeEnum;
            }
        }
        return null;
    }
}
