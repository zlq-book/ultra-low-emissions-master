package com.park.biz.third.shaoxing.sewagePipe.req;

import lombok.Data;

/**
 * @Description: 绍兴黄酒小镇污水管网 接口入参-获取token
 */
@Data
public class SewagePipeGetTokenReq {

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
