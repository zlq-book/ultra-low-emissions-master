package com.park.common.enums.device;


import lombok.Getter;

/**
 * 排口类型枚举
 */
@Getter
public enum DrainTypeEnum {

    RAIN_AIRVENT(1, "雨水排口"),
    WASTER_AIRVENT(2, "污水排口")
    ;

    private final Integer code;
    private final String desc;

    DrainTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
