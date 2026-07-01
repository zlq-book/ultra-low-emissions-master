package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检任务节点状态枚举
 */
@Getter
public enum PatrolTaskPointStatusEnum {
    NOT_PATROL(1, "未巡检"),
    IN_PATROL(2, "巡检中"),
    INSPECTED(3, "已巡检"),
    EXPIRED(4, "已过期"),
    OVERDUE(5, "超期未完成"),
    PAUSE(6, "已停检"),

    ;

    private final Integer code;
    private final String desc;

    PatrolTaskPointStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
