package com.park.activiti.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: WangHaiLin
 * @Date: 2023/7/21
 */
@Data
public class FlowFourKPOV implements Serializable {

    private static final long serialVersionUID = 1L;

    //模块类型 1:设备告警模块  2:问题上报模块
    private Integer moduleType;

    //园区管委会员工
    private String  gwhStaff;

    //园区管委会管理员
    private String  gwhManager;

    //测试人员人员
    private String  tester;

    //环保所审核是否通过
    private Boolean isPass;
}
