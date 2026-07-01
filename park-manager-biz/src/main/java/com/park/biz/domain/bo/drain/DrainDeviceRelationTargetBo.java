package com.park.biz.domain.bo.drain;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧排水-设备关联目标入参")
public class DrainDeviceRelationTargetBo {

    /**
     * 关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案
     */
    @NotNull(message = "关联类型不能为空")
    @ApiModelProperty(value = "关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案", required = true)
    private Integer relationType;

    /**
     * 关联目标id不能为空
     */
    @NotNull(message = "关联目标id不能为空")
    @ApiModelProperty(value = "关联目标id", required = true)
    private Long targetId;

}
