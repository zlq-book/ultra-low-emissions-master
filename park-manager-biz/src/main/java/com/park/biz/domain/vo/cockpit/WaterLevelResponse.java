package com.park.biz.domain.vo.cockpit;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 水质类别统计
 */
@Data
@ApiModel("驾驶舱-水质类别返参")
@Accessors(chain = true)
public class WaterLevelResponse {

    @ApiModelProperty("站位名称")
    private String siteName;
    @ApiModelProperty("所属河道")
    private String riverName;
    @ApiModelProperty("水质类别")
    private String level;
}
