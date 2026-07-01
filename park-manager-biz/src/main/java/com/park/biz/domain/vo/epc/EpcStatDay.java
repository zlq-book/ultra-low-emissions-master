package com.park.biz.domain.vo.epc;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/3/31
 */
@Data
@ApiModel("企业环保码当日统计")
public class EpcStatDay {

    @ApiModelProperty("企业总数")
    private Integer total=0;

    @ApiModelProperty("红码总数")
    private Integer redCount=0;

    @ApiModelProperty("红码新增")
    private Integer redAdd=0;

    @ApiModelProperty("红码减少")
    private Integer redSub=0;

    @ApiModelProperty("黄码总数")
    private Integer yellowCount=0;

    @ApiModelProperty("黄码新增")
    private Integer yellowAdd=0;

    @ApiModelProperty("黄码减少")
    private Integer yellowSub=0;

    @ApiModelProperty("绿码总数")
    private Integer greenCount=0;

    @ApiModelProperty("绿码新增")
    private Integer greenAdd=0;

    @ApiModelProperty("绿码减少")
    private Integer greenSub=0;
}
