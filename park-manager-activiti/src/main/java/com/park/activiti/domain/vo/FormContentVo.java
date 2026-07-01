package com.park.activiti.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/10
 */
@Data
@ApiModel("节点内容数据")
public class FormContentVo {

    @ApiModelProperty("类型，1：文本，2：图片，3：附件")
    private Integer type;

    @ApiModelProperty("内容(图片和附件为,分隔的url)")
    private String content;
}
