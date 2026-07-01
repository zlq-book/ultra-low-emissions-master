package com.park.biz.domain.bo.mobile;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("移动端-巡检-开始巡检入参")
public class PatrolStartBo extends BasePostBo {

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

}
