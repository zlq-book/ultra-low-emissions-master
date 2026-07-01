package com.park.common.enums;

import lombok.Getter;

/**
 * 河道水质枚举
 */
@Getter
public enum WaterQualityLevelEnum {
    LEVEL_1(1, "I类"),
    LEVEL_2(2, "II类"),
    LEVEL_3(3, "III类"),
    LEVEL_4(4, "IV类"),
    LEVEL_5(5, "V类"),
    LEVEL_6(6, "劣V类"),
    ;

    private final Integer waterQuality;
    private final String desc;

    WaterQualityLevelEnum(Integer waterQuality, String desc) {
        this.waterQuality = waterQuality;
        this.desc = desc;
    }

    public static WaterQualityLevelEnum getByWaterQuality(Integer waterQuality) {
        for (WaterQualityLevelEnum codeEnum : WaterQualityLevelEnum.values()) {
            if (codeEnum.getWaterQuality().equals(waterQuality)) {
                return codeEnum;
            }
        }
        return LEVEL_1;
    }

}
