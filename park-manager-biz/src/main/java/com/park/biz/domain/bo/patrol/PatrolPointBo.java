package com.park.biz.domain.bo.patrol;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("巡检点位入参")
public class PatrolPointBo {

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
     * 点位编号
     */
    @ApiModelProperty("点位编号")
    private String pointName;
    /**
     * 点位编号
     */
    @ApiModelProperty("点位编号")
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
     * 点位末端经度
     */
    @ApiModelProperty(value = "点位末端经度")
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    @ApiModelProperty(value = "点位末端纬度")
    private BigDecimal pointLatitudeEnd;


}
