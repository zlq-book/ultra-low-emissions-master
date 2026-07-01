package com.park.common.core.domain.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 用户登录对象
 *
 * @author Xhao
 */

@Data
@Accessors(chain = true)
@ApiModel("用户临时token登录对象")
public class LoginTokenBody {

    @ApiModelProperty(value = "临时token")
    private String tempToken;

}
