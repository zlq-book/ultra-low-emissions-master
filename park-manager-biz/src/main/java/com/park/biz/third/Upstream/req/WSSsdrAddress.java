package com.park.biz.third.Upstream.req;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.park.common.exception.base.BaseException;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class WSSsdrAddress implements Serializable {

    private String city;

    private String county;

    private String address;

    public WSSsdrAddress(String city, String county, String address) {
        if (StringUtils.isBlank(city) ||
            StringUtils.isBlank(county) ||
            StringUtils.isBlank(address)) {
            System.out.println(city+"=="+county+"=="+address+"===============");
            throw new BaseException("地址出错");
        }
        this.city = city;
        this.county = county;
        this.address = address;
    }
}
