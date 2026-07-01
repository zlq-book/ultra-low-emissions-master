package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/24
 */
@Getter
public enum FlowTwoRoleType {

    EDO(1, FlowTwoTask.FT_EOD_ALLOT_EXECUTOR),
    HBS(2, FlowTwoTask.FT_HBS_ALLOT_EXECUTOR);

    //id
    private Integer code;

    //动态表单配置信息
    private FlowTwoTask flowTwoTask;

    FlowTwoRoleType(Integer code, FlowTwoTask flowTwoTask) {
        this.code = code;
        this.flowTwoTask = flowTwoTask;
    }

    public static FlowTwoRoleType getByCode(Integer code){
        for (FlowTwoRoleType flowOneTask:FlowTwoRoleType.values()) {
            if(flowOneTask.getCode().equals(code)){
                return flowOneTask;
            }
        }
        return null;
    }

    public static FlowTwoRoleType getByUserTaskId(String userTaskId){
        for (FlowTwoRoleType flowOneTask:FlowTwoRoleType.values()) {
            if(flowOneTask.getFlowTwoTask().getId().equals(userTaskId)){
                return flowOneTask;
            }
        }
        return null;
    }
}
