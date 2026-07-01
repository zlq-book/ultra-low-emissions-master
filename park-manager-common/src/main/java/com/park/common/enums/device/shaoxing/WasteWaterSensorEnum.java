package com.park.common.enums.device.shaoxing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum WasteWaterSensorEnum {
    PH("pH",SensorUnitEnum.PH),
    COD("化学需氧量",SensorUnitEnum.COD),
    NH3N("氨氮",SensorUnitEnum.NH3N),
    TOTAL_PHOSPHOR("总磷",SensorUnitEnum.TOTAL_PHOSPHOR),
    TOTAL_NITROGEN("总氮",SensorUnitEnum.TOTAL_NITROGEN),
    SX_FLOW("流量",SensorUnitEnum.SX_FLOW)
    ;

    private final String name;
    private final SensorUnitEnum sensorUnitEnum;

    WasteWaterSensorEnum(String name, SensorUnitEnum sensorUnitEnum) {
        this.name = name;
        this.sensorUnitEnum = sensorUnitEnum;
    }

    public static WasteWaterSensorEnum getByName(String name) {
        for (WasteWaterSensorEnum codeEnum : WasteWaterSensorEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }
}

