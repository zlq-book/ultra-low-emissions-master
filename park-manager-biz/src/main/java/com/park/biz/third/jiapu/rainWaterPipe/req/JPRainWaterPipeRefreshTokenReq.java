package com.park.biz.third.jiapu.rainWaterPipe.req;

import lombok.Data;

/**
 * @Description: 夹浦雨水管网 接口入参-刷新token
 */
@Data
public class JPRainWaterPipeRefreshTokenReq {

    /**
     * 授权类型
     */
    private String grant_type;

    /**
     * 刷新token
     */
    private String refresh_token;

    /**
     * 用户id
     */
    private String client_id;

    /**
     * 用户秘钥
     */
    private String client_secret;

}
