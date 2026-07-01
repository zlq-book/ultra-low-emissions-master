package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 *
 * 流程1 userTask枚举
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Getter
public enum FlowOneTask {

    FO_PARK_MAGE_AUDIT("FO_PARK_MAGE_AUDIT", "","园区管委会负责人审核"),
    //    FO_ASSIGN_FIRM_OR_DEPT_PRINCIPAL("FO_ASSIGN_FIRM_OR_DEPT_PRINCIPAL","","指派企业或其它部门负责人"),
    FO_FIRM_ASSIGN_EXECUTOR("FO_FIRM_ASSIGN_EXECUTOR","","企业分配执行人"),
    FO_MEND_FEEDBACK("FO_MEND_FEEDBACK","","企业整改情况反馈"),
    FO_MEND_FAIL("FO_MEND_FAIL","","期限内整改未完成"),
    FO_PARK_MAGE_AGAIN_AUDIT("FO_PARK_MAGE_AGAIN_AUDIT","","园区管委会负责人审核"),
    FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL("FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL","","指派企业或通知环保所负责人"),
    FO_ASSIGN_EXECUTOR("FO_ASSIGN_EXECUTOR","","环保所负责人分配执行人"),
    FO_EXECUTE_FEEDBACK("FO_EXECUTE_FEEDBACK","","环保所现场执法反馈"),
    FO_C_DEPT_EXECUTOR("FO_C_DEPT_EXECUTOR","","部门分配执行人"),
    FO_SCENE_RESULT_FEEDBACK("FO_SCENE_RESULT_FEEDBACK","","现场排查结果反馈");


    //任务id
    private String id;

    //动态表单配置信息
    private String formConfig;

    //任务名称
    private String name;

    FlowOneTask(String id, String formConfig, String name) {
        this.id = id;
        this.formConfig = formConfig;
        this.name = name;
    }

    public static FlowOneTask getById(String id){
        for (FlowOneTask flowOneTask:FlowOneTask.values()) {
            if(flowOneTask.getId().equals(id)){
                return flowOneTask;
            }
        }
        return null;
    }
}
