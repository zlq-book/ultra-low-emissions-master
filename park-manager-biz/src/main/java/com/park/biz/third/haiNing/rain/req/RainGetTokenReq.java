package com.park.biz.third.haiNing.rain.req;

import lombok.Data;

/**
 * @Description: 海宁-雨量计 接口入参-获取token
 */
@Data
public class RainGetTokenReq {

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
