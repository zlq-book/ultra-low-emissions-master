package com.park.common.enums.device.shaoxing;

import com.park.common.enums.device.SensorUnitEnum;
import lombok.Getter;

/**
 * 设备因子枚举
 */
@Getter
public enum RiverSensorEnum {
    PH("pH",SensorUnitEnum.PH),
    DIO("溶解氧",SensorUnitEnum.DIO),
    EC("电导率",SensorUnitEnum.EC),
    NH3N("氨氮",SensorUnitEnum.NH3N),
    CODMN("高锰酸盐指数",SensorUnitEnum.CODMN),
    WATER_TEMP("水温",SensorUnitEnum.WATER_TEMP),
    TOTAL_PHOSPHOR("总磷",SensorUnitEnum.TOTAL_PHOSPHOR),
    TOTAL_NITROGEN("总氮",SensorUnitEnum.TOTAL_NITROGEN),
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

