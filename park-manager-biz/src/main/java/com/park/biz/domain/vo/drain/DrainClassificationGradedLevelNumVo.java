package com.park.biz.domain.vo.drain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName DrainClassificationGradedLevelNumVo
 * @Description 排口分级数量视图对象
 * @Author fanxq
 * @Date 2024/9/23 14:20
 * @Version 1.0
 */
@Data
@ApiModel("排口分级数量视图对象")
public class DrainClassificationGradedLevelNumVo {
    /**
     * 等级类型 1:红码,2:黄码,3:绿码
     */
    @ApiModelProperty("等级类型 1:红码,2:黄码,3:绿码")
    private String ratingLevel;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    private Integer levelSum;

    /**
     * 企业总数
     */
    @ApiModelProperty("企业总数")
    private Integer drainNum;
}
