package com.park.common.utils.ip;

import java.util.Map;

import com.park.common.config.ParkConfig;
import com.park.common.constant.Constants;
import com.park.common.utils.JsonUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HtmlUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 获取地址类
 *
 * @author Xhao
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AddressUtils {

    // IP地址查询
    public static final String IP_URL = "http://whois.pconline.com.cn/ipJson.jsp";
    // 天地图接口-逆地理编码查询
    public static final String TIANDITU_API_GEOCODER = "http://api.tianditu.gov.cn/geocoder";

    // 未知地址
    public static final String UNKNOWN = "XX XX";

    public static String getRealAddressByIP(String ip) {
        String address = UNKNOWN;
        if (StringUtils.isBlank(ip)) {
            return address;
        }
        // 内网不查询
        ip = "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : HtmlUtil.cleanHtmlTag(ip);
        if (NetUtil.isInnerIP(ip)) {
            return "内网IP";
        }
        if (ParkConfig.isAddressEnabled()) {
            try {
                String rspStr = HttpUtil.createGet(IP_URL)
                    .body("ip=" + ip + "&json=true", Constants.GBK)
                    .execute()
                    .body();
                if (StringUtils.isEmpty(rspStr)) {
                    log.error("获取地理位置异常 {}", ip);
                    return UNKNOWN;
                }
                Map<String, String> obj = JsonUtils.parseMap(rspStr);
                String region = obj.get("pro");
                String city = obj.get("city");
                return String.format("%s %s", region, city);
            } catch (Exception e) {
                log.error("获取地理位置异常 {}", ip);
            }
        }
        return address;
    }

    /**
     * 根据经纬度获取地址
     *
     * @return
     */
    public static String getRealAddressByLatLon(String lat, String lon) {
        if (StringUtils.isBlank(lat) || StringUtils.isBlank(lon)) {
            return null;
        }
        String template = "?postStr={'lon':{},'lat':{},'ver':1}&type=geocode&tk=2cb86c8cd80272f4ad2173ae61553097";
        String parameter = StrUtil.format(template, lon, lat);
        String result = HttpUtil.get(TIANDITU_API_GEOCODER + parameter);
        if (StringUtils.isNotBlank(result)) {
            JSONObject jsonObject = JSONUtil.parseObj(result);
            if (jsonObject != null && jsonObject.containsKey("result")) {
                JSONObject resultJson = jsonObject.getJSONObject("result");
                return resultJson.getStr("formatted_address");
            }
        }
        return null;
    }

}
