package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检任务情况枚举
 */
@Getter
public enum PatrolTaskConditionEnum {
    NORMAL(1, "正常"),
    ABNORMAL(2, "异常"),

    ;

    private final Integer code;
    private final String desc;

    PatrolTaskConditionEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
