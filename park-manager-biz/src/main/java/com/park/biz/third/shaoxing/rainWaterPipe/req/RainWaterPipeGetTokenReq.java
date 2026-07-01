package com.park.biz.third.shaoxing.rainWaterPipe.req;

import lombok.Data;

/**
 * @Description: 绍兴黄酒小镇雨水管网 接口入参-获取token
 */
@Data
public class RainWaterPipeGetTokenReq {

    /**
     * 授权类型
     */
    private String grant_type;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

}
