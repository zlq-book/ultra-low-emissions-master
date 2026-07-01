package com.park.system.domain.vo;

import com.park.common.core.domain.entity.SysDept;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@ApiModel("部门返参")
public class SysDeptVo extends SysDept {

    @ApiModelProperty(value = "企业数")
    private Long companyCount;

    @ApiModelProperty(value = "主管人员")
    private String managerName;

}
