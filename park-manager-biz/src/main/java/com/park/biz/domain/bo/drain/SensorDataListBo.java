package com.park.biz.domain.bo.drain;

import java.util.List;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/1/11
 * @description：
 * @modifiedBy： z
 * @version: 1.0
 */
@Data
@ApiModel("智慧排水-传感器-列表查询入参")
public class SensorDataListBo extends BaseEntity {

    @ApiModelProperty(value = "设备id")
    private Long deviceId;

    @ApiModelProperty(value = "设备id列表")
    private List<Long> deviceIdList;

    @ApiModelProperty(value = "统计时间类型:1.5分钟,2.1小时")
    private Integer statsDateType = 1;

    @ApiModelProperty("分页大小")
    private Integer pageSize;

    @ApiModelProperty("当前页数")
    private Integer pageNum;
}
