package com.park.activiti.domain.bo;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 告警信息用户处理数据业务对象 fl_alarm_user_handle
 *
 * @author wenweijing
 * @date 2022-01-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("告警信息用户处理数据业务对象")
public class FlAlarmUserHandleBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 告警信息表id
     */
    @ApiModelProperty(value = "告警信息表id", required = true)
    @NotNull(message = "告警信息表id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmId;

    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称", required = true)
    @NotBlank(message = "设备名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deviceName;

    /**
     * 序列号
     */
    @ApiModelProperty(value = "序列号", required = true)
    @NotBlank(message = "序列号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String serialNumber;

    /**
     * 设备类型
     */
    @ApiModelProperty(value = "设备类型", required = true)
    @NotNull(message = "设备类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deviceType;

    /**
     * 设备位置
     */
    @ApiModelProperty(value = "设备位置", required = true)
    @NotBlank(message = "设备位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String devicePlace;

    /**
     * 报警数值
     */
    @ApiModelProperty(value = "报警数值", required = true)
    @NotBlank(message = "报警数值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String alarmData;

    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间", required = true)
    @NotNull(message = "上报时间不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @ApiModelProperty(value = "流程1处置状态\n" +
        "1:待处置（任务第一节点待开始）\n" +
        "2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n" +
        "3:已分配（负责人分配给处置人员）\n" +
        "4:处置中（点击处置按钮后到提交前）\n" +
        "5:已提交（提交处置结果，园区管委会审核）\n" +
        "6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n" +
        "    不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n" +
        "7:已处置（提交处置结果并审核通过了）\n" +
        "8:误报\n" +
        "9:已安排（环保所负责人安排处置人员）\n"+
        "\n" +
        "2.3流程处置状态\n" +
        "1.待处置（任务第一节点待开始）\n" +
        "3.已分配（负责人分配给处置人员）\n" +
        "4.处置中（点击处置按钮后到提交前）\n" +
        "5.已提交（提交处置结果，等待审核）\n" +
        "6.已处置（提交处置结果并审核通过了）",required = true)

    @NotBlank(message = "处置结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handleState;

    @ApiModelProperty(value = "流程处置状态集合")
    private List<Long> handleStates;

    /**
     * 处置结果
     */
    @ApiModelProperty(value = "处置结果", required = true)
    @NotBlank(message = "处置结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String handleResult;

    /**
     * 处置图片，多个逗号分割
     */
    @ApiModelProperty("处置图片，多个逗号分割")
    private String handlePic;

    /**
     * 处置时间
     */
    @ApiModelProperty(value = "处置时间", required = true)
    @NotNull(message = "处置时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date handleTime;

    /**
     * 处置人员id
     */
    @ApiModelProperty(value = "处置人员id", required = true)
    @NotNull(message = "处置人员id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handleId;

    /**
     * 流程key
     */
    @ApiModelProperty(value = "流程key", required = true)
    @NotBlank(message = "流程key不能为空", groups = { AddGroup.class, EditGroup.class })
    private String flowId;


    /**
     * 0:未处置过任务，1：处置过任务
     */
    @ApiModelProperty("0:未处置过任务，1：处置过任务")
    @NotBlank(message = "0:未处置过任务，1：处置过任务", groups = { AddGroup.class, EditGroup.class })
    private Long handled;

    /**
     * 流程实例id
     */
    @ApiModelProperty(value = "流程实例id ", required = true)
    @NotBlank(message = "流程实例id 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String flowInstanceId;
    /**
     * 子流程部门id
     */
    @ApiModelProperty("子流程部门id ")
    private Long subDeptId;

    /**
     * 候选任务id
     */
    @ApiModelProperty(value = "候选任务id", required = true)
    @NotBlank(message = "候选任务id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskId;

    /**
     * 用户任务节点id
     */
    @ApiModelProperty(value = "用户任务节点id", required = true)
    @NotBlank(message = "用户任务节点id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userTaskId;

    /**
     * 是否能处理任务
     1:能，2：否
     */
    @ApiModelProperty(value = "是否能处理任务 1:能，2：否", required = true)
    @NotNull(message = "是否能处理任务 1:能，2：否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isProcessTask;

    /**
     * 企业整改截止时间
     */
    @ApiModelProperty("企业整改截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline;
}
