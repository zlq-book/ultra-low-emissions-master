package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * 处置状态
 * @Author: bigtrack
 * @Date: 2023-12-13
 */
@Getter
public enum HandleProcessState {


    WAIT(1L,"待处置"),
    RETREAT(2L,"已退回"),
    SHARE(3L,"已分配"),
    SUBMIT(4L,"已提交"),
    REVOKE(5L,"已撤回"),
    END(6L,"已处置"),
    ;

    private Long code;
    private String desc;

    HandleProcessState(Long code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static HandleProcessState getByCode(Long code){
        for (HandleProcessState handleState: HandleProcessState.values()) {
            if(handleState.getCode().equals(code)){
                return handleState;
            }
        }
        return null;
    }
}
