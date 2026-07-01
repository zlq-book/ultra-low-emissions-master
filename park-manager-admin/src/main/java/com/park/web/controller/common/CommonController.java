package com.park.web.controller.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;
import com.park.common.core.domain.AjaxResult;
import com.park.common.utils.ip.AddressUtils;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 公共接口
 *
 * @author Xhao
 */
@Api(value = "公共接口", tags = { "公共接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/common")
public class CommonController {

    /**
     * 根据经纬度获取地址
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据经纬度获取地址")
    @GetMapping("/getRealAddressByLatLon")
    public AjaxResult getRealAddressByLatLon(@RequestParam(value = "lat") String lat,
        @RequestParam(value = "lon") String lon) {
        String address = AddressUtils.getRealAddressByLatLon(lat, lon);
        return AjaxResult.success("操作成功", address);
    }

}
