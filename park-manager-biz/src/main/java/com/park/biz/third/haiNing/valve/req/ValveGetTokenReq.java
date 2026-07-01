package com.park.biz.third.haiNing.valve.req;

import lombok.Data;

/**
 * @Description: 海宁-企业雨排口阀门监测 接口入参-获取token
 */
@Data
public class ValveGetTokenReq {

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
