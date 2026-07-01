package com.park.common.enums.device;

import lombok.Getter;

/**
 * 设备关联类型枚举
 */
@Getter
public enum DeviceRelationTypeEnum {
    COMPANY(1, "企业"),
    PIPE_ARCHIVE(2, "管网档案"),
    RIVER_ARCHIVE(3, "入河排口档案"),
    RAIN_SEWAGE_WELL_ARCHIVE(4, "雨污井档案"),
    PUMP_STATION_ARCHIVE(5, "泵站档案"),
    ;

    private final Integer code;
    private final String desc;

    DeviceRelationTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
