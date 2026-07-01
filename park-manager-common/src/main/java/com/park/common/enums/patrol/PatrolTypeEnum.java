package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检类型枚举
 */
@Getter
public enum PatrolTypeEnum {
    EP_FACILITY(1, "环保设施"),
    DRAIN_FACILITY(2, "排水设施"),
    MONITOR_DEVICE(3, "监控设备"),
    ;

    private final Integer code;
    private final String desc;

    PatrolTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
