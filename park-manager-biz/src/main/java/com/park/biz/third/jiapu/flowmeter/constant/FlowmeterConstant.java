package com.park.biz.third.jiapu.flowmeter.constant;

/**
 * 夹浦流量计第三方数据配置常量
 *
 * @author whl
 */

import lombok.Data;
import org.springframework.stereotype.Component;

/**
 * 省阀门数据同步
 *
 * @author 王海林
 */
@Data
public class FlowmeterConstant {

    /**
     * 流量计实时监测数据获取接口
     */
    public static final String API_GETFLOWMETERDATA = "/v1/system/dataInterface/getFlowHour/actions/response";

}
