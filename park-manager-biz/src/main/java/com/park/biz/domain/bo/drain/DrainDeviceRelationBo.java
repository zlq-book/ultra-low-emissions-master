package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-设备关联入参")
public class DrainDeviceRelationBo extends BasePostBo {

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度")
    private BigDecimal lon;
    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度")
    private BigDecimal lat;
    /**
     * 位置名称
     */
    @ApiModelProperty(value = "位置名称")
    private String locationName;

    /**
     * 关联目标列表
     */
    @NotEmpty(message = "关联目标列表不能为空")
    @ApiModelProperty(value = "关联目标列表", required = true)
    private List<DrainDeviceRelationTargetBo> relationTargetList;

}
