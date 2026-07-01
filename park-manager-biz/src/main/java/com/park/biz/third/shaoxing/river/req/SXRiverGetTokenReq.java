package com.park.biz.third.shaoxing.river.req;

import lombok.Data;

/**
 * @Description: 绍兴-河道水质监测 接口入参-获取token
 */
@Data
public class SXRiverGetTokenReq {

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
