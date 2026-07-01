package com.park.biz.controller.test;

import org.influxdb.dto.QueryResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.manager.InfluxDbManager;
import com.park.common.core.controller.BaseController;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Api(value = "测试influxDb接口", tags = { "测试influxDb接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/test/influxDb")
public class TestInfluxDbController extends BaseController {

    private final InfluxDbManager influxDbManager;

    @com.park.common.annotation.Encrypt
    @ApiOperation("执行influxDbSql")
    @PostMapping("/execSql")
    public void execSql(@RequestParam String sql) {
        QueryResult queryResult = influxDbManager.execSql(sql);
        log.info("influxDb Sql执行结果 -> {}", queryResult);
    }

}
