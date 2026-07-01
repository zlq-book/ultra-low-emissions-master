package com.park.biz.third.jiapu.rainWaterPipe.resp;

import lombok.Data;

/**
 * @Description: 夹浦雨水管网 接口返参-token
 */
@Data
public class JPRainWaterPipeTokenResp {

    /**
     * token
     */
    private String access_token;

    /**
     * token类型
     */
    private String token_type;

    /**
     * 刷新token
     */
    private String refresh_token;

    /**
     * 过期时间
     */
    private Integer expires_in;

    /**
     * 范围
     */
    private String scope;

    /**
     * 用户id
     */
    private String clientId;

    /**
     * 用户秘钥
     */
    private String clientSecret;

}
