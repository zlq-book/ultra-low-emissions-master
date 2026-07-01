package com.park.biz.controller.alarm;

import com.park.biz.domain.bo.alarm.AlarmPlanBo;
import com.park.biz.domain.vo.alarm.AlarmPlanVo;
import com.park.biz.service.alarm.IAlarmPlanService;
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
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Arrays;

/**
 * @ClassName AlarmPlanController
 * @Description 预警计划控制器
 * @Author fanxq
 * @Date 2023/10/9 14:55
 * @Version 1.0
 */
@Validated
@Api(value = "预警计划控制器", tags = {"预警设置"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/alarmPlan")
public class AlarmPlanController extends BaseController {

    private final IAlarmPlanService iAlarmPlanService;

    /*
     * 查询预警列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.alarm.AlarmPlanVo>
     * @exception
     * @date 2023/10/9 15:16
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询预警列表")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:list')")
    @GetMapping("/list")
    public TableDataInfo<AlarmPlanVo> list(@Validated(QueryGroup.class) AlarmPlanBo bo, PageQuery pageQuery) {
        return iAlarmPlanService.queryPageList(bo, pageQuery);
    }

    /*
     * 获取预警计划详细信息
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<com.park.biz.domain.vo.alarm.AlarmPlanVo>
     * @exception
     * @date 2023/10/9 15:16
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取预警计划详细信息")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:query')")
    @GetMapping("/{id}")
    public AjaxResult<AlarmPlanVo> getInfo(@ApiParam("主键")
                                           @NotNull(message = "主键不能为空")
                                           @PathVariable("id") Long id) {
        return AjaxResult.success(iAlarmPlanService.queryById(id));
    }

    /*
     * 新增预警计划
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/9 15:16
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增预警计划")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:add')")
    @Log(title = "预警计划", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody AlarmPlanBo bo) {
        return toAjax(iAlarmPlanService.insertByBo(bo) ? 1 : 0);
    }

    /*
     * 修改预警计划
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/9 15:16
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改预警计划")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:edit')")
    @Log(title = "预警计划", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmPlanBo bo) {
        return toAjax(iAlarmPlanService.updateByBo(bo) ? 1 : 0);
    }

    /*
     * 删除预警计划
     * @author fanxq
     * @param ids
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/9 15:17
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除预警计划")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:remove')")
    @Log(title = "预警计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iAlarmPlanService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
