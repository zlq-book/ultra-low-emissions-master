package com.park.common.enums;

import lombok.Getter;

/**
 * 企业排水数据来源枚举
 */
@Getter
public enum CompanyDrainSourceEnum {
    MANUAL(1, "手工填报"),
    MONITOR(2, "设备监测"),
    ;

    private final Integer code;
    private final String desc;

    CompanyDrainSourceEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
