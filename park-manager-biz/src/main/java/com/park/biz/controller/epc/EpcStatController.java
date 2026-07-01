package com.park.biz.controller.epc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.vo.epc.EpcStatDay;
import com.park.biz.service.epc.IEpcStatService;
import com.park.common.annotation.Encrypt;
import com.park.common.core.domain.AjaxResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * @Author: WenWeiJing
 * @Date: 2022/3/31
 */
@Validated
@Api(value = "环保码统计", tags = { "环保码统计" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/sate")
public class EpcStatController {


    private final IEpcStatService iEpcStatService;

    /**
     * 企业环保码当日统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("企业环保码当日统计")
    @GetMapping("/toDyaStat")
    public AjaxResult<EpcStatDay> toDayStat() {
        return iEpcStatService.toDayStat();
    }
}
