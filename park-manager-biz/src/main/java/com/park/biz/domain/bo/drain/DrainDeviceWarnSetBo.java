package com.park.biz.domain.bo.drain;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-设备预警设置入参")
public class DrainDeviceWarnSetBo extends BasePostBo {

    /**
     * 预警设置内容
     */
    @NotEmpty
    @ApiModelProperty(value = "预警设置内容", required = true)
    private List<DrainDeviceWarnSetContentBo> warnSetContentList;

}
