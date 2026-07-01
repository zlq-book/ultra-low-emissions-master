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
 * 巡检公司人员业务对象 patrol_staff
 *
 * @author yz
 * @date 2022-01-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检公司人员业务对象")
public class PatrolStaffBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 公司id
     */
    @ApiModelProperty(value = "公司id", required = true)
    @NotNull(message = "公司id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long patrolCompanyId;

    /**
     * 巡检公司名称
     */
    @ApiModelProperty(value = "巡检公司名称", required = true)
    @NotBlank(message = "巡检公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String patrolCompanyName;

    /**
     * 关联企业id
     */
    @ApiModelProperty(value = "关联企业id", required = true)
    @NotNull(message = "关联企业id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    /**
     * 人员类型:1.管理员,2.巡检人员
     */
    @ApiModelProperty(value = "人员类型:1.管理员,2.巡检人员", required = true)
    @NotNull(message = "人员类型:1.管理员,2.巡检人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer staffType;

    /**
     * 系统用户id
     */
    @ApiModelProperty(value = "系统用户id", required = true)
    @NotNull(message = "系统用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sysUserId;


}
