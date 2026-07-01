package com.park.biz.third.Upstream.utils;

import cn.hutool.core.text.CharSequenceUtil;
import com.park.biz.third.Upstream.req.WSSsdrAddress;
import com.park.common.exception.base.BaseException;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AddressUtil {

    private AddressUtil() {}

    /**
     * 从地址串中解析提取出市区县等信息
     * @param address   地址信息
     * @return          解析后的地址Map
     */
    private static Map<String,String> addressResolution(String address){
        //1.地址的正则表达式
        String regex = "^(?<city>[^市县区]+市|市辖区)(?<county>[^市县区]+(?:区|县|市内区|林区|特区))?(?<address>(?:[^\\n]*))$";
        //2、创建匹配规则
        Matcher m = Pattern.compile(regex).matcher(address);
        String province;
        String city;
        String county;
        String detailAddress;
        Map<String,String> map = new HashMap<>(16);

        while (m.find()){
            //加入市
            city = m.group("city");
            map.put("city", city == null ? "" : city.trim());
            //加入区
            county = m.group("county");
            map.put("county", county == null ? "" : county.trim());
            //详细地址
            detailAddress = m.group("address");
            map.put("address", detailAddress == null ? "" : detailAddress.trim());
        }
        return map;
    }

    /**
     * 根据地址获取解析后的地址对象
     * @param address   解析前地址Str
     * @return          解析后地址对象
     */
    public static WSSsdrAddress resolveAddress(String address) {
        if (CharSequenceUtil.isBlank(address)) {
            throw new BaseException("地址出错");
        }
        Map<String, String> addressMap = addressResolution(address);
        return new WSSsdrAddress( addressMap.get("city"), addressMap.get("county"), addressMap.get("address"));
    }

}
