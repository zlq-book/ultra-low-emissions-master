package com.park.biz.third.haiNing.pipe.req;

import lombok.Data;

/**
 * @Description: 海宁-管网水质监测 接口入参-获取token
 */
@Data
public class PipeGetTokenReq {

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
