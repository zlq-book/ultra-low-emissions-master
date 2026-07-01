package com.park.biz.domain.bo.event;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("数据统计-列表查询入参")
public class EventStatsListBo extends BaseEntity{

    /**
     * 年份
     */
    @ApiModelProperty(value = "年份")
    private String statsYear;

}
