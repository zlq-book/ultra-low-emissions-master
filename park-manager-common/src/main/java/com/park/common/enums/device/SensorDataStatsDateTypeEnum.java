package com.park.common.enums.device;

import lombok.Getter;

/**
 * 传感器统计时间类型枚举
 */
@Getter
public enum SensorDataStatsDateTypeEnum {
    FIVE_MINUTE(1, "5分钟"),
    ONE_HOUR(2, "1小时"),
    FOUR_HOUR(4, "4小时")
    ;

    private final Integer code;
    private final String desc;

    SensorDataStatsDateTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
