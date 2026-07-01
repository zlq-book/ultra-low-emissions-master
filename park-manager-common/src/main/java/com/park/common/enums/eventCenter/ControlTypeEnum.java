package com.park.common.enums.eventCenter;

import lombok.Getter;

@Getter
public enum ControlTypeEnum {

    SELECT("select", "下拉框"),
    RADIO("radio", "单选框" ),
    DATE("date", "日期框"),
    FILE("file", "文件框"),
    TEXTAREA("textarea", "多行文本框");

    private String controlType;

    private String desc;

    ControlTypeEnum(String controlType, String desc) {
        this.controlType = controlType;
        this.desc = desc;
    }
}
