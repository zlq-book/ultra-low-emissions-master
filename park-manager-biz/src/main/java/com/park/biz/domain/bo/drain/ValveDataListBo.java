package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： whl
 * @date： 2023/11/1
 */
@Data
@ApiModel("智慧排水-阀门变化-列表查询入参")
public class ValveDataListBo extends BaseEntity {
    @ApiModelProperty(value = "设备id")
    private Long deviceId;

    @ApiModelProperty(value = "阀门类型 0开 1关 2全部")
    private Integer statsDateType;
}
