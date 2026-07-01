package com.park.common.enums;

import lombok.Getter;

/**
 * 公共是否枚举
 */
@Getter
public enum YesNoEnum {
    NO(0, "否"),
    YES(1, "是"),
    ;

    private final Integer code;
    private final String info;

    YesNoEnum(Integer code, String info) {
        this.code = code;
        this.info = info;
    }
}
