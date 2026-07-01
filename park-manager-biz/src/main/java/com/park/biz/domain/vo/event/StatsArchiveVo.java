package com.park.biz.domain.vo.event;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("统计-档案返参")
@ExcelIgnoreUnannotated
public class StatsArchiveVo {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("档案总数")
    private Long archiveTotal;

    @ApiModelProperty("雨水管网档案数")
    private Long gwWaterArchiveCount;

    @ApiModelProperty("污水管网档案数")
    private Long gwSewageArchiveCount;

    @ApiModelProperty("入河排口档案数")
    private Long rhpkArchiveCount;

    @ApiModelProperty("雨水井档案数")
    private Long ywjRainwaterArchiveCount;

    @ApiModelProperty("污水井档案数")
    private Long ywjSewageArchiveCount;

    @ApiModelProperty("泵站档案数")
    private Long bzArchiveCount;

}
