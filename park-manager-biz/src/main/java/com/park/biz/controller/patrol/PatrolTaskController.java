package com.park.biz.controller.patrol;

import com.park.biz.domain.bo.patrol.PatrolTaskBo;
import com.park.biz.domain.vo.patrol.PatrolNumsVo;
import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import com.park.biz.service.patrol.IPatrolTaskService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Arrays;
import java.util.List;

/**
 * 巡检任务管理Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检任务管理控制器", tags = {"巡检管理-巡检任务"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolTask")
public class PatrolTaskController extends BaseController {

    private final IPatrolTaskService iPatrolTaskService;

    /**
     * 查询巡检任务管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检任务管理列表")
    @GetMapping("/list")
    public TableDataInfo<PatrolTaskVo> list(@Validated(QueryGroup.class) PatrolTaskBo bo, PageQuery pageQuery) {
        return iPatrolTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检任务管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检任务管理列表")
    @Log(title = "巡检任务管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolTaskBo bo, HttpServletResponse response) {
        List<PatrolTaskVo> list = iPatrolTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "巡检任务管理", PatrolTaskVo.class, response);
    }

    /**
     * 获取巡检任务管理详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检任务管理详细信息")
    @GetMapping("/{id}")
    public AjaxResult<PatrolTaskVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolTaskService.queryById(id));
    }

    /**
     * 删除巡检任务管理
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检任务管理")
    @Log(title = "巡检任务管理" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iPatrolTaskService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("审核通过")
    @RepeatSubmit()
    @PostMapping("/pass")
    public AjaxResult<Void> pass(@RequestBody PatrolTaskBo bo) {
        iPatrolTaskService.pass(bo);
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("审核拒绝")
    @RepeatSubmit()
    @PostMapping("/refuse")
    public AjaxResult<Void> refuse(@RequestBody PatrolTaskBo bo) {
        iPatrolTaskService.refuse(bo);
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检维护统计")
//    @RepeatSubmit()
    @GetMapping("/getpatrolNums")
    public AjaxResult<PatrolNumsVo> getpatrolNums() {
        return AjaxResult.success(iPatrolTaskService.getpatrolNums());
    }
}
