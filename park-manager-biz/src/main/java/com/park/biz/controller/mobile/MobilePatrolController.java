package com.park.biz.controller.mobile;

import javax.validation.constraints.NotNull;

import com.park.biz.domain.bo.patrol.MobilePatrolTaskPointBo;
import com.park.biz.domain.bo.patrol.PatrolPlanBo;
import com.park.biz.domain.bo.patrol.PatrolTaskPointBo;
import com.park.biz.domain.vo.patrol.PatrolPlanVo;
import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import com.park.biz.service.patrol.IPatrolPlanService;
import com.park.biz.service.patrol.IPatrolTaskPointService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.mobile.PatrolFinishBo;
import com.park.biz.domain.bo.mobile.PatrolPointIsInRangeBo;
import com.park.biz.domain.bo.mobile.PatrolStartBo;
import com.park.biz.domain.bo.mobile.PatrolUserTaskPointBo;
import com.park.biz.domain.vo.PointInfoVo;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.manager.PointManager;
import com.park.biz.service.patrol.PatrolPointService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "移动端-巡检接口", tags = { "移动端-巡检接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/patrol")
@PreAuthorize("@ss.hasPermi('biz:phone:inspection')")
public class MobilePatrolController extends BaseController {

    private final PatrolPointService patrolPointService;
    private final PointManager pointManager;
    private final IPatrolPlanService iPatrolPlanService;
    private final IPatrolTaskPointService iPatrolTaskPointService;

    /**
     * 查询巡检计划管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检计划管理列表")
    @GetMapping("/plantList")
    public TableDataInfo<PatrolPlanVo> list(@Validated(QueryGroup.class) PatrolPlanBo bo, PageQuery pageQuery) {
        return iPatrolPlanService.mobileQueryPageList(bo, pageQuery);
    }


    /**
     * 获取巡检任务点位详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检任务点位详细信息")
    @GetMapping("/getTaskPointById/{id}")
    public AjaxResult<PatrolTaskPointVo> getInfo(@ApiParam("主键")
                                                 @NotNull(message = "主键不能为空")
                                                 @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolTaskPointService.queryById(id));
    }

    /**
     * 巡检任务点位处置（问题上报）
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检任务点位处置（问题上报）")
    @Log(title = "巡检任务点位处置（问题上报）", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/handle")
    public AjaxResult<Void> handle(@Validated(EditGroup.class) @RequestBody MobilePatrolTaskPointBo bo) {
        return toAjax(iPatrolTaskPointService.mobileUpdateByBo(bo) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检任务列表")
    @GetMapping("/userTaskPointList")
    public TableDataInfo<PatrolTaskPointVo> userTaskPointList(PatrolUserTaskPointBo bo, PageQuery pageQuery) {
        return patrolPointService.userTaskPointList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检任务详情")
    @GetMapping("/userTaskPointInfo/{id}")
    public AjaxResult<PatrolTaskPointVo> userTaskPointInfo(@ApiParam("主键")
                                                               @NotNull(message = "主键不能为空")
                                                               @PathVariable("id") Long id) {
        return AjaxResult.success(patrolPointService.userTaskPointInfo(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检任务详情(埭溪)")
    @GetMapping("/taskPointInfo/{id}")
    public AjaxResult<PatrolTaskVo> taskPointInfo(@ApiParam("主键")
                                                       @NotNull(message = "主键不能为空")
                                                       @PathVariable("id") Long id) {
        return AjaxResult.success(patrolPointService.taskPointInfo(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检任务提交")
    @GetMapping("/finishPatrolTask/{id}")
    public AjaxResult<Void> finishPatrolTask(@ApiParam("主键")
                                                 @NotNull(message = "主键不能为空")
                                                 @PathVariable("id") Long id) {
        if (patrolPointService.finishPatrolTask(id)){
            return toAjax(1);
        }else {
            return toAjax(0).setMsg("任务下存在未巡检点位！");
        }
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("是否处于点位范围内")
    @GetMapping("/isInPointRange")
    public AjaxResult<Boolean> isInPointRange(PatrolPointIsInRangeBo bo) {
        return AjaxResult.success(patrolPointService.isInPointRange(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("开始巡检")
    @PostMapping("/startPatrol")
    public AjaxResult<PatrolTaskPointVo> startPatrol(@RequestBody PatrolStartBo bo) {
        return AjaxResult.success(patrolPointService.startPatrol(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("完成巡检")
    @PostMapping("/finishPatrol")
    public AjaxResult<Long> finishPatrol(@RequestBody PatrolFinishBo bo) {
        return AjaxResult.success(patrolPointService.finishPatrol(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检点列表")
    @GetMapping("/userPointList")
    public TableDataInfo<PointVo> userPointList(PageQuery pageQuery) {
        return patrolPointService.userPointList(pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("点位详情")
    @GetMapping("/pointInfo")
    public AjaxResult<PointInfoVo> pointInfo(@RequestParam("pointId") Long pointId,
        @RequestParam("pointType") Integer pointType) {
        return AjaxResult.success(pointManager.pointInfo(pointId, pointType));
    }

}
