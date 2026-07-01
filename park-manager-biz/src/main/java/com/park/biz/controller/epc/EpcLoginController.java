package com.park.biz.controller.epc;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.vo.wisdomRiver.WisdomRiverUrl;
import com.park.biz.service.epc.IEpcLoginService;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.domain.AjaxResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/25
 */
@Api(value = "环保系统登录", tags = { "环保系统登录" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/epc")
public class EpcLoginController {

    private final IEpcLoginService iEpcLoginService;

    /**
     * 获取环保码系统访问路径
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取环保码系统访问路径")
    @GetMapping("/getSysUrl")
    @RepeatSubmit(interval = 3000)
    @ApiImplicitParams({
        @ApiImplicitParam(name = "type", value = "登陆类型，1:web，2:H5，为空默认web", required = true),
    })
    public AjaxResult<List<WisdomRiverUrl>> getSysUrl(Integer type) {
        return iEpcLoginService.getSysUrl(type);
    }

}
