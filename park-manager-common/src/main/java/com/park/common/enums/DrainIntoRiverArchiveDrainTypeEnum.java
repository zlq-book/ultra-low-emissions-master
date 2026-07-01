package com.park.common.enums;

import lombok.Getter;

/**
 * 入河排口档案排口类型枚举
 */
@Getter
public enum DrainIntoRiverArchiveDrainTypeEnum {
    WATER(1, "雨水排口"),
    SEWAGE(2, "污水排口"),
    ;

    private final Integer code;
    private final String desc;

    DrainIntoRiverArchiveDrainTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
