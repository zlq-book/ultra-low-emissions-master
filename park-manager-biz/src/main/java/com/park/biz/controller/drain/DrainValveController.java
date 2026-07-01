package com.park.biz.controller.drain;

import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.bo.drain.ValveDataListBo;
import com.park.biz.domain.entity.valve.DrainValve;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.biz.service.valve.IDrainValveService;
import com.park.common.annotation.Encrypt;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 智慧排水-阀门变化数据-雨水设施智慧化感知抽象Controller
 *
 * @author whl
 * @date 2023-11-01
 */
@Validated
@Api(value = "智慧排水-阀门变化数据-雨水设施智慧化感知抽象控制器", tags = { "智慧排水-设备管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainValve")
public class DrainValveController {
    private final IDrainValveService iDrainValveService;

    @Encrypt
    @ApiOperation("智慧设备-阀门变化记录")
    @GetMapping("/reportRecord")
    public TableDataInfo<DrainValve> reportRecord(@Validated(ValveDataListBo.class) ValveDataListBo bo, PageQuery pageQuery) {
        return iDrainValveService.deviceReportRecord(bo,pageQuery);
    }
}
