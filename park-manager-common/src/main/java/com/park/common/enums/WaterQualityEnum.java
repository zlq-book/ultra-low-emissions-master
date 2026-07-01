package com.park.common.enums;

import lombok.Getter;

/**
 * 河道水质枚举
 */
@Getter
public enum WaterQualityEnum {
    XJG("H621365", "姚庄-宝群东路", "肖家港"),
    YZG("H621370", "姚庄-宝群西路", "姚庄港"),
    XZH("H621369", "姚庄-益群路", "新中河"),
    FYH("H621368", "姚庄-福泰路", "福源河"),
    XLG("H621366", "姚庄-锦绣大道", "斜路港"),
    ;

    private final String deviceSerial;
    private final String deviceName;
    private final String wadi;

    WaterQualityEnum(String deviceSerial, String deviceName, String wadi) {
        this.deviceSerial = deviceSerial;
        this.deviceName = deviceName;
        this.wadi = wadi;
    }

}
