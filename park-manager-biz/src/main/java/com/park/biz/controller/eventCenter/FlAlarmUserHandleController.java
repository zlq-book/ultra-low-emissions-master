package com.park.biz.controller.eventCenter;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.bo.FlAlarmUserHandleBo;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.ActivitiHighLineDTO;
import com.park.activiti.domain.dto.DeviceAlarmInfo;
import com.park.activiti.domain.vo.FlAlarmUserHandleVo;
import com.park.activiti.domain.vo.ProcessHistoryVo;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.ActivitiHistoryService;
import com.park.activiti.service.IFlAlarmInfoService;
import com.park.activiti.service.IFlAlarmUserHandleService;
import com.park.activiti.service.TaskExecuteService;
import com.park.activiti.uitil.HandleStateUtil;
import com.park.biz.domain.bo.drain.SensorWarnRecordListBo;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.vo.drain.SensorWarnRecordVo;
import com.park.biz.manager.InfluxDbManager;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.enums.FlAlarmDeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.poi.ExcelUtil;
import com.park.system.mapper.SysUserMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 告警信息用户处理数据Controller
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Validated
@Api(value = "告警信息用户处理数据控制器", tags = { "告警信息用户处理数据管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/eventCenter/alarmUserHandle")
public class FlAlarmUserHandleController extends BaseController {

    private final IFlAlarmInfoService iFlAlarmInfoService;
    private final IFlAlarmUserHandleService iFlAlarmUserHandleService;
    private final TaskExecuteService taskExecuteService;
    private final ActivitiHistoryService activitiHistoryService;
    private final InfluxDbManager influxDbManager;

    private final SysUserMapper sysUserMapper;

    @Autowired
    private DrainDeviceMapper drainDeviceMapper;

    /**
     * 查询告警信息用户处理数据列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询告警信息用户处理数据列表")
    //    @PreAuthorize("@ss.hasPermi('biz:eventCenter:alarmMage')")
    @GetMapping("/list")
    public TableDataInfo<FlAlarmUserHandleVo> list(@Validated(QueryGroup.class) FlAlarmUserHandleBo bo,
        PageQuery pageQuery) {
        TableDataInfo<FlAlarmUserHandleVo> result = iFlAlarmUserHandleService.queryPageList(bo, pageQuery);

        for (FlAlarmUserHandleVo alarmUserHandleVo : result.getRows()) {
            if (alarmUserHandleVo.getDeviceId() != null) {
                DrainDevice drainDevice = drainDeviceMapper.selectById(alarmUserHandleVo.getDeviceId());
                if (drainDevice != null) {
                    alarmUserHandleVo.setCompanyName(drainDevice.getRelationName());
                }
            }
        }

        return result;
    }

    /**
     * 获取表单数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取表单数据")
    //    @PreAuthorize("@ss.hasPermi('biz:eventCenter:alarmMage')")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "flowId", value = "流程id", required = true),
        @ApiImplicitParam(name = "taskId", value = "任务id", required = true)
    })
    @GetMapping("/formDataShow")
    public AjaxResult<List<ActWorkflowFormDataDTO>> formDataShow(String flowId, String taskId) {
        return taskExecuteService.formDataShow(flowId, taskId);
    }

    /**
     * 处理任务
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("处理任务")
    //    @PreAuthorize("@ss.hasPermi('biz:eventCenter:alarmMage')")
    @PostMapping("/executeTask")
    @RepeatSubmit(interval = 3000)
    public AjaxResult executeTask(@Validated(AddGroup.class) @RequestBody SubmitFlowVo submitFlowVo)
        throws ParseException {
        return taskExecuteService.executeTask(submitFlowVo);
    }

    /**
     * 更新状态为处置中
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("更新状态为处置中")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "id", value = "id", required = true),
    })
    @GetMapping("/updateDoing")
    public AjaxResult updateDoing(Integer id) {
        return taskExecuteService.updateDoingState(1, id);
    }

    /**
     * 获取流程实例高亮节点
     *
     * @param instanceId
     * @return
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取流程实例高亮节点")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "instanceId", value = "流程实例id", required = true),
    })
    @GetMapping("/gethighLine")
    public AjaxResult gethighLine(String instanceId) {

        ActivitiHighLineDTO activitiHighLineDTO = activitiHistoryService.gethighLine(instanceId);
        return AjaxResult.success(activitiHighLineDTO);

    }

    /**
     * 获取流程实例表单历史数据
     *
     * @param instanceId
     * @return
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取流程实例表单历史数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "instanceId", value = "流程实例id", required = true),
    })
    @GetMapping(value = "/historyFromData")
    public AjaxResult historyFromData(String instanceId) {
        return AjaxResult.success(activitiHistoryService.historyFormDataShow(instanceId));

    }

    /**
     * 流程历史
     *
     * @param instanceId 流程id
     * @return
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("流程历史")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "instanceId", value = "流程实例id", required = true),
    })
    @GetMapping(value = "/processHistory")
    public AjaxResult<List<ProcessHistoryVo>> processHistory(String instanceId) {
        return taskExecuteService.processHistory(instanceId);
    }

    /**
     * 导出告警信息用户处理数据列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出告警信息用户处理数据列表")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:alarmMage')")
    @Log(title = "告警信息用户处理数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated FlAlarmUserHandleBo bo, HttpServletResponse response) {
        List<FlAlarmUserHandleVo> list = iFlAlarmUserHandleService.queryList(bo);
        ExcelUtil.exportExcel(list, "告警信息用户处理数据", FlAlarmUserHandleVo.class, response);
    }

    /**
     * 获取告警信息用户处理数据详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取告警信息用户处理数据详细信息")
    @GetMapping("/{id}")
    public AjaxResult<FlAlarmUserHandleVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        FlAlarmUserHandleVo flAlarmUserHandleVo = iFlAlarmUserHandleService.queryById(id);
        //补充动态表单数据
        if (flAlarmUserHandleVo.getIsProcessTask() == 1) {
            List<ActWorkflowFormDataDTO> data = taskExecuteService.formDataShow(flAlarmUserHandleVo.getFlowId(),
                flAlarmUserHandleVo.getTaskId()).getData();
            flAlarmUserHandleVo.setFormDatas(data);
        }
        //补充其它数据
        flAlarmUserHandleVo.setHandleStateStr(HandleStateUtil.converState(flAlarmUserHandleVo.getHandleState()));
        if (flAlarmUserHandleVo.getHandleId() != null) {
            SysUser sysUser = sysUserMapper.selectById(flAlarmUserHandleVo.getHandleId());
            flAlarmUserHandleVo.setHandleName(sysUser.getNickName());
        }
        flAlarmUserHandleVo.setDeviceTypeStr(
            FlAlarmDeviceTypeEnum.getByCode(flAlarmUserHandleVo.getDeviceType().intValue()).getDesc());

        FlAlarmInfo flAlarmInfo = iFlAlarmInfoService.getById(flAlarmUserHandleVo.getAlarmId());

        flAlarmUserHandleVo.setPointLongitude(flAlarmInfo.getPointLongitude());
        flAlarmUserHandleVo.setPointLatitude(flAlarmInfo.getPointLatitude());
        flAlarmUserHandleVo.setPointLongitudeEnd(flAlarmInfo.getPointLongitudeEnd());
        flAlarmUserHandleVo.setPointLatitudeEnd(flAlarmInfo.getPointLatitudeEnd());
        flAlarmUserHandleVo.setAlarmSize(flAlarmInfo.getAlarmSize());
        flAlarmUserHandleVo.setEndReportTime(flAlarmInfo.getLastReportTime());
        flAlarmUserHandleVo.setAlarmName(flAlarmInfo.getAlarmName());

        return AjaxResult.success(flAlarmUserHandleVo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("告警记录列表")
    @GetMapping("/alarmRecord/list")
    public TableDataInfo<DeviceAlarmInfo> alarmRecordList(
        @RequestParam("alarmId") Long alarmId, PageQuery pageQuery) {
        //查询报警记录
        SensorWarnRecordListBo warnRecordListBo = new SensorWarnRecordListBo();
        warnRecordListBo.setWarnId(alarmId);
        warnRecordListBo.setPageSize(pageQuery.getPageSize());
        warnRecordListBo.setPageNum(pageQuery.getPageNum());
        TableDataInfo<SensorWarnRecordVo> warnRecordList =
            influxDbManager.warnRecordList(warnRecordListBo);
        List<DeviceAlarmInfo> alarmInfoList = warnRecordList.getRows().stream().map(warnRecord -> {
                DeviceAlarmInfo deviceAlarmInfo = new DeviceAlarmInfo();

                String unit = "";
                SensorUnitEnum byName = SensorUnitEnum.getByName(warnRecord.getSensorName());
                if (byName != null && !SensorUnitEnum.PH.equals(byName)) {
                    unit = byName.getUnit();
                }
                String value = new BigDecimal(warnRecord.getSensorValue())
                    .setScale(2, BigDecimal.ROUND_DOWN).toString();

                deviceAlarmInfo.setContent(warnRecord.getSensorName() + ":" + value + unit);
                deviceAlarmInfo.setTime(DateUtils.timestampToDate(Long.valueOf(warnRecord.getReportTime())));
                return deviceAlarmInfo;
            })
            .collect(Collectors.toList());
        return TableDataInfo.build(alarmInfoList, warnRecordList.getTotal());
    }

    /**
     * 新增告警信息用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增告警信息用户处理数据")
    @PreAuthorize("@ss.hasPermi('eventCenter:alarmUserHandle:add')")
    @Log(title = "告警信息用户处理数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody FlAlarmUserHandleBo bo) {
        return toAjax(iFlAlarmUserHandleService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改告警信息用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改告警信息用户处理数据")
    @PreAuthorize("@ss.hasPermi('eventCenter:alarmUserHandle:edit')")
    @Log(title = "告警信息用户处理数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody FlAlarmUserHandleBo bo) {
        return toAjax(iFlAlarmUserHandleService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除告警信息用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除告警信息用户处理数据")
    @PreAuthorize("@ss.hasPermi('eventCenter:alarmUserHandle:remove')")
    @Log(title = "告警信息用户处理数据", businessType = BusinessType.DELETE)
    @DeleteMapping()
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iFlAlarmUserHandleService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    //    /**
    //     *获取流程定义信息
    //     * @return
    //     */
    //    @ApiImplicitParams({
    //        @ApiImplicitParam(name = "instanceId", value = "流程实例id", required = true),
    //    })
    //    @GetMapping(value = "/getDefinitions")
    //    public AjaxResult getDefinitionsByInstanceId(String instanceId){
    //        return AjaxResult.success(processDefinitionService.getDefinitionsByInstanceId(instanceId));
    //    }
}
