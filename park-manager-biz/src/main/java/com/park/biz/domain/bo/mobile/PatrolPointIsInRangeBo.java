package com.park.biz.domain.bo.mobile;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel("移动端-巡检-判断是否处于巡检点位范围内入参")
public class PatrolPointIsInRangeBo {

    private static final long serialVersionUID = 1L;

    /**
     * 当前经纬度
     */
    @ApiModelProperty(value = "当前经度")
    @NotNull(message = "当前经度不能为空")
    private BigDecimal longitude;

    /**
     * 当前经纬度
     */
    @ApiModelProperty(value = "当前纬度")
    @NotNull(message = "当前纬度不能为空")
    private BigDecimal latitude;

    /**
     * 点位经纬度
     */
    @ApiModelProperty(value = "点位经度")
    @NotNull(message = "点位经度不能为空")
    private BigDecimal pointLongitude;

    /**
     * 点位经纬度
     */
    @ApiModelProperty(value = "点位纬度")
    @NotNull(message = "点位纬度不能为空")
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
