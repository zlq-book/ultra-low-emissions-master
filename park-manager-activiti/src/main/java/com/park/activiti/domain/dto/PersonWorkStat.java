package com.park.activiti.domain.dto;

import java.util.List;

import lombok.Data;

/**
 * 人员工作统计
 * @Author: WenWeiJing
 * @Date: 2022/2/4
 */
@Data
public class PersonWorkStat {

    /**
     * 参与工作人员数量
     */
   private Integer totalPerson;

    /**
     * 总处理数量
     */
   private Integer totalHandled;

    /**
     * 总处理报警数量
     */
   private Integer totalHandledAlarm;

    /**
     * 总处理问题数量
     */
   private Integer totalHandledProblem;


    /**
     * 处理人员信息
     */
    private List<StatHandledDetail>  statHandledPerson;
}
