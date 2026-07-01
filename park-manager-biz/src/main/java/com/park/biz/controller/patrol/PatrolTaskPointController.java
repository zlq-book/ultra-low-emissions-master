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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.patrol.PatrolTaskPointBo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.service.patrol.IPatrolTaskPointService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 巡检任务点位Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检任务点位控制器", tags = { "自身控制器-巡检任务点位管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolTaskPoint")
public class PatrolTaskPointController extends BaseController {

    private final IPatrolTaskPointService iPatrolTaskPointService;

    /**
     * 查询巡检任务点位列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检任务点位列表")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:list')")
    @GetMapping("/list")
    public TableDataInfo<PatrolTaskPointVo> list(@Validated(QueryGroup.class) PatrolTaskPointBo bo,
        PageQuery pageQuery) {
        return iPatrolTaskPointService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检任务点位列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检任务点位列表")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:export')")
    @Log(title = "巡检任务点位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolTaskPointBo bo, HttpServletResponse response) {
        List<PatrolTaskPointVo> list = iPatrolTaskPointService.queryList(bo);
        ExcelUtil.exportExcel(list, "巡检任务点位", PatrolTaskPointVo.class, response);
    }

    /**
     * 获取巡检任务点位详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检任务点位详细信息")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:query')")
    @GetMapping("/{id}")
    public AjaxResult<PatrolTaskPointVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolTaskPointService.queryById(id));
    }

    /**
     * 新增巡检任务点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增巡检任务点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:add')")
    @Log(title = "巡检任务点位", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@RequestBody PatrolTaskPointBo bo) {
        return toAjax(iPatrolTaskPointService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改巡检任务点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改巡检任务点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:edit')")
    @Log(title = "巡检任务点位", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody PatrolTaskPointBo bo) {
        return toAjax(iPatrolTaskPointService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除巡检任务点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检任务点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolTaskPoint:remove')")
    @Log(title = "巡检任务点位", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iPatrolTaskPointService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
