package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * 处置状态
 * @Author: WenWeiJing
 * @Date: 2022/1/19
 */
@Getter
public enum HandleState {


    WAIT(1,"待处置"),
    ASSIGN(2,"已指派"),
    ALLOT(3,"已分配"),
    DOING(4,"处置中"),
    SUBMIT(5,"已提交"),
    INFORM(6,"已通知"),
    ARRANGE(9,"已安排"),
    FINISH(7,"已处置"),
    MISS(8,"已忽略"),
    ;

    private Integer code;
    private String desc;

    HandleState(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static HandleState getByCode(Integer code){
        for (HandleState handleState:HandleState.values()) {
            if(handleState.getCode().equals(code)){
                return handleState;
            }
        }
        return null;
    }
}
