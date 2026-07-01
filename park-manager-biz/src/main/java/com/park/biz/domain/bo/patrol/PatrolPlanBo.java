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
 * 巡检计划管理业务对象 patrol_plan
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检计划管理业务对象")
public class PatrolPlanBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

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
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    @ApiModelProperty(value = "巡检类型:1.环保设施,2.排水设施,3.监控设备", required = true)
    @NotNull(message = "巡检类型:1.环保设施,2.排水设施,3.监控设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer patrolType;

    /**
     * 巡检频率:1.日检,2.周检,3.月检,4.次检
     */
    @ApiModelProperty(value = "巡检频率:1.日检,2.周检,3.月检,4.次检", required = true)
    @NotNull(message = "巡检频率:1.日检,2.周检,3.月检,4.次检不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer patrolRate;

    /**
     * 计划开始时间
     */
    @ApiModelProperty(value = "计划开始时间", required = true)
    @NotNull(message = "计划开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startDate;

    /**
     * 计划结束时间
     */
    @ApiModelProperty(value = "计划结束时间", required = true)
    @NotNull(message = "计划结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endDate;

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
     * 计划状态:1.正常,2.暂停
     */
    @ApiModelProperty("计划状态:1.正常,2.暂停")
    private Integer planStatus;

}
