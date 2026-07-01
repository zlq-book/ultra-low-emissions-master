package com.park.activiti.domain.dto;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Author: WangHaiLin
 * @Date: 2023/7/21
 */
@Data
public class FlowFiveKPOV implements Serializable {

    private static final long serialVersionUID = 1L;

    //模块类型 1:设备告警模块  2:问题上报模块
    private Integer moduleType;

    //模拟测试消息
    private String message ;

    //多业务审核人员
    private String  busReviewers;

    //当前业务审核人
    private String  busReviewer;

    //多部门负责人
    private List<String>  managerList;

    //当前部门负责人
    private String  manager;

    //部门处置人
    private String  disposer;

    //业务审核人员审核是否通过
    private Boolean isPass;

    //部门负责人是否全部退回
    private Boolean allTasksRejected ;
}
