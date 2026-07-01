package com.park.biz.domain.vo.cockpit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("驾驶舱-统计数据组返参")
public class NameData {

    @ApiModelProperty("统计类别，如黄码、红码")
    private String name;

    @ApiModelProperty("各个时间的数量")
    private List<BigDecimal> data=new ArrayList<>();
}
