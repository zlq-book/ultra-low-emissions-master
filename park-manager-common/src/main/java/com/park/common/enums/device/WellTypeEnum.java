package com.park.common.enums.device;


import lombok.Getter;

/**
 * 窨井类别类型枚举
 */
@Getter
public enum WellTypeEnum {

    WATER(1, "雨水井"),
    SEWAGE(2, "工业污水井"),
    SEWAGELIFE(3, "生活污水井")
    ;

    private final Integer code;
    private final String desc;

    WellTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
