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

import com.park.biz.domain.bo.patrol.PatrolPlanPointBo;
import com.park.biz.service.patrol.IPatrolPlanPointService;
import com.park.biz.domain.vo.patrol.PatrolPlanPointVo;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 巡检计划点位Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检计划点位控制器", tags = {"自身控制器-巡检计划点位管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolPlanPoint")
public class PatrolPlanPointController extends BaseController {

    private final IPatrolPlanPointService iPatrolPlanPointService;

    /**
     * 查询巡检计划点位列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检计划点位列表")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:list')")
    @GetMapping("/list")
    public TableDataInfo<PatrolPlanPointVo> list(@Validated(QueryGroup.class) PatrolPlanPointBo bo, PageQuery pageQuery) {
        return iPatrolPlanPointService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检计划点位列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检计划点位列表")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:export')")
    @Log(title = "巡检计划点位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolPlanPointBo bo, HttpServletResponse response) {
        List<PatrolPlanPointVo> list = iPatrolPlanPointService.queryList(bo);
        ExcelUtil.exportExcel(list, "巡检计划点位", PatrolPlanPointVo.class, response);
    }

    /**
     * 获取巡检计划点位详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检计划点位详细信息")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:query')")
    @GetMapping("/{id}")
    public AjaxResult<PatrolPlanPointVo> getInfo(@ApiParam("主键")
                                                  @NotNull(message = "主键不能为空")
                                                  @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolPlanPointService.queryById(id));
    }

    /**
     * 新增巡检计划点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增巡检计划点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:add')")
    @Log(title = "巡检计划点位", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody PatrolPlanPointBo bo) {
        return toAjax(iPatrolPlanPointService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改巡检计划点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改巡检计划点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:edit')")
    @Log(title = "巡检计划点位", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody PatrolPlanPointBo bo) {
        return toAjax(iPatrolPlanPointService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除巡检计划点位
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检计划点位")
    @PreAuthorize("@ss.hasPermi('biz:patrolPlanPoint:remove')")
    @Log(title = "巡检计划点位" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iPatrolPlanPointService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
