package com.park.biz.domain.bo.patrol;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("巡检公司人员列表查询入参")
public class PatrolStaffListBo extends BaseEntity {

    /**
     * 公司id
     */
    @ApiModelProperty(value = "公司id", required = true)
    @NotNull(message = "公司id不能为空")
    private Long companyId;

    /**
     * 人员类型:1.管理员,2.巡检人员
     */
    @ApiModelProperty(value = "人员类型:1.管理员,2.巡检人员")
    private Integer staffType;

}
