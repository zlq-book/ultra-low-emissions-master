package com.park.biz.third.jiapu.rainWaterPipe.req;

import lombok.Data;

/**
 * @Description: 夹浦雨水管网 接口入参-获取token
 */
@Data
public class JPRainWaterPipeGetTokenReq {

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
