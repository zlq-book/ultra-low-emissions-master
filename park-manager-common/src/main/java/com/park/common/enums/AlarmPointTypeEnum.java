package com.park.common.enums;

import lombok.Getter;

/**
 * 设备告警-数据类型枚举
 */
@Getter
public enum AlarmPointTypeEnum {
    DEVICE(1L, "设备"),
    WENTISHANGBAO(2L, "问题上报"),
    XUNJIANWENHU(3L, "巡检维护"),
    XITONGSHANGBAO(4L, "系统上报"),
    ;

    private final Long code;
    private final String desc;

    AlarmPointTypeEnum(Long code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Long getCode(String desc) {
        for (AlarmPointTypeEnum codeEnum : AlarmPointTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static AlarmPointTypeEnum getByCode(Long code) {
        for (AlarmPointTypeEnum codeEnum : AlarmPointTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
