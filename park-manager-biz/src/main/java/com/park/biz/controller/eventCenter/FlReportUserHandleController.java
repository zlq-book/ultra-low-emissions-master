package com.park.biz.controller.eventCenter;

import java.text.ParseException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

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

import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.bo.FlReportUserHandleBo;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.ActivitiHighLineDTO;
import com.park.activiti.domain.vo.FlReportUserHandleVo;
import com.park.activiti.domain.vo.ProcessHistoryVo;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.ActivitiHistoryService;
import com.park.activiti.service.IFlReportInfoService;
import com.park.activiti.service.IFlReportUserHandleService;
import com.park.activiti.service.TaskExecuteService;
import com.park.activiti.uitil.HandleStateUtil;
import com.park.common.annotation.Encrypt;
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
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.utils.poi.ExcelUtil;
import com.park.system.mapper.SysUserMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 问题上报用户处理数据Controller
 *
 * @author wneweijing
 * @date 2022-01-18
 */
@Validated
@Api(value = "问题上报用户处理数据控制器", tags = {"问题上报用户处理数据管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/eventCenter/problemReport")
public class FlReportUserHandleController extends BaseController {

    private final IFlReportUserHandleService iFlReportUserHandleService;

    private final IFlReportInfoService  iFlReportInfoService;

    private final TaskExecuteService taskExecuteService;

    private final ActivitiHistoryService activitiHistoryService;

    private final SysUserMapper sysUserMapper;

    /**
     * 查询问题上报用户处理数据列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询问题上报用户处理数据列表")
//    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @GetMapping("/list")
    public TableDataInfo<FlReportUserHandleVo> list(@Validated(QueryGroup.class) FlReportUserHandleBo bo, PageQuery pageQuery) {
        return iFlReportUserHandleService.queryPageList(bo, pageQuery);
    }


    /**
     * 上报数据列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询上报数据列表")
//    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @GetMapping("/reportList")
    public TableDataInfo<FlReportUserHandleVo> reportList(@Validated(QueryGroup.class) FlReportUserHandleBo bo, PageQuery pageQuery) {
        return iFlReportUserHandleService.reportList(bo, pageQuery);
    }


    /**
     * 处理任务
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("处理任务")
//    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @PostMapping("/executeTask")
    @RepeatSubmit(interval = 3000)
    public AjaxResult executeTask(@Validated(AddGroup.class) @RequestBody SubmitFlowVo submitFlowVo) throws ParseException {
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
        return taskExecuteService.updateDoingState(2,id);
    }

    /**
     * 获取表单数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取表单数据")
//    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "flowId", value = "流程id", required = true),
        @ApiImplicitParam(name = "taskId", value = "任务id", required = true)
    })
    @GetMapping("/formDataShow")
    public AjaxResult<List<ActWorkflowFormDataDTO>> formDataShow(String flowId, String taskId){
        return taskExecuteService.formDataShow(flowId, taskId);
    }


    /**
     * 导出问题上报用户处理数据列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出问题上报用户处理数据列表")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @Log(title = "问题上报用户处理数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated FlReportUserHandleBo bo, HttpServletResponse response) {
        List<FlReportUserHandleVo> list = iFlReportUserHandleService.queryList(bo);
        ExcelUtil.exportExcel(list, "问题上报用户处理数据", FlReportUserHandleVo.class, response);
    }

    /**
     * 获取问题上报用户处理数据详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取问题上报用户处理数据详细信息")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @GetMapping("/{id}")
    public AjaxResult<FlReportUserHandleVo> getInfo(@ApiParam("主键")
                                                    @NotNull(message = "主键不能为空")
                                                    @PathVariable("id") Long id) {

        FlReportUserHandleVo flReportUserHandleVo = iFlReportUserHandleService.queryById(id);
        if(flReportUserHandleVo.getIsProcessTask()==1){
            List<ActWorkflowFormDataDTO> data = taskExecuteService.formDataShow(flReportUserHandleVo.getFlowId(), flReportUserHandleVo.getTaskId()).getData();
            flReportUserHandleVo.setFormDatas(data);
        }
        flReportUserHandleVo.setProblemTypeStr(ProblemType.getByCode(flReportUserHandleVo.getProblemType().intValue()).getDesc());
        if(flReportUserHandleVo.getReportId()!=null){
            SysUser sysUser = sysUserMapper.selectById(flReportUserHandleVo.getReportId());
            flReportUserHandleVo.setReportName(sysUser.getNickName());
        }
        flReportUserHandleVo.setHandleStateStr(HandleStateUtil.converState(flReportUserHandleVo.getHandleState()));
        if(flReportUserHandleVo.getHandleId()!=null){
            SysUser sysUser = sysUserMapper.selectById(flReportUserHandleVo.getHandleId());
            flReportUserHandleVo.setHandleName(sysUser.getNickName());
        }

        FlReportInfo flReportInfo = iFlReportInfoService.getById(flReportUserHandleVo.getReportInfoId());

        flReportUserHandleVo.setPointLongitude(flReportInfo.getPointLongitude());
        flReportUserHandleVo.setPointLatitude(flReportInfo.getPointLatitude());
        flReportUserHandleVo.setPointLongitudeEnd(flReportInfo.getPointLongitudeEnd());
        flReportUserHandleVo.setPointLatitudeEnd(flReportInfo.getPointLatitudeEnd());


        return AjaxResult.success(flReportUserHandleVo);
    }

    /**
     * 新增问题上报用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增问题上报用户处理数据")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @Log(title = "问题上报用户处理数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody FlReportUserHandleBo bo) {
        return toAjax(iFlReportUserHandleService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改问题上报用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改问题上报用户处理数据")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @Log(title = "问题上报用户处理数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody FlReportUserHandleBo bo) {
        return toAjax(iFlReportUserHandleService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除问题上报用户处理数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除问题上报用户处理数据")
    @PreAuthorize("@ss.hasPermi('biz:eventCenter:problemReport')")
    @Log(title = "问题上报用户处理数据" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iFlReportUserHandleService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 获取流程实例高亮节点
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
     * @param instanceId   流程id
     * @return
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("流程历史")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "instanceId", value = "流程实例id", required = true),
    })
    @GetMapping(value = "/processHistory")
    public AjaxResult<List<ProcessHistoryVo>>  processHistory(String instanceId){
        return  taskExecuteService.processHistory(instanceId);
    }
}
