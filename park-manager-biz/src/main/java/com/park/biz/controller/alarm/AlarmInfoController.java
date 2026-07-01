package com.park.biz.controller.alarm;

import java.util.List;
import java.util.Arrays;

import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.vo.alarm.AlarmInfoDTO;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.alarm.AlarmTypeNumVo;
import com.park.biz.service.alarm.IAlarmInfoService;
import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.annotation.Log;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;
import com.park.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 告警信息Controller
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Validated
@Api(value = "告警信息控制器", tags = {"告警信息管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/alarmInfo")
public class AlarmInfoController extends BaseController {

    private final IAlarmInfoService iAlarmInfoService;

    /**
     * 查询告警信息列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询告警信息列表")
    @GetMapping("/list")
    public TableDataInfo<AlarmInfoVo> list(@Validated(QueryGroup.class) AlarmInfoBo bo, PageQuery pageQuery) {
        return iAlarmInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 审核人员撤回处置流程
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("审核人员撤回处置流程")
    @PutMapping("/revoke")
    public AjaxResult<Void> revoke(@Validated(EditGroup.class) @RequestBody AlarmInfoBo bo) {
        return toAjax(iAlarmInfoService.revoke(bo));
    }

    /**
     * 结束告警信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("结束告警信息")
    @PutMapping("/end")
    public AjaxResult<Void> end(String alarmId) {
        return toAjax(iAlarmInfoService.end(alarmId));
    }
    /**
     * 导出告警信息列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出告警信息列表")
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "告警信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated AlarmInfoBo bo, HttpServletResponse response) {
        List<AlarmInfoVo> list = iAlarmInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "告警信息", AlarmInfoVo.class, response);
    }

    /**
     * 获取告警信息详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取告警信息详细信息")
    @GetMapping("/{id}")
    public AjaxResult<AlarmInfoVo> queryAlarm(@ApiParam("主键")
                                              @NotNull(message = "主键不能为空")
                                              @PathVariable("id") Long id) {
        return AjaxResult.success(iAlarmInfoService.queryAlarm(id));
    }

    /**
     * 新增告警信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增告警信息")
    @Log(title = "告警信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody AlarmInfoBo bo) {
        return toAjax(iAlarmInfoService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改告警信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改告警信息")
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "告警信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmInfoBo bo) {
        return toAjax(iAlarmInfoService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 新增业务告警信息和流程节点
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增业务告警信息和流程节点")
    @Log(title = "新增业务告警信息和流程节点", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/busAdd")
    public AjaxResult<Void> busAdd(@Validated(AddGroup.class) @RequestBody AlarmInfoBo bo) {
        return toAjax(iAlarmInfoService.busInsertByBo(bo) ? 1 : 0);
    }


    /**
     * 获取告警类型报警数量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取告警类型报警数量")
    @Log(title = "获取告警类型报警数量", businessType = BusinessType.INSERT)
    //@RepeatSubmit()
    @GetMapping("/getAlarmNums")
    public AjaxResult<List<AlarmTypeNumVo>> getAlarmNums() {
        return AjaxResult.success(iAlarmInfoService.getAlarmNums());
    }
}
