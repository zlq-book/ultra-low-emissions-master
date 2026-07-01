package com.park.biz.domain.bo.mobile;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("移动端-巡检-完成巡检入参")
public class PatrolFinishBo extends BasePostBo {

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
     * 巡检设施状态:1.正常,2.异常
     */
    @ApiModelProperty("巡检设施状态:1.正常,2.异常")
    private Integer patrolStatus;

    /**
     * 巡检描述
     */
    @ApiModelProperty("巡检描述")
    private String patrolRemark;

    /**
     * 巡检图片(多个已,隔开)
     */
    @ApiModelProperty("巡检图片(多个已,隔开)")
    private String patrolImg;

}
