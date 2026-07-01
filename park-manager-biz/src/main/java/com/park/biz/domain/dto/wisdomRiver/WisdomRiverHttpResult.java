package com.park.biz.domain.dto.wisdomRiver;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/16
 */
@Data
public class WisdomRiverHttpResult {

    /**
     * 状态码
     */
    private String code;

    /**
     * 返回内容
     */
    private String msg;

    /**
     * 返回数据
     */
    private Map<String ,Object> data;

    /**
     * 响应结果
     */
    private boolean success;
}
