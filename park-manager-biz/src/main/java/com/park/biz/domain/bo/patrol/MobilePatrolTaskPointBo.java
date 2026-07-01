package com.park.biz.domain.bo.patrol;



import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 埭溪巡检任务点位移动端业务处置对象 patrol_task_point
 *
 * @author wanghailin
 * @date 2023-12-26
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("埭溪巡检任务点位移动端业务处置对象")
public class MobilePatrolTaskPointBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    private Long id;

    /**
     * 计划id
     */
    @ApiModelProperty(value = "计划id", required = true)
    private Long planId;

    /**
     * 计划名称
     */
    @ApiModelProperty(value = "计划名称", required = true)
    private String planName;

    /**
     * 计划编号
     */
    @ApiModelProperty(value = "计划编号", required = true)
    private String planNo;

    /**
     * 任务id
     */
    @ApiModelProperty(value = "任务id", required = true)
    private Long taskId;

    /**
     * 任务名称
     */
    @ApiModelProperty(value = "任务名称", required = true)
    private String taskName;

    /**
     * 任务编号
     */
    @ApiModelProperty(value = "任务编号", required = true)
    private String taskNo;

    /**
     * 点位id
     */
    @ApiModelProperty(value = "点位id", required = true)
    private Long pointId;

    /**
     * 点位位置
     */
    @ApiModelProperty(value = "点位位置", required = true)
    private String pointLocation;

    /**
     * 任务开始时间
     */
    @ApiModelProperty(value = "任务开始时间", required = true)
    private Date startDate;

    /**
     * 任务结束时间
     */
    @ApiModelProperty(value = "任务结束时间", required = true)
    private Date endDate;


    /**
     * 巡检公司id
     */
    @ApiModelProperty(value = "巡检公司id", required = true)
    private Long companyId;

    /**
     * 巡检公司
     */
    @ApiModelProperty(value = "巡检公司", required = true)
    private String companyName;

    /**
     * 负责人员id
     */
    @ApiModelProperty(value = "负责人员id", required = true)
    private Long principalId;

    /**
     * 负责人员名称
     */
    @ApiModelProperty(value = "负责人员名称", required = true)
    private String principalName;

    /**
     * 执行人员id(多个已,隔开)
     */
    @ApiModelProperty(value = "执行人员id(多个已,隔开)", required = true)
    private String executorIds;

    /**
     * 执行人员名称
     */
    @ApiModelProperty(value = "执行人员名称", required = true)
    private String executorNames;

    /**
     * 实际执行人员id
     */
    @ApiModelProperty(value = "实际执行人员id", required = true)
    private Long realExecutorId;

    /**
     * 实际执行人员名称
     */
    @ApiModelProperty(value = "实际执行人员名称", required = true)
    private String realExecutorName;

    /**
     * 巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检
     */
    @ApiModelProperty(value = "巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检", required = true)
    private Integer patrolTaskPointStatus;

    /**
     * 巡检设施状态:1.正常,2.异常
     */
    @ApiModelProperty(value = "巡检设施状态:1.正常,2.异常", required = true)
    private Integer patrolStatus;


    /**
     * 巡检描述
     */
    @ApiModelProperty(value = "巡检描述", required = true)
    private String patrolRemark;

    /**
     * 巡检图片(多个已,隔开)
     */
    @ApiModelProperty(value = "巡检图片(多个已,隔开)", required = true)
    private String patrolImg;

    /**
     * 巡检时间
     */
    @ApiModelProperty(value = "巡检时间", required = true)
    private Date patrolTime;

    /**
     * 问题名称
     */
    @ApiModelProperty("问题名称")
    private String alarmName;

    /**
     * 问题位置
     */
    @ApiModelProperty("问题位置")
    private String alarmLocation;

    /**
     * 问题描述
     */
    @ApiModelProperty("问题描述")
    private String alarmContent;

    /**
     * 问题图片
     */
    @ApiModelProperty("问题图片")
    private String alarmImg;
}
