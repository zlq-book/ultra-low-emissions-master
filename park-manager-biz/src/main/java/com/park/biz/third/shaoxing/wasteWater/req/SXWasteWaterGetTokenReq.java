package com.park.biz.third.shaoxing.wasteWater.req;

import lombok.Data;

/**
 * @Description: 绍兴-企业废水监测 接口入参-获取token
 */
@Data
public class SXWasteWaterGetTokenReq {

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
