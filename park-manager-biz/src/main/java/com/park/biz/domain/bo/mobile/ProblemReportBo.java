package com.park.biz.domain.bo.mobile;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("移动端-问题上报-上报问题入参")
public class ProblemReportBo {

    @ApiModelProperty(value = "问题名称")
    private String  problemName;

    @ApiModelProperty(value = "问题位置")
    private String  problemPlace;

    @ApiModelProperty(value = "问题描述")
    private String problemDescribe;

    @ApiModelProperty(value = "问题图片")
    private String problemImg;

    @ApiModelProperty(value = "问题经度")
    private BigDecimal problemLongitude;

    @ApiModelProperty(value = "问题纬度")
    private BigDecimal problemLatitude;


}
