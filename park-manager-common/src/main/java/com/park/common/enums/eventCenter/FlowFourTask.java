package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 *
 * 流程4 userTask枚举
 *
 * @Author: WangHaiLin
 * @Date: 2023/7/21
 */
@Getter
public enum FlowFourTask {


    TE_TEST_GWH_STAFF("TE_TEST_GWH_STAFF","","园区管委会安排处置员工"),
    TE_TEST_GWH_MANAGER("TE_TEST_GWH_MANAGER","","园区管委会安排处置管理员"),
    TE_TEST_WHL1("TE_TEST_WHL1","","测试人员：王海林1 审核"),
    TE_TEST_WHL2("TE_TEST_WHL2","","测试人员：王海林2 审核");

    //任务id
    private String id;

    //动态表单配置信息
    private String formConfig;

    //任务名称
    private String name;

    FlowFourTask(String id, String formConfig, String name) {
        this.id = id;
        this.formConfig = formConfig;
        this.name = name;
    }

    public static FlowFourTask getById(String id){
        for (FlowFourTask flowTwoTask: FlowFourTask.values()) {
            if(flowTwoTask.getId().equals(id)){
                return flowTwoTask;
            }
        }
        return null;
    }
}
