package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检审核状态枚举
 */
@Getter
public enum PatrolVerifyStatusEnum {
    NORMAL(1, "未审核"),
    PASS(2, "通过"),
    REFUSE(3, "拒绝"),

    ;

    private final Integer code;
    private final String desc;

    PatrolVerifyStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
