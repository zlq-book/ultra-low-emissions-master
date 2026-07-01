package com.park.biz.controller.wisdomRiver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.service.wisdomRiver.IWisdomRiverService;
import com.park.common.core.domain.AjaxResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/16
 */
@Validated
@Api(value = "智慧河道", tags = { "智慧河道" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/wisdomRiver")
public class WisdomRiverController {

    private final IWisdomRiverService iWisdomRiverService;

    /**
     * 获取智慧河道系统访问url
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取智慧河道系统访问url")
    @GetMapping("/getUrl")
    public AjaxResult<String> getUrl() {
        return iWisdomRiverService.getUrl();
    }
}
