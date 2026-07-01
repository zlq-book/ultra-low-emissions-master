package com.park.activiti.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/9
 */
@Data
@ApiModel("设备告警数据组返参")
public class ActivitiNameType {

    @ApiModelProperty("统计维度")
    private String name;

    @ApiModelProperty("横轴数据")
    private List<ActivitiNameValue> data=new ArrayList<>();
}
