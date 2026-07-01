package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * 问题数据来源枚举
 */
@Getter
public enum ProblemTableTypeEnum {

    COMPANY(1, "企业信息"),
    REPORT_INFO(2, "问题上报"),
    PATROL_TASK_POINT(3, "巡检任务点位"),

    ;

    private final Integer code;
    private final String desc;

    ProblemTableTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
