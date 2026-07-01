package com.park.biz.domain.bo.patrol;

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
 * 巡检计划点位业务对象 patrol_plan_point
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检计划点位业务对象")
public class PatrolPlanPointBo extends BaseEntity {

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


}
