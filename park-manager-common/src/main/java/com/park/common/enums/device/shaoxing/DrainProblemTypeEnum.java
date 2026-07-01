package com.park.common.enums.device.shaoxing;

import lombok.Getter;

/**
 * @ClassName DrainProblemTypeEnum
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/10 15:57
 * @Version 1.0
 */
@Getter
public enum DrainProblemTypeEnum {
    CENTRAL_SUPERVISION(1L, "中央督办"),
    PROVINCIAL_SUPERVISION(2L, "省级督办"),
    MUNICIPAL_SUPERVISION(3L, "市级督办"),
    SUPERIOR_RECTIFICATION_TASK(4L, "上级整治任务"),
    RIVER_LAKE_DAILY_PATROLS(5L, "河湖长日常巡查"),
    DAMAGED_SIGNAGE(6L, "标识牌破损"),
    MISSING_SIGNAGE_INFORMATION(7L, "标识牌信息缺失"),
    DRAIN_NOT_REGISTERED(8L, "排口未备案"),
    DRAIN_INCOMPLETE_INFORMATION(9L, "排口档案信息不全"),
    IDENTIFICATION_NOT_SET_UP(10L, "标识标牌未设置"),
    ;

    private final Long code;
    private final String desc;

    DrainProblemTypeEnum(Long code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Long getCode(String desc) {
        for (DrainProblemTypeEnum codeEnum : DrainProblemTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static DrainProblemTypeEnum getByCode(Long code) {
        for (DrainProblemTypeEnum codeEnum : DrainProblemTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
