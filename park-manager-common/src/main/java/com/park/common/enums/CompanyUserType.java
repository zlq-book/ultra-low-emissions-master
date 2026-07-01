package com.park.common.enums;

/**
 * @ClassName CompanyUserType
 * @Description TODO
 * @Author fanxq
 * @Date 2023/9/8 10:29
 * @Version 1.0
 */
public enum CompanyUserType {
    MANAGER("0", "负责人"), STAFF("1", "普通员工");

    private final String code;
    private final String info;

    CompanyUserType(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public String getCode() {
        return code;
    }

    public String getInfo() {
        return info;
    }
}
