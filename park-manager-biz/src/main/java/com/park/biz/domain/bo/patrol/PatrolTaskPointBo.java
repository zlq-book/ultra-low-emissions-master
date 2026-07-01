package com.park.biz.domain.bo.patrol;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 巡检任务点位业务对象 patrol_task_point
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检任务点位业务对象")
public class PatrolTaskPointBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 计划id
     */
    @ApiModelProperty(value = "计划id", required = true)
    @NotNull(message = "计划id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planId;

    /**
     * 计划名称
     */
    @ApiModelProperty(value = "计划名称", required = true)
    @NotBlank(message = "计划名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planName;

    /**
     * 计划编号
     */
    @ApiModelProperty(value = "计划编号", required = true)
    @NotBlank(message = "计划编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planNo;

    /**
     * 任务id
     */
    @ApiModelProperty(value = "任务id", required = true)
    @NotNull(message = "任务id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 任务名称
     */
    @ApiModelProperty(value = "任务名称", required = true)
    @NotBlank(message = "任务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskName;

    /**
     * 任务编号
     */
    @ApiModelProperty(value = "任务编号", required = true)
    @NotBlank(message = "任务编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskNo;

    /**
     * 点位id
     */
    @ApiModelProperty(value = "点位id", required = true)
    @NotNull(message = "点位id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pointId;

    /**
     * 点位类型
     */
    @ApiModelProperty(value = "点位类型", required = true)
    @NotNull(message = "点位类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer pointType;

    /**
     * 任务开始时间
     */
    @ApiModelProperty(value = "任务开始时间", required = true)
    @NotNull(message = "任务开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startDate;

    /**
     * 任务结束时间
     */
    @ApiModelProperty(value = "任务结束时间", required = true)
    @NotNull(message = "任务结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endDate;

    /**
     * 任务类型:1.排班计划,2.临时计划
     */
    @ApiModelProperty(value = "任务类型:1.排班计划,2.临时计划", required = true)
    @NotNull(message = "任务类型:1.排班计划,2.临时计划不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer taskType;

    /**
     * 巡检公司id
     */
    @ApiModelProperty(value = "巡检公司id", required = true)
    @NotNull(message = "巡检公司id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    /**
     * 巡检公司
     */
    @ApiModelProperty(value = "巡检公司", required = true)
    @NotBlank(message = "巡检公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 负责人员id
     */
    @ApiModelProperty(value = "负责人员id", required = true)
    @NotNull(message = "负责人员id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long principalId;

    /**
     * 负责人员名称
     */
    @ApiModelProperty(value = "负责人员名称", required = true)
    @NotBlank(message = "负责人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String principalName;

    /**
     * 执行人员id(多个已,隔开)
     */
    @ApiModelProperty(value = "执行人员id(多个已,隔开)", required = true)
    @NotBlank(message = "执行人员id(多个已,隔开)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String executorIds;

    /**
     * 执行人员名称
     */
    @ApiModelProperty(value = "执行人员名称", required = true)
    @NotBlank(message = "执行人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String executorNames;

    /**
     * 实际执行人员id
     */
    @ApiModelProperty(value = "实际执行人员id", required = true)
    @NotNull(message = "实际执行人员id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long realExecutorId;

    /**
     * 实际执行人员名称
     */
    @ApiModelProperty(value = "实际执行人员名称", required = true)
    @NotBlank(message = "实际执行人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String realExecutorName;

    /**
     * 巡检设施状态:1.正常,2.异常
     */
    @ApiModelProperty(value = "巡检设施状态:1.正常,2.异常", required = true)
    @NotNull(message = "巡检设施状态:1.正常,2.异常不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer patrolStatus;

    /**
     * 巡检描述
     */
    @ApiModelProperty(value = "巡检描述", required = true)
    @NotBlank(message = "巡检描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String patrolRemark;

    /**
     * 巡检图片(多个已,隔开)
     */
    @ApiModelProperty(value = "巡检图片(多个已,隔开)", required = true)
    @NotBlank(message = "巡检图片(多个已,隔开)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String patrolImg;

    /**
     * 巡检时间
     */
    @ApiModelProperty(value = "巡检时间", required = true)
    @NotNull(message = "巡检时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date patrolTime;


}
