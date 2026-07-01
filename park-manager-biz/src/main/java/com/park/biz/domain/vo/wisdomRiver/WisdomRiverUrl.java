package com.park.biz.domain.vo.wisdomRiver;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/16
 */
@Data
@ApiModel("智慧河道模块url")
@AllArgsConstructor
public class WisdomRiverUrl {

    /**
     * 模块名称
     */
    @ApiModelProperty("模块名称")
    private String moduleName;

    /**
     * 模块路径
     */
    @ApiModelProperty("模块路径")
    private String url;
}
