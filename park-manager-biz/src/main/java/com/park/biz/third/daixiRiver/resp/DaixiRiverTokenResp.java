package com.park.biz.third.daixiRiver.resp;

import lombok.Data;

/**
 * @Description: 污水零直排-智慧河道-测试接口返参-token
 */
@Data
public class DaixiRiverTokenResp {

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
