package com.park.biz.domain.bo.point;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("点位详情入参")
public class PointInfoBo {

	private static final long serialVersionUID = 1L;

    /**
     * 点位类型
     */
    @ApiModelProperty("点位类型")
    private Integer pointType;
    /**
     * 点位编号
     */
    @ApiModelProperty("点位编号")
    private String pointNo;

}
