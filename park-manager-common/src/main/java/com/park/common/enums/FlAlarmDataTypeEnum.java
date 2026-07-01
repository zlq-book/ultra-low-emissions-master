package com.park.common.enums;

import lombok.Getter;

/**
 * 设备告警-数据类型枚举
 */
@Getter
public enum FlAlarmDataTypeEnum {
    DEVICE(1, "设备"),
    PIPE_ARCHIVE(2, "管网档案"),
    ;

    private final Integer code;
    private final String desc;

    FlAlarmDataTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Integer getCode(String desc) {
        for (FlAlarmDataTypeEnum codeEnum : FlAlarmDataTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static FlAlarmDataTypeEnum getByCode(Integer code) {
        for (FlAlarmDataTypeEnum codeEnum : FlAlarmDataTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
