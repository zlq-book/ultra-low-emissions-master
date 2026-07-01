package com.park.biz.domain.vo.company;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * GradedLevel CompanyGradedLevelNumVo
 *
 * @author cdl
 * @date 2024-06-08
 */
@Data
@ApiModel("企业分级数量视图对象")
public class CompanyProblemNumVo {

    /**
     * 问题状态 1:已完成,0：未完成
     */
    @ApiModelProperty("问题状态 1:已完成,0：未完成")
    private String status;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    private Integer sum;

}
