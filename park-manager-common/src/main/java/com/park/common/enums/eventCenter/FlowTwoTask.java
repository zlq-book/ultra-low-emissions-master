package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 *
 * 流程2 userTask枚举
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Getter
public enum FlowTwoTask {

    FT_EOD_ALLOT_EXECUTOR("FT_EOD_ALLOT_EXECUTOR", "","生态办安排处置人员"),
    FT_EOD_FEEDBACK("FT_EOD_FEEDBACK","","生态办处置结果反馈"),
    FT_EOD_AUDIT("FT_EOD_AUDIT","","生态办负责人审核"),
    FT_HBS_ALLOT_EXECUTOR("FT_HBS_ALLOT_EXECUTOR","","环保所安排处置人员"),
    FT_HBS_FEEDBACK("FT_HBS_FEEDBACK","","环保所处置结果反馈"),
    FO_HBS_AUDIT("FO_HBS_AUDIT","","环保所负责人审核");


    //任务id
    private String id;

    //动态表单配置信息
    private String formConfig;

    //任务名称
    private String name;

    FlowTwoTask(String id, String formConfig, String name) {
        this.id = id;
        this.formConfig = formConfig;
        this.name = name;
    }

    public static FlowTwoTask getById(String id){
        for (FlowTwoTask flowTwoTask: FlowTwoTask.values()) {
            if(flowTwoTask.getId().equals(id)){
                return flowTwoTask;
            }
        }
        return null;
    }
}
