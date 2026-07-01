package com.park.biz.third.haiNing.buoy.req;

import lombok.Data;

/**
 * @Description: 海宁-浮标站 接口入参-获取token
 */
@Data
public class BuoyGetTokenReq {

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
