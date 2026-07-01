package com.park.biz.domain.vo;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("点位返参")
public class PointVo {

    private static final long serialVersionUID = 1L;

    /**
     * 点位id
     */
    @ApiModelProperty("点位id")
    private Long pointId;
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
    /**
     * 点位名称
     */
    @ApiModelProperty("点位名称")
    private String pointName;
    /**
     * 点位位置
     */
    @ApiModelProperty("点位位置")
    private String pointLocation;
    /**
     * 点位经度
     */
    @ApiModelProperty("点位经度")
    private BigDecimal pointLongitude;
    /**
     * 点位纬度
     */
    @ApiModelProperty("点位纬度")
    private BigDecimal pointLatitude;
    /**
     * 点位结束经度
     */
    @ApiModelProperty("点位结束经度（管网档案）")
    private BigDecimal pointLongitudeEnd;
    /**
     * 点位结束纬度
     */
    @ApiModelProperty("点位结束纬度（管网档案）")
    private BigDecimal pointLatitudeEnd;

    @ApiModelProperty("点位是否报警:0.否,1.是")
    private Integer pointIsAlarm = 0;

}
