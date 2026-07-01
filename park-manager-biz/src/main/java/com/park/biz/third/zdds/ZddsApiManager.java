package com.park.biz.third.zdds;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.gmhj.constant.GmhjConstant;
import com.park.biz.third.gmhj.req.GmhjBaseReq;
import com.park.biz.third.gmhj.resp.GmhjBaseResp;
import com.park.biz.third.gmhj.resp.GmhjQueryBaseFacilityListResp;
import com.park.biz.third.gmhj.util.SignClient;
import com.park.biz.third.zdds.config.ZddsConfig;
import com.park.biz.third.zdds.constant.ZddsConstant;
import com.park.biz.third.zdds.req.ZddsGetDevicesReq;
import com.park.biz.third.zdds.resp.ZddsBaseResp;
import com.park.biz.third.zdds.resp.ZddsGetDevicesListResp;
import com.park.biz.third.zdds.util.SignToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;


/**
 * 污水零直排 API接口处理器
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class ZddsApiManager {

    private final ZddsConfig zddsConfig;

    //用来获取token
    private SignToken signToken;

    /**
     * 初始化 分页获取用户设备(不含传感器数据) 请求体
     * 请求开始时 默认请求99条数据
     * @return 请求体
     */
    private ZddsGetDevicesReq initGetDevicesReq() {
        ZddsGetDevicesReq zddsGetDevicesReq = new ZddsGetDevicesReq();
        zddsGetDevicesReq.setUserId(zddsConfig.getUserId());
        zddsGetDevicesReq.setCurrPage(1);
        zddsGetDevicesReq.setPageSize(99);
        return zddsGetDevicesReq;
    }
//
//    /**
//     * 污水零直排-获取用户设备数据
//     *
//     * @return
//     */
//    public ZddsBaseResp<ZddsGetDevicesListResp> sendApi_getDevices() {
//        try {
//            //拼接请求地址
//            String url = zddsConfig.getServerUrl() + ZddsConstant.API_GET_DEVICES;
//            String accessToken = signToken.getAccessToken();
//            ZddsGetDevicesReq zddsGetDevicesReq = initGetDevicesReq();
//            String json = JSON.toJSONString(zddsGetDevicesReq);
//            String jsonObject = HttpRequest.get(url)
//                .header(Header.AUTHORIZATION, accessToken)
//                .body(json)
//                .timeout(20000)
//                .execute().body();
//            ZddsBaseResp<ZddsGetDevicesListResp> devicesListResp = JSON.parseObject(jsonObject,
//                new TypeReference<ZddsBaseResp<ZddsGetDevicesListResp>>() {
//                });
//            return devicesListResp;
//        } catch (Exception e) {
//            log.error("污水零直排智慧河道接口-获取设备列表,异常", e);
//        }
//        return null;
//    }

}
