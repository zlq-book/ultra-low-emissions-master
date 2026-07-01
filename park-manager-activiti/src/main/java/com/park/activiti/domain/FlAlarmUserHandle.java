package com.park.activiti.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 告警信息用户处理数据对象 fl_alarm_user_handle
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@Accessors(chain = true)
@TableName("fl_alarm_user_handle")
public class FlAlarmUserHandle extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 告警信息表id
     */
    private Long alarmId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 序列号
     */
    private String serialNumber;
    /**
     * 设备类型
     */
    private Long deviceType;
    /**
     * 设备位置
     */
    private String devicePlace;
    /**
     * 报警数值
     */
    private String alarmData;
    /**
     * 上报时间
     */
    private Date reportTime;
    /**
     * 流程1处置状态
     1:待处置（任务第一节点待开始）
     2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）
     3:已分配（负责人分配给处置人员）
     4:处置中（点击处置按钮后到提交前）
     5:已提交（提交处置结果，园区管委会审核）
     6:已通知（超时未整改/整改审核不通过，通知环保所负责人）
     不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知
     7:已处置（提交处置结果并审核通过了）
     8:误报
     9:已安排（环保所负责人安排处置人员）

     2.3流程处置状态
     1.待处置（任务第一节点待开始）
     3.已分配（负责人分配给处置人员）
     4.处置中（点击处置按钮后到提交前）
     5.已提交（提交处置结果，等待审核）
     6.已处置（提交处置结果并审核通过了）
     */
    private Long handleState;
    /**
     * 处置结果
     */
    private String handleResult;

    /**
     * 处置图片，多个逗号分割
     */
    private String handlePic;

    /**
     * 处置时间
     */
    private Date handleTime;
    /**
     * 处置人员id
     */
    private Long handleId;
    /**
     * 流程key
     */
    private String flowId;

    /**
     * 0:未处置过任务，1：处置过任务
     */
    private Long handled;

    /**
     * 流程实例id
     */
    private String flowInstanceId;

    /**
     * 子流程部门id
     */
    private Long subDeptId;

    /**
     * 候选任务id
     */
    private String taskId;
    /**
     * 用户任务节点id
     */
    private String userTaskId;
    /**
     * 是否能处理任务
     1:能，2：否
     */
    private Long isProcessTask;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 企业整改截止时间
     */
    private Date deadline;

}
