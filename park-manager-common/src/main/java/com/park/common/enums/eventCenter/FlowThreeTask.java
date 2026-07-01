package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 *
 * 流程3 userTask枚举
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Getter
public enum FlowThreeTask {

    FTR_EOD_ALLOT_EXECUTOR("FTR_EOD_ALLOT_EXECUTOR", "","生态办安排处置人员"),
    FTR_EOD_FEEDBACK("FTR_EOD_FEEDBACK","","生态办处置结果反馈"),
    FTR_EOD_AUDIT("FTR_EOD_AUDIT","","生态办负责人审核"),
    FTR_VCD_ALLOT_EXECUTOR("FTR_VCD_ALLOT_EXECUTOR","","村建站安排处置人员"),
    FTR_VCD_FEEDBACK("FTR_VCD_FEEDBACK","","村建站处置结果反馈"),
    FTR_VCD_AUDIT("FTR_VCD_AUDIT","","村建站负责人审核");


    //任务id
    private String id;

    //动态表单配置信息
    private String formConfig;

    //任务名称
    private String name;

    FlowThreeTask(String id, String formConfig, String name) {
        this.id = id;
        this.formConfig = formConfig;
        this.name = name;
    }

    public static FlowThreeTask getById(String id){
        for (FlowThreeTask flowTwoTask: FlowThreeTask.values()) {
            if(flowTwoTask.getId().equals(id)){
                return flowTwoTask;
            }
        }
        return null;
    }
}
