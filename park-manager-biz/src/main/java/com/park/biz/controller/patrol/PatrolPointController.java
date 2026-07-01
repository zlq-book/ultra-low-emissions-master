package com.park.biz.controller.patrol;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.mobile.PatrolPointIsInRangeBo;
import com.park.biz.service.patrol.PatrolPointService;
import com.park.biz.domain.vo.PointVo;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "巡检点位接口", tags = { "巡检管理-巡检点位" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolPoint")
public class PatrolPointController extends BaseController {

    private final PatrolPointService patrolPointService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检点位列表")
    @GetMapping("/listByCompany")
    public TableDataInfo<PointVo> listByCompany(
        @RequestParam(value = "searchValue", required = false) String searchValue,
        @RequestParam("patrolCompanyId") Long patrolCompanyId,
        @RequestParam(value = "pointType", required = false) Integer pointType,
        PageQuery pageQuery) {
        return patrolPointService.pointList(searchValue, patrolCompanyId, pointType, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("是否处于点位范围内")
    @GetMapping("/isInPointRange")
    public AjaxResult<Boolean> isInPointRange(PatrolPointIsInRangeBo bo) {
        return AjaxResult.success(patrolPointService.isInPointRange(bo));
    }

}
