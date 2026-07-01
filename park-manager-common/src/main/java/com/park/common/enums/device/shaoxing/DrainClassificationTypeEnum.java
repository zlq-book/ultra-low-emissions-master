package com.park.common.enums.device.shaoxing;

import lombok.Getter;

/**
 * @ClassName DrainClassificationTypeEnum
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/10 15:36
 * @Version 1.0
 */
@Getter
public enum DrainClassificationTypeEnum {
    INDEX(1, "否决指标"),
    PROBLEM(2, "问题发现"),
    STANDARD(3, "规范建设"),
    ;

    private final Integer code;
    private final String desc;

    DrainClassificationTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Integer getCode(String desc) {
        for (DrainClassificationTypeEnum codeEnum : DrainClassificationTypeEnum.values()) {
            if (codeEnum.getDesc().equals(desc)) {
                return codeEnum.getCode();
            }
        }
        return null;
    }

    public static DrainClassificationTypeEnum getByCode(Long code) {
        for (DrainClassificationTypeEnum codeEnum : DrainClassificationTypeEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }
}
