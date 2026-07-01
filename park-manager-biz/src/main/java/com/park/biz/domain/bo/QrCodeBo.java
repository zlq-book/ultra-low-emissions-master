package com.park.biz.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/3/25
 * @description：
 * @modifiedBy： z
 * @version: 1.0
 */
@Data
public class QrCodeBo {
    /**
     * 名称
     */
    @ApiModelProperty(value = "名称")
    private String name;

    /**
     * 值
     */
    @ApiModelProperty(value = "值")
    private String value;

}
