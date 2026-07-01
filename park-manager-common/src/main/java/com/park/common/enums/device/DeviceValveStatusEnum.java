package com.park.common.enums.device;

import lombok.Getter;

/**
 * 设备阀门状态枚举
 */
@Getter
public enum DeviceValveStatusEnum {
    CLOSE(0, "关"),
    OPEN(1, "开"),
    ;

    private final Integer code;
    private final String desc;

    DeviceValveStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
