package com.park.common.enums;

import lombok.Getter;

/**
 * 系统角色枚举
 */
@Getter
public enum SysRoleEnum {
    ADMIN("admin", "超级管理员"),

    GWH_MANAGER("gwh_manager", "园区管委会管理员"),
    GWH_STAFF("gwh_staff", "园区管委会员工"),
    HBS_MANAGER("hbs_manager", "环保所管理员"),
    HBS_STAFF("hbs_staff", "环保所员工"),
    STB_MANAGER("stb_manager", "生态办管理员"),
    STB_STAFF("stb_staff", "生态办员工"),
    CJZ_MANAGER("cjz_manager", "村建站管理员"),
    CJZ_STAFF("cjz_staff", "村建站员工"),

    PATROL_MANAGER("patrol_manager", "外部巡检管理员"),
    PATROL_STAFF("patrol_staff", "外部巡检员工"),
    COMPANY_MANAGER("company_manager", "企业管理员"),
    COMPANY_STAFF("company_staff", "企业员工"),

    EARTH_SEWAGE("earth_sewage","大地污水公司")
    ;

    private final String code;
    private final String info;

    SysRoleEnum(String code, String info) {
        this.code = code;
        this.info = info;
    }
}
