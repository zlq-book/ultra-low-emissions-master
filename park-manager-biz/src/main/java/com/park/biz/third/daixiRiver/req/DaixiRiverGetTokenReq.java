package com.park.biz.third.daixiRiver.req;

import lombok.Data;

/**
 * @Description: 污水零直排-智慧河道-测试接口入参-获取token
 */
@Data
public class DaixiRiverGetTokenReq {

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
