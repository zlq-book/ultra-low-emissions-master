package com.park.biz.controller.patrol;

import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.patrol.PatrolPlanAddBo;
import com.park.biz.domain.bo.patrol.PatrolPlanBo;
import com.park.biz.service.patrol.IPatrolPlanService;
import com.park.biz.domain.vo.patrol.PatrolPlanVo;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.BasePostBo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 巡检计划管理Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检计划接口", tags = { "巡检管理-巡检计划" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolPlan")
public class PatrolPlanController extends BaseController {

    private final IPatrolPlanService iPatrolPlanService;

    /**
     * 查询巡检计划管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检计划管理列表")
    @GetMapping("/list")
    public TableDataInfo<PatrolPlanVo> list(@Validated(QueryGroup.class) PatrolPlanBo bo, PageQuery pageQuery) {
        return iPatrolPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检计划管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检计划管理列表")
    @Log(title = "巡检计划管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolPlanBo bo, HttpServletResponse response) {
        List<PatrolPlanVo> list = iPatrolPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "巡检计划管理", PatrolPlanVo.class, response);
    }

    /**
     * 获取巡检计划管理详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检计划管理详细信息")
    @GetMapping("/{id}")
    public AjaxResult<PatrolPlanVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolPlanService.queryById(id));
    }

    /**
     * 新增巡检计划
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增巡检计划")
    @Log(title = "巡检计划管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated @RequestBody PatrolPlanAddBo bo) {
        iPatrolPlanService.add(bo);
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("暂停巡检计划")
    @RepeatSubmit()
    @PostMapping("/pause")
    public AjaxResult<Void> pause(@RequestBody BasePostBo bo) {
        iPatrolPlanService.pause(bo.getId());
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("恢复巡检计划")
    @RepeatSubmit()
    @PostMapping("/recover")
    public AjaxResult<Void> recover(@RequestBody BasePostBo bo) {
        iPatrolPlanService.recover(bo.getId());
        return success();
    }

    /**
     * 删除巡检计划管理
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检计划管理")
    @Log(title = "巡检计划管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iPatrolPlanService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
