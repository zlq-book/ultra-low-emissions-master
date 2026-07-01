package com.park.biz.third.daixiRiver.req;

import lombok.Data;

/**
 * @Description: 污水零直排-智慧河道-测试接口入参-刷新token
 */
@Data
public class DaixiRiverRefreshTokenReq {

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
