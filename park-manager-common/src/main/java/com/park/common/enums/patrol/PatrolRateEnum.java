package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检类型枚举
 */
@Getter
public enum PatrolRateEnum {
    DAY(1, "日检"),
    WEEK(2, "周检"),
    MONTH(3, "月检"),
    COUNT(4, "次检"),
    ;

    private final Integer code;
    private final String desc;

    PatrolRateEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
