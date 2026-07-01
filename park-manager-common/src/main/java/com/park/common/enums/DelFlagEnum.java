package com.park.common.enums;

import lombok.Getter;

/**
 * 删除状态枚举
 */
@Getter
public enum DelFlagEnum {
    OK(0, "正常"),
    DELETED(2, "删除"),
    ;

    private final Integer code;
    private final String info;

    DelFlagEnum(Integer code, String info) {
        this.code = code;
        this.info = info;
    }

    public static Integer getCode(String info) {
        for (DelFlagEnum codeEnum : DelFlagEnum.values()) {
            if (codeEnum.getInfo().equals(info)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

}
