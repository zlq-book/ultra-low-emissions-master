package com.park.biz.third.Upstream.req;

import lombok.Data;

@Data
//企业基础信息-同步省数据
public class EnterpriseBasicInfoDto {

    //企业名称
    private String qymc;
    //统一社会信用代码
    private String tyshxydm;
    //所属省份
    private String sssf;
    //所属地市
    private String ssds;
    //所属区县
    private String ssqx;
}
