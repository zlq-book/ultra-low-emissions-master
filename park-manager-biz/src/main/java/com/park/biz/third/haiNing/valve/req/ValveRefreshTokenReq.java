package com.park.biz.third.haiNing.valve.req;

import lombok.Data;

/**
 * @Description: 海宁-企业雨排口阀门监测 接口入参-刷新token
 */
@Data
public class ValveRefreshTokenReq {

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
