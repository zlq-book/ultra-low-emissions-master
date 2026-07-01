package com.park.activiti.domain.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 *  流程一全局流程变量
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Data
public class FlowOneKPOV implements Serializable {

    private static final long serialVersionUID = 1L;

    //模块类型 1:设备告警模块  2:问题上报模块
    private Integer moduleType;

    //园区管委会负责人
    private String  parkUsers;

    //第一次审核是否通过
    private Boolean isPass;

    //指派的部门候选人集合
    private List<String> deptCollection;

    //指派的部门
    private String depts;

    //指派的企业负责人
    private String mecitp;

    //企业分配的执行人
    private String  companyExecutor;

    //整改审核
    private Boolean againPass;

    //是否指派企业负责人
    private Boolean isSetMecitp;

    //整改超时时间 yyyy-MM-dd'T'HH:mm:ss
    private String mendOutDate;

    //环保所负责人
    private String hbsPrincipal;

    //环保所分配的执行人
    private String hbsExecutor;


}
