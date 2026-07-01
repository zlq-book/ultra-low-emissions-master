package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/22
 */
@Getter
public enum ProblemType {

    ABNORMAL_INSPECTION(1,"巡检异常"),
    SUPERVISION_REPORT(2,"监管上报");

    private Integer code;
    private String desc;

    ProblemType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ProblemType getByCode(Integer code){
        for (ProblemType problemType:ProblemType.values()) {
            if(problemType.getCode().equals(code)){
                return problemType;
            }
        }
        return null;
    }
}
