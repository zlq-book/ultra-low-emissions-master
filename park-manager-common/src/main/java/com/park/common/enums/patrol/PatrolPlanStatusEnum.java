package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检计划状态枚举
 */
@Getter
public enum PatrolPlanStatusEnum {
    NORMAL(1, "正常"),
    PAUSE(2, "暂停"),

    ;

    private final Integer code;
    private final String desc;

    PatrolPlanStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
