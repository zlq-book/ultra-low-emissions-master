package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检公司来源枚举
 */
@Getter
public enum PatrolCompanySourceEnum {
    ARTIFICIAL(1, "手工录入"),
    COMPANY_SYNC(2, "企业数据同步"),
    ;

    private final Integer code;
    private final String desc;

    PatrolCompanySourceEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
