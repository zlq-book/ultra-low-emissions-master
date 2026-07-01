package com.park.biz.domain.bo.patrol;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 巡检计划管理业务对象 patrol_plan
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@ApiModel("巡检计划管理业务对象")
public class PatrolPlanAddBo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 计划名称
     */
    @ApiModelProperty(value = "计划名称")
    private String planName;
    /**
     * 计划类型:1.排班计划,2.临时计划
     */
    @ApiModelProperty(value = "计划类型:1.排班计划,2.临时计划")
    private Integer planType = 1;

    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    @ApiModelProperty(value = "巡检类型:1.环保设施,2.排水设施,3.监控设备")
    private Integer patrolType;

    /**
     * 巡检频率:1.日检,2.周检,3.月检,4.次检
     */
    @ApiModelProperty(value = "巡检频率:1.日检,2.周检,3.月检,4.次检")
    private Integer patrolRate;

    /**
     * 计划开始时间
     */
    @ApiModelProperty(value = "计划开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date startDate;

    /**
     * 计划结束时间
     */
    @ApiModelProperty(value = "计划结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    /**
     * 巡检公司id
     */
    @ApiModelProperty(value = "巡检公司id")
    private Long companyId;

    /**
     * 巡检公司
     */
    @ApiModelProperty(value = "巡检公司")
    private String companyName;

    /**
     * 负责人员id
     */
    @ApiModelProperty(value = "负责人员id")
    private Long principalId;

    /**
     * 负责人员名称
     */
    @ApiModelProperty(value = "负责人员名称")
    private String principalName;

    /**
     * 执行人员id(多个已,隔开)
     */
    @ApiModelProperty(value = "执行人员id(多个已,隔开)")
    private String executorIds;

    /**
     * 执行人员名称(多个已,隔开)
     */
    @ApiModelProperty(value = "执行人员名称(多个已,隔开)")
    private String executorNames;

    /**
     * 巡检点位列表
     */
    @NotNull(message = "巡检点位不能为空")
    @ApiModelProperty(value = "巡检点位列表")
    private List<PatrolPointBo> pointList;

}
