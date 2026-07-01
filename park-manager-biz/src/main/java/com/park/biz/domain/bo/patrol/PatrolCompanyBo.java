package com.park.biz.domain.bo.patrol;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

/**
 * 巡检公司管理业务对象 patrol_company
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检公司管理业务对象")
public class PatrolCompanyBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 公司名称
     */
    @ApiModelProperty(value = "公司名称")
    private String companyName;

    /**
     * 负责人id
     */
    @ApiModelProperty(value = "负责人id")
    private Long principalId;

    /**
     * 负责人名称
     */
    @ApiModelProperty(value = "负责人名称")
    private String principalName;

    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    @ApiModelProperty(value = "巡检类型:1.环保设施,2.排水设施,3.监控设备")
    private Integer patrolType;

    /**
     * 委托部门id
     */
    @ApiModelProperty(value = "委托部门id")
    private Long trustDeptId;

    /**
     * 委托部门名称
     */
    @ApiModelProperty(value = "委托部门名称")
    private String trustDeptName;

    /**
     * 是否冻结:0.否,1.是
     */
    @ApiModelProperty(value = "是否冻结:0.否,1.是")
    private Integer isFreeze;

    /**
     * 数据来源:1.手工录入,2.企业数据同步
     */
    @ApiModelProperty(value = "类型:1.手工录入,2.园区企业")
    private Integer dataSource;

    /**
     * 关联企业id
     */
    @ApiModelProperty(value = "关联企业id")
    private Long companyId;
}
