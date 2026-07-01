package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检设施状态枚举
 */
@Getter
public enum PatrolFacilityStatusEnum {
    NORMAL(1, "正常"),
    ABNORMAL(2, "异常"),

    ;

    private final Integer code;
    private final String desc;

    PatrolFacilityStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
