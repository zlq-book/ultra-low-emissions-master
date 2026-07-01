package com.park.activiti.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.DeviceAlarmInfo;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;
import com.park.common.enums.device.DeviceTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 告警信息用户处理数据视图对象 fl_alarm_user_handle
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@ApiModel("告警信息用户处理数据视图对象")
@ExcelIgnoreUnannotated
public class FlAlarmUserHandleVo extends BaseVo {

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
     * 告警信息表id
     */
    @ApiModelProperty("告警信息表id")
    private Long alarmId;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    @ApiModelProperty("设备名称")
    private String deviceName;

    /**
     * 序列号
     */
    @ExcelProperty(value = "序列号")
    @ApiModelProperty("序列号")
    private String serialNumber;

    /**
     * 设备类型
     */
    @ApiModelProperty("设备类型")
    private Long deviceType;

    @ExcelProperty(value = "设备类型")
    @ApiModelProperty("设备类型str")
    private String deviceTypeStr;

    /**
     * 设备位置
     */
    @ExcelProperty(value = "设备位置")
    @ApiModelProperty("设备位置")
    private String devicePlace;

    /**
     * 报警数值
     */
    @ExcelProperty(value = "报警数值")
    @ApiModelProperty("报警数值")
    private String alarmData;

    /**
     * 报警因子
     */
    @ExcelProperty(value = "报警因子")
    @ApiModelProperty("报警因子")
    private String alarmFactor;

    /**
     * 报警问题
     */
    @ExcelProperty(value = "报警问题")
    @ApiModelProperty("报警问题")
    private String alarmName;

    /**
     * 报警次数
     */
    @ApiModelProperty("报警次数")
    private Long alarmSize;

    /**
     * 上报时间
     */
    @ExcelProperty(value = "上报时间")
    @ApiModelProperty("上报时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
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
    @ApiModelProperty("流程1处置状态 1:待处置（任务第一节点待开始） 2:已指派（园区管委会负责人指派给负责人-企业或者其他部门） 3:已分配（负责人分配给处置人员） 4:处置中（点击处置按钮后到提交前） 5:已提交（提交处置结果，园区管委会审核） 6:已通知（超时未整改/整改审核不通过，通知环保所负责人） 不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知 7:已处置（提交处置结果并审核通过了）8:误报 9:已安排（环保所负责人安排处置人员）    2.3流程处置状态 1.待处置（任务第一节点待开始） 3.已分配（负责人分配给处置人员） 4.处置中（点击处置按钮后到提交前） 5.已提交（提交处置结果，等待审核） 6.已处置（提交处置结果并审核通过了）")
    private Long handleState;


    @ApiModelProperty("处置状态str")
    @ExcelProperty(value = "处置状态")
    private String handleStateStr;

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
     * 处置时间
     */
    @ExcelProperty(value = "处置时间")
    @ApiModelProperty("处置时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date handleTime;

    /**
     * 处置人员id
     */
    @ApiModelProperty("处置人员id")
    private Long handleId;

    /**
     * 处置人员名称
     */
    @ApiModelProperty("处置人员名称")
    @ExcelProperty(value = "处置人员")
    private String handleName;

    /**
     * 流程key
     */
    @ApiModelProperty("流程key")
    private String flowId;

    /**
     * 0:未处置过任务，1：处置过任务
     */
    @ApiModelProperty("0:未处置过任务，1：处置过任务")
    private Long handled;

    /**
     * 流程实例id
     */
    @ApiModelProperty("流程实例id ")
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
     * 用户任务节点id
     */
    @ApiModelProperty("用户任务节点id")
    private String userTaskId;

    /**
     * 是否能处理任务
     1:能，2：否
     */
    @ApiModelProperty("是否能处理任务 1:能，2：否")
    private Long isProcessTask;

    @ApiModelProperty("最后上报时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endReportTime;

    /**
     * 企业整改截止时间
     */
    @ApiModelProperty("企业整改截止时间")
    @ExcelProperty(value = "企业整改截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline;

    @ApiModelProperty("报警列表")
    private List<DeviceAlarmInfo> deviceAlarmInfos;

    @ApiModelProperty("根据id查询时返回能处理的表单数据")
    private List<ActWorkflowFormDataDTO>  formDatas;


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

    /**
     * 设备id
     */
    private Long deviceId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;
}
