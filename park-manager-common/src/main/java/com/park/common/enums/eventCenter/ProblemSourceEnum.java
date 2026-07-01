package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * 问题来源枚举
 */
@Getter
public enum ProblemSourceEnum {
    COMPANY_WATER_BALANCE_ABNORMAL(1, "水平衡核算异常"),
    MOBILE_MANUAL_REPORT(2, "移动端手动上报"),
    PATROL_FACILITY_ABNORMAL(3, "提交巡检设施异常"),
    PATROL_TASK_EXPIRED(4, "巡检任务过期"),
    PATROL_TASK_OVERDUE(5, "巡检任务超期未完成"),

    ;

    private final Integer code;
    private final String desc;

    ProblemSourceEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
