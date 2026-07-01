package com.park.common.enums;

import lombok.Getter;

/**
 * 设备告警-报警问题枚举
 */
@Getter
public enum FlAlarmNameEnum {
    DATA_ALARM("{}触发报警值", null, null),

    RAIN_SEWAGE_WALE_EC("疑似雨天有污水进入雨水管网", "雨水告警", "液位+电导率"),
    SUNNY_SEWAGE_WALE_EC("疑似晴天有污水进入雨水管网", "雨水告警", "液位+电导率"),
    SUNNY_CLEAN_WALE_EC("疑似晴天有净水排入雨水管网", "雨水告警", "液位+电导率"),

    RAIN_SEWAGE_WALE_PH("疑似雨天有污水进入雨水管网", "雨水告警", "液位+PH"),
    SUNNY_SEWAGE_WALE_PH("疑似晴天有污水进入雨水管网", "雨水告警", "液位+PH"),
    SUNNY_CLEAN_WALE_PH("疑似晴天有净水排入雨水管网", "雨水告警", "液位+PH"),

    SUNNY_WALE_ABNORMAL("晴天雨水管网液位异常", "雨水告警", "液位"),

    DIVERT_ABNORMAL("疑似管网雨污分流异常", "污水告警", "液位"),
    ;

    /**
     * 报警问题
     */
    private final String alarmName;

    /**
     * 预警单位（树状图统计）
     */
    private final String sensor;

    /**
     * 点位标识，展示统计表格字段
     */
    private final String pointMark;

    FlAlarmNameEnum(String alarmName, String sensor, String pointMark) {
        this.alarmName = alarmName;
        this.sensor = sensor;
        this.pointMark = pointMark;
    }

}
