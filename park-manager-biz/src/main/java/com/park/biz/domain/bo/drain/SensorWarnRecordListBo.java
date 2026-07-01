package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* @Description: 传感器报警记录-列表查询入参
* @Author: park
* @Date: 2022/2/21
*/
@Data
@ApiModel("传感器报警记录-列表查询入参")
public class SensorWarnRecordListBo extends BaseEntity {

    @ApiModelProperty(value = "报警id")
    private Long warnId;

    @ApiModelProperty("分页大小")
    private Integer pageSize;

    @ApiModelProperty("当前页数")
    private Integer pageNum;
}
