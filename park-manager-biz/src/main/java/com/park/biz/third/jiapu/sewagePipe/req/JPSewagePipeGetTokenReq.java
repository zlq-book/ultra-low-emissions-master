package com.park.biz.third.jiapu.sewagePipe.req;

import lombok.Data;

/**
 * @Description: 夹浦污水管网 接口入参-获取token
 */
@Data
public class JPSewagePipeGetTokenReq {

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
