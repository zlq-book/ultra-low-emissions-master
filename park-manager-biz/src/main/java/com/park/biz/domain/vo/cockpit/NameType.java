package com.park.biz.domain.vo.cockpit;

import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/9
 */
@Data
@ApiModel("统计-数据组返参")
public class NameType {

    @ApiModelProperty("统计维度")
    private String name;

    @ApiModelProperty("横轴数据")
    private List<NameValue> data=new ArrayList<>();
}
