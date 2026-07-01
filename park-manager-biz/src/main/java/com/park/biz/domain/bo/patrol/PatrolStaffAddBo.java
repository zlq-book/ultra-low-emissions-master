package com.park.biz.domain.bo.patrol;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel("巡检公司人员新增查询入参")
public class PatrolStaffAddBo {

    private static final long serialVersionUID = 1L;

    /**
     * 公司id
     */
    @ApiModelProperty(value = "公司id", required = true)
    @NotNull(message = "公司id不能为空")
    private Long companyId;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    @NotNull(message = "用户id不能为空")
    private Long userId;

}
