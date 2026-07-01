package com.park.activiti.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/16
 */
@Data
public class FlowTwoKPOV implements Serializable {

    private static final long serialVersionUID = 1L;

    //模块类型 1:设备告警模块  2:问题上报模块
    private Integer moduleType;

    //生态办负责人
    private String  eodPrincipal;

    //环保所负责人
    private String  hbsPrincipal;

    //生态办分配的执行人员
    private String  eodExecutor;

    //环保所分配的执行人员
    private String  hbsExecutor;

    //生态办审核是否通过
    private Boolean eodIsPass;

    //环保所审核是否通过
    private Boolean hbsIsPass;
}
