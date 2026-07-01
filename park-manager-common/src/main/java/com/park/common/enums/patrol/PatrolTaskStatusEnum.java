package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检任务状态枚举
 */
@Getter
public enum PatrolTaskStatusEnum {
    NORMAL(1, "正常"),
    PAUSE(2, "暂停"),

    ;

    private final Integer code;
    private final String desc;

    PatrolTaskStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
