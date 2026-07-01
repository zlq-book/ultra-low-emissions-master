package com.park.biz.controller.drain;

import com.park.biz.domain.bo.drain.DeviceTotalFlowDataBo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceCalculateVo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceVo;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsChartVo;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedVo;
import com.park.biz.service.drain.IDeviceFlowStatisticsService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 智慧排水-流量统计-排水设施智慧化感知抽象Controller
 *
 * @author whl
 * @date 2024-12-05
 */
@Validated
@Api(value = "智慧排水-流量统计-排水设施智慧化感知抽象控制器", tags = { "智慧排水-流量统计" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/flowStatistics")
public class DeviceFlowStatisticsController extends BaseController {

    private final IDeviceFlowStatisticsService iDeviceFlowStatisticsService;

    /**
     * 查询流量统计列表
     */
//    @com.park.common.annotation.Encrypt
    @ApiOperation("查询流量统计列表")
//    @PreAuthorize("@ss.hasPermi('biz:flowStatistics:list')")
    @GetMapping("/list")
    public TableDataInfo<DeviceFlowStatisticsVo> list(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        return iDeviceFlowStatisticsService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取站点流量统计详细信息列表数据
     */
//    @com.park.common.annotation.Encrypt
    @ApiOperation("获取站点流量统计详细信息")
//    @PreAuthorize("@ss.hasPermi('biz:flowStatistics:query')")
    @GetMapping("/query")
    public TableDataInfo<DeviceFlowStatisticsVo> getInfo(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        return iDeviceFlowStatisticsService.selectFlowStatisticsByDeviceAndTimeRange(bo,pageQuery);
    }

    /**
     * 获取站点流量统计图表数据
     */
//    @com.park.common.annotation.Encrypt
    @ApiOperation("获取站点流量统计图表数据")
//    @PreAuthorize("@ss.hasPermi('biz:flowStatistics:query')")
    @GetMapping("/queryChart")
    public AjaxResult<DeviceFlowStatisticsChartVo> getChartInfo(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        return AjaxResult.success(iDeviceFlowStatisticsService.selectFlowStatisticsByDeviceAndTimeRangeChart(bo,pageQuery));
    }
}
