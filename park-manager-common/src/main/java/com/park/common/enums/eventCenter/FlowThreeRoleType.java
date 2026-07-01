package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/24
 */
@Getter
public enum FlowThreeRoleType {

    EDO(1, FlowThreeTask.FTR_EOD_ALLOT_EXECUTOR),
    VCD(3, FlowThreeTask.FTR_VCD_ALLOT_EXECUTOR);

    //id
    private Integer code;

    private FlowThreeTask flowThreeTask;

    FlowThreeRoleType(Integer code, FlowThreeTask flowThreeTask) {
        this.code = code;
        this.flowThreeTask = flowThreeTask;
    }

    public static FlowThreeRoleType getByCode(Integer code){
        for (FlowThreeRoleType flowThreeRoleType: FlowThreeRoleType.values()) {
            if(flowThreeRoleType.getCode().equals(code)){
                return flowThreeRoleType;
            }
        }
        return null;
    }

    public static FlowThreeRoleType getByUserTaskId(String userTaskId){
        for (FlowThreeRoleType flowThreeRoleType:FlowThreeRoleType.values()) {
            if(flowThreeRoleType.getFlowThreeTask().getId().equals(userTaskId)){
                return flowThreeRoleType;
            }
        }
        return null;
    }
}
