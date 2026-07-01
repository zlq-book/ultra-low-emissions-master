package com.park.biz.controller.mobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.event.EventStatsListBo;
import com.park.biz.domain.vo.event.EventStatsVo;
import com.park.biz.service.event.IEventStatsService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 数据统计Controller
 *
 * @author yz
 * @date 2022-01-29
 */
@Validated
@Api(value = "数据统计控制器", tags = { "移动端-统计报表接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/eventStats")
@PreAuthorize("@ss.hasPermi('biz:phone:month-report')")
public class MobileStatsController extends BaseController {

    private final IEventStatsService iEventStatsService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("统计报表-列表")
    @GetMapping("/list")
    public TableDataInfo<EventStatsVo> list(EventStatsListBo bo, PageQuery pageQuery) {
        return iEventStatsService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("统计报表-详情")
    @GetMapping("/info/{month}")
    public AjaxResult<EventStatsVo> info(@PathVariable("month") String month) {
        return AjaxResult.success(iEventStatsService.queryByMonth(month));
    }
}
