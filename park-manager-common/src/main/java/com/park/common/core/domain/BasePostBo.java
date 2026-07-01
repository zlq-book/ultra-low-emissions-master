package com.park.common.core.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * PostBo基类
 *
 * @author Xhao
 */

@Data
@Accessors(chain = true)
public class BasePostBo extends BaseEntity {

	private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    private Long id;

}
