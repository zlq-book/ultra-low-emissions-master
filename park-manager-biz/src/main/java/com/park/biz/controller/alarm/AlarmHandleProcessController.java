package com.park.biz.controller.alarm;

import java.util.List;
import java.util.Arrays;

import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.vo.alarm.AlarmHandleProcessVo;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.service.alarm.IAlarmHandleProcessService;
import com.park.common.core.domain.entity.SysUser;
import com.park.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.park.biz.domain.bo.alarm.AlarmHandleProcessBo;
import com.park.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 告警信息用户处置过程Controller
 *
 * @author bigtrack
 * @date 2023-12-13
 */
@Validated
@Api(value = "告警信息用户处置过程控制器", tags = {"告警信息用户处置过程管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/alarmHandleProcess")
public class AlarmHandleProcessController extends BaseController {

    private final IAlarmHandleProcessService iAlarmHandleProcessService;

    private final ISysUserService sysUserService;

    /**
     * 所有预警信息列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("所有预警信息列表")
    @GetMapping("/alarmList")
    public TableDataInfo<AlarmHandleProcessVo> alarmList(@Validated(QueryGroup.class) AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId) {
        return iAlarmHandleProcessService.alarmList(bo, pageQuery);
    }
    /**
     * 获取分配到自己头上的预警信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取分配到自己头上的已处理预警信息")
    @GetMapping("/myAlredyList")
    public TableDataInfo<AlarmHandleProcessVo> myAlredyList(@Validated(QueryGroup.class) AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId) {
        return iAlarmHandleProcessService.myAlredyList(bo, pageQuery,userId);
    }

    /**
     * 获取分配到自己头上的预警信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取分配到自己头上的未处理预警信息")
    @GetMapping("/myNotList")
    public TableDataInfo<AlarmHandleProcessVo> myNotList(@Validated(QueryGroup.class) AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId) {
        return iAlarmHandleProcessService.myNotList(bo, pageQuery,userId);
    }

    /**
     * 分配部门负责人
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("分配部门负责人")
    @PutMapping("/shareLeaders")
    public AjaxResult<Void> shareLeaders(@RequestParam("leaderIds")String leaderIds,@RequestParam("alarmId")String alarmId) {
        return toAjax(iAlarmHandleProcessService.shareLeaders(leaderIds,alarmId));
    }

    /**
     * 分配部门处置人
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("分配部门处置人")
    @PostMapping("/shareHandleUser")
    public AjaxResult<Void> shareHandleUser(@RequestBody AlarmHandleProcess alarmHandleProcess) {
        return toAjax(iAlarmHandleProcessService.shareHandleUser(alarmHandleProcess));
    }

    /**
     * 退回处置流程
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("退回处置流程")
    @PutMapping("/retreat")
    public AjaxResult<Void> retreat(Long processId) {
        return toAjax(iAlarmHandleProcessService.retreat(processId));
    }

    /**
     * 获取部门负责人
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取部门负责人")
    @GetMapping("/getLeaders")
    public List<SysUser> getLeaders(Long alarmId) {
        return sysUserService.getLeaders(alarmId);
    }

    /**
     * 获取部门人员
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取部门人员")
    @GetMapping("/getDeptUser")
    public AjaxResult<Void> getDeptUsers(Long deptId) {
        AjaxResult ajax = new AjaxResult<>();
        ajax.setCode(200);
        ajax.setMsg("干死小程序");
        ajax.setData(sysUserService.getDeptUsers(deptId));
        return ajax;
//        return toAjax(sysUserService.getDeptUsers(deptId));
    }

    /**
     * 忽略
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("忽略")
    @PutMapping("/ignore")
    public AjaxResult<Void> ignore(@RequestParam("alarmInfoId")Long alarmInfoId) {
        iAlarmHandleProcessService.ignore(alarmInfoId);
        return toAjax(true);
    }

    /**
     * 处置
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("处置")
    @PutMapping("/handle")
    public AjaxResult<Void> handle(String handleResult,String handlePic,String processId) {
        return toAjax(iAlarmHandleProcessService.handle(handleResult,handlePic,processId));
    }

    /**
     * 获取告警信息用户处置过程详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取告警信息用户处置过程详细信息")
    @GetMapping("/{id}")
    public AjaxResult<AlarmHandleProcessVo> getInfo(@ApiParam("主键")
                                                    @NotNull(message = "主键不能为空")
                                                    @PathVariable("id") Long id) {
        return AjaxResult.success(iAlarmHandleProcessService.queryById(id));
    }

    /**
     * 修改告警信息用户处置过程
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改告警信息用户处置过程")
    @Log(title = "告警信息用户处置过程", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmHandleProcessBo bo) {
        return toAjax(iAlarmHandleProcessService.updateByBo(bo) ? 1 : 0);
    }

}
