package com.park.common.enums;

import lombok.Getter;

/**
 * 角色类型枚举
 */
@Getter
public enum SysRoleTypeEnum {

    SYS_MANGER(0,"系统管理员"),
    PARK_MANAGER(1, "园区管理员"),
    PARK_STAFF(2, "园区普通人员"),
    PATROL(3, "巡检"),
    COMPANY(4, "企业"),
    ;

    private final Integer code;
    private final String desc;

    SysRoleTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
