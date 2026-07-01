package com.park.biz.domain.vo.cockpit;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntNumResponse {
    @ApiModelProperty("废水企业数量")
    private Integer wasteWaterNum;
    @ApiModelProperty("废气企业数量")
    private Integer wasteGasNum;
}
