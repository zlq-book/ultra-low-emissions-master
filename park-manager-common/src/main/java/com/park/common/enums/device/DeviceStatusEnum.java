package com.park.common.enums.device;

import lombok.Getter;

/**
 * 设备状态枚举
 */
@Getter
public enum DeviceStatusEnum {
    OFFLINE(1, "离线"),
    NORMAL(2, "正常"),
    ALARM(3, "报警"),
    FAULT(4, "故障"),
    ;

    private final Integer code;
    private final String desc;

    DeviceStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
