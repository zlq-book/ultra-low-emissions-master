package com.park.biz.controller.drain;

import com.park.biz.domain.bo.drain.DrainClassificationAlarmBo;
import com.park.biz.domain.bo.drain.DrainClassificationProblemBo;
import com.park.biz.domain.vo.drain.DrainClassificationAlarmVo;
import com.park.biz.domain.vo.drain.DrainClassificationProblemVo;
import com.park.biz.service.drain.IDrainClassificationAlarmService;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * @ClassName DrainClassificationAlarmController
 * @Description 智能监控控制器
 * @Author fanxq
 * @Date 2024/9/14 15:08
 * @Version 1.0
 */
@Validated
@Api(value = "智能监控控制器", tags = {"排口分级管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainClassificationAlarm")
public class DrainClassificationAlarmController extends BaseController {

    private final IDrainClassificationAlarmService iDrainClassificationAlarmService;

    /*
     * 查询智能监控列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationAlarmVo>
     * @exception
     * @date 2024/9/14 15:13
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询智能监控列表")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationAlarm:list')")
    @GetMapping("/list")
    public TableDataInfo<DrainClassificationAlarmVo> list(@Validated(QueryGroup.class) DrainClassificationAlarmBo bo, PageQuery pageQuery) {
        return iDrainClassificationAlarmService.queryPageList(bo, pageQuery);
    }

    /*
     * 删除智能监控
     * @author fanxq
     * @param ids
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/14 15:15
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除智能监控")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationAlarm:remove')")
    @Log(title = "智能监控", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iDrainClassificationAlarmService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /*
     * 导出智能监控
     * @author fanxq
     * @param bo
     * @param response
     * @exception
     * @date 2024/9/14 15:15
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出智能监控")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationAlarm:export')")
    @Log(title = "智能监控", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainClassificationAlarmBo bo, HttpServletResponse response) {
        List<DrainClassificationAlarmVo> list = iDrainClassificationAlarmService.queryList(bo);
        ExcelUtil.exportExcel(list, "智能监控", DrainClassificationAlarmVo.class, response);
    }

    /*
     * 智能监控核实
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/14 15:19
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("智能监控核实")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationAlarm:confirm')")
    @Log(title = "智能监控", businessType = BusinessType.EXPORT)
    @RepeatSubmit()
    @PostMapping("/confirm")
    public AjaxResult<Void> confirm(@RequestBody DrainClassificationAlarmBo bo) {
        iDrainClassificationAlarmService.confirm(bo);
        return success();
    }
}
