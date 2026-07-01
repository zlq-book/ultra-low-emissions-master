package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 *
 * 流程5 处置流程枚举
 *
 * @Author: wanghailin
 * @Date: 2023/11/29
 */
@Getter
public enum FlowFiveTask {
    DX_BUS_REVIEWERS_REVIEW_START("DX_BUS_REVIEWERS_REVIEW_START", "","业务审核人员审核事件"),
    DX_BUS_REVIEWERS_DISTRIBUTION("DX_BUS_REVIEWERS_DISTRIBUTION","","事件派发"),
    DX_DEPARTMENT_HEADER_DISPOSAL("DX_DEPARTMENT_HEADER_DISPOSAL","","多部门负责人处置"),
    DX_DEPARTMENT_DISPOSER_DISPOSAL("DX_DEPARTMENT_DISPOSER_DISPOSAL","","部门处置人处置"),
    DX_BUS_REVIEWERS_REVIEW_END("DX_BUS_REVIEWERS_REVIEW_END","","业务审核人员审核事件");


    //任务id
    private String id;

    //动态表单配置信息
    private String formConfig;

    //任务名称
    private String name;

    FlowFiveTask(String id, String formConfig, String name) {
        this.id = id;
        this.formConfig = formConfig;
        this.name = name;
    }

    public static FlowFiveTask getById(String id){
        for (FlowFiveTask flowFiveTask: FlowFiveTask.values()) {
            if(flowFiveTask.getId().equals(id)){
                return flowFiveTask;
            }
        }
        return null;
    }
}
