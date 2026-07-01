package com.park.common.enums.device;


import lombok.Getter;

/**
 * 管网类型枚举
 */
@Getter
public enum PipeTypeEnum {

    WATER(1, "雨水管网"),
    SEWAGE(2, "工业污水管网"),
    LIFE(3, "生活污水管网"),
    PRETREATMENT(4, "预处理厂管网")
    ;

    private final Integer code;
    private final String desc;

    PipeTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
