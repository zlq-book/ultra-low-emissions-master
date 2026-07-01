package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧排水-设备关联列表查询入参")
public class DrainDeviceRelationListBo extends BaseEntity {

    @ApiModelProperty("关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案")
    private Integer relationType;

    @ApiModelProperty("设备id")
    private Long deviceId;

    @ApiModelProperty("设备类型")
    private Integer deviceType;

    @ApiModelProperty("关联目标id")
    private Long targetId;
}
