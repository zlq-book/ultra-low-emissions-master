package com.park.activiti.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 问题上报用户处理数据视图对象 fl_report_user_handle
 *
 * @author wneweijing
 * @date 2022-01-18
 */
@Data
@ApiModel("问题上报用户处理数据视图对象")
@ExcelIgnoreUnannotated
public class FlReportUserHandleVo {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ApiModelProperty("")
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 问题上报id
     */
    @ApiModelProperty("问题上报id")
    private Long reportInfoId;

    /**
     * 问题名称
     */
    @ApiModelProperty("问题名称")
    private String problemName;

    /**
     * 问题位置
     */
    @ExcelProperty(value = "问题位置")
    @ApiModelProperty("问题位置")
    private String problemPlace;

    /**
     * 问题类型
     1:巡检异常
     2:监管上报
     */
    @ApiModelProperty("问题类型 1:巡检异常 2:监管上报")
    private Long problemType;

    @ApiModelProperty("问题类型str")
    @ExcelProperty(value = "问题类型")
    private String problemTypeStr;

    /**
     * 问题描述
     */
    @ExcelProperty(value = "问题描述")
    @ApiModelProperty("问题描述")
    private String problemDescribe;

    /**
     * 图片，多张图片逗号分隔
     */
    @ApiModelProperty("图片，多张图片逗号分隔 ")
    private String image;

    /**
     * 上报用户
     */
    @ApiModelProperty("上报用户")
    private Long reportId;

    /**
     * 上报时间
     */
    @ExcelProperty(value = "上报时间")
    @ApiModelProperty("上报时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime;


    @ApiModelProperty("上报人员姓名")
    @ExcelProperty(value = "上报人员")
    private String reportName;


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
    @ApiModelProperty("流程1处置状态\n" +
        "    1:待处置（任务第一节点待开始）\n" +
        "    2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n" +
        "    3:已分配（负责人分配给处置人员）\n" +
        "    4:处置中（点击处置按钮后到提交前）\n" +
        "    5:已提交（提交处置结果，园区管委会审核）\n" +
        "    6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n" +
        "        不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n" +
        "    7:已处置（提交处置结果并审核通过了）\n" +
        "    8:误报\n" +
        "    9:已安排（环保所负责人安排处置人员）\n" +
        "\n" +
        "    2.3流程处置状态\n" +
        "    1.待处置（任务第一节点待开始）\n" +
        "    3.已分配（负责人分配给处置人员）\n" +
        "    4.处置中（点击处置按钮后到提交前）\n" +
        "    5.已提交（提交处置结果，等待审核）\n" +
        "    6.已处置（提交处置结果并审核通过了）")
    private Long handleState;

    @ApiModelProperty("处置状态str")
    @ExcelProperty(value = "处置状态")
    private String handleStateStr;

    /**
     * 处置人员id
     */
    @ApiModelProperty("处置人员id")
    private Long handleId;

    @ApiModelProperty("处置人员名称")
    @ExcelProperty(value = "处置人员")
    private String handleName;

    /**
     * 处置时间
     */
    @ExcelProperty(value = "处置时间")
    @ApiModelProperty("处置时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date handleTime;

    /**
     * 处置结果
     */
    @ExcelProperty(value = "处置结果")
    @ApiModelProperty("处置结果")
    private String handleResult;

    /**
     * 处置图片，多个逗号分割
     */
    @ApiModelProperty("处置图片，多个逗号分割")
    private String handlePic;

    /**
     * 流程id
     */
    @ApiModelProperty("流程id")
    private String flowId;

    /**
     * 0:未处置过任务，1：处置过任务
     */
    @ApiModelProperty("0:未处置过任务，1：处置过任务")
    private Long handled;

    /**
     * 流程实例id
     */
    @ApiModelProperty("流程实例id")
    private String flowInstanceId;

    /**
     * 子流程部门id
     */
    @ApiModelProperty("子流程部门id ")
    private Long subDeptId;

    /**
     * 候选任务id
     */
    @ApiModelProperty("候选任务id")
    private String taskId;

    /**
     * 是否能处理任务
     1:能，2：否
     */
    @ApiModelProperty("是否能处理任务 1:能，2：否")
    private Long isProcessTask;

    /**
     * 用户任务节点id
     */
    @ApiModelProperty("用户任务节点id")
    private String userTaskId;

    /**
     * 企业整改截止时间
     */
    @ApiModelProperty("企业整改截止时间")
    @ExcelProperty(value = "企业整改截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline;

    @ApiModelProperty("根据id查询时返回能处理的表单数据")
    private List<ActWorkflowFormDataDTO> formDatas;


    /**
     * 点位经度
     */
    @ApiModelProperty(value = "点位经度")
    private BigDecimal pointLongitude;

    /**
     * 点位纬度
     */
    @ApiModelProperty(value = "点位纬度")
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    @ApiModelProperty(value = "点位末端经度")
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    @ApiModelProperty(value = "点位末端纬度")
    private BigDecimal pointLatitudeEnd;

}
