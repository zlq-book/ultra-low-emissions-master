package com.park.common.enums.device.shaoxing;

import lombok.Getter;

/**
 * @ClassName DrainScoreEnum
 * @Description 分值枚举类
 * @Author fanxq
 * @Date 2024/9/18 15:30
 * @Version 1.0
 */
@Getter
public enum DrainScoreEnum {
    PROBLEM_SCORE(60, "问题发现"),
    STANDARD_SCORE(30, "规范建设"),
    INTELLIGENT_SCORE(10,"智能监控"),
    SUPERIOR_RECTIFICATION_TASK_SCORE(15, "上级整治任务"),
    SUPERIOR_RECTIFICATION_TASK_OVERDUE_SCORE(15, "上级整治任务超期"),
    RIVER_LAKE_DAILY_PATROLS_SCORE(15, "河湖长日常巡查"),
    RIVER_LAKE_DAILY_PATROLS_OVERDUES_CORE(15, "河湖长日常巡查超期"),
    INTELLIGENT_MONITOR_SCORE(10,"智慧AI预警"),
    DAMAGED_SIGNAGE_SCORE(5, "标识牌破损"),
    MISSING_SIGNAGE_INFORMATION_SCORE(5, "标识牌信息缺失"),
    DRAIN_NOT_REGISTERED_SCORE(10, "排口未备案"),
    DRAIN_INCOMPLETE_INFORMATION_SCORE(5, "排口档案信息不全"),
    ;

    private final Integer code;
    private final String desc;

    DrainScoreEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Integer getCode(String desc) {
        for (DrainScoreEnum codeEnum : DrainScoreEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static DrainScoreEnum getByCode(Long code) {
        for (DrainScoreEnum codeEnum : DrainScoreEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
