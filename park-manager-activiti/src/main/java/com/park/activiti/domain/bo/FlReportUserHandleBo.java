package com.park.activiti.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * 问题上报用户处理数据业务对象 fl_report_user_handle
 *
 * @author wneweijing
 * @date 2022-01-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("问题上报用户处理数据业务对象")
public class FlReportUserHandleBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class })
    private Long userId;

    /**
     * 问题上报id
     */
    @ApiModelProperty(value = "问题上报id")
    @NotBlank(message="问题上报id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long reportInfoId;

    /**
     * 问题位置
     */
    @ApiModelProperty(value = "问题位置", required = true)
    @NotBlank(message = "问题位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String problemPlace;

    /**
     * 问题类型
     1:巡检异常
     2:监管上报
     */
    @ApiModelProperty(value = "问题类型 1:巡检异常 2:监管上报", required = true)
    @NotNull(message = "问题类型 1:巡检异常 2:监管上报不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long problemType;

    /**
     * 问题描述
     */
    @ApiModelProperty(value = "问题描述", required = true)
    @NotBlank(message = "问题描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String problemDescribe;

    /**
     * 图片，多张图片逗号分隔
     */
    @ApiModelProperty(value = "图片，多张图片逗号分隔 ", required = true)
    @NotBlank(message = "图片，多张图片逗号分隔 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String image;

    /**
     * 上报用户
     */
    @ApiModelProperty(value = "上报用户", required = true)
    @NotNull(message = "上报用户不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long reportId;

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
        "6.已处置（提交处置结果并审核通过了）", required = true)
    @NotNull(message = "流程1处置状态\n" +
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
        "6.已处置（提交处置结果并审核通过了）", groups = { AddGroup.class, EditGroup.class })
    private Long handleState;

    @ApiModelProperty(value = "流程处置状态集合")
    private List<Long> handleStates;

    /**
     * 处置人员id
     */
    @ApiModelProperty(value = "处置人员id", required = true)
    @NotNull(message = "处置人员id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handleId;

    /**
     * 处置时间
     */
    @ApiModelProperty(value = "处置时间 ", required = true)
    @NotNull(message = "处置时间 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date handleTime;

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
     * 流程id
     */
    @ApiModelProperty(value = "流程id", required = true)
    @NotBlank(message = "流程id不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @ApiModelProperty(value = "流程实例id", required = true)
    @NotBlank(message = "流程实例id不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 是否能处理任务
     1:能，2：否
     */
    @ApiModelProperty(value = "是否能处理任务 1:能，2：否", required = true)
    @NotNull(message = "是否能处理任务 1:能，2：否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isProcessTask;

    /**
     * 用户任务节点id
     */
    @ApiModelProperty(value = "用户任务节点id", required = true)
    @NotBlank(message = "用户任务节点id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userTaskId;

    /**
     * 企业整改截止时间
     */
    @ApiModelProperty("企业整改截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline;

}
