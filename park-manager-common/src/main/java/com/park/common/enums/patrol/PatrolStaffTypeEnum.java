package com.park.common.enums.patrol;

import lombok.Getter;

/**
 * 巡检人员类型枚举
 */
@Getter
public enum PatrolStaffTypeEnum {
    MANAGER(1, "管理员"),
    STAFF(2, "巡检人员"),
    ;

    private final Integer code;
    private final String desc;

    PatrolStaffTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
