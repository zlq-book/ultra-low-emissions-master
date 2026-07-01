package com.park.common.enums;

import lombok.Getter;

/**
 * 档案类型枚举
 */
@Getter
public enum ArchiveTypeEnum {
    PIPE_ARCHIVE(1, "管网档案"),
    RIVER_ARCHIVE(2, "入河排口档案"),
    SEWAGE_WELL_ARCHIVE(3, "雨污井档案"),
    PUMP_STATION_ARCHIVE(4, "泵站档案"),
    ;

    private final Integer code;
    private final String desc;

    ArchiveTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
