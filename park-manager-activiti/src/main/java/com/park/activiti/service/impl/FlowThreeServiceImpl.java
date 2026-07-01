package com.park.activiti.service.impl;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.FlowThreeKPOV;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.FlowThreeService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowThreeConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlowThreeRoleType;
import com.park.common.enums.eventCenter.FlowThreeTask;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.exception.user.UserException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysUserService;
import org.activiti.api.task.model.Task;
import org.activiti.engine.ActivitiTaskAlreadyClaimedException;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/16
 */
@Service
public class FlowThreeServiceImpl implements FlowThreeService {

    @Autowired
    private TaskService taskService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private FlowCommonService  flowCommonService;

    @Autowired
    private SysUserMapper  sysUserMapper;

    @Autowired
    private  formDataService formDataService;

    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    public List<String> startFlow(Integer moduleType,Object param){

        //查询村建站管理员用户
        List<SysUser> vcdUsers = iSysUserService.selectUserListByRole(SysRoleEnum.CJZ_MANAGER.getCode());
        //查询生态办管理员用户
        List<SysUser> eodUsers = iSysUserService.selectUserListByRole(SysRoleEnum.STB_MANAGER.getCode());

        String  vcdPrincipal="";
        String tel="";
        for (SysUser sysUser:vcdUsers) {
            vcdPrincipal+=(sysUser.getUserName()+",");
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(vcdPrincipal.equals("")){
            throw new UserException("村建站管理员角色用户不存在");
        }else{
            vcdPrincipal=vcdPrincipal.substring(0,vcdPrincipal.length()-1);
        }

        String eodPrincipal="";
        for (SysUser sysUser:eodUsers) {
            eodPrincipal+=(sysUser.getUserName()+",");
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(eodPrincipal.equals("")){
            throw new UserException("生态办管理员角色用户不存在");
        }else{
            eodPrincipal=eodPrincipal.substring(0,eodPrincipal.length()-1);
        }



        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowThreeKPOV flowThreeKPOV = new FlowThreeKPOV();
        flowThreeKPOV.setModuleType(moduleType);
        flowThreeKPOV.setVcdPrincipal(vcdPrincipal);
        flowThreeKPOV.setEodPrincipal(eodPrincipal);
        flowThreeKPOV.setParam(param);
        variables.put(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE,flowThreeKPOV);
        //启动流程
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_THREE_ID,variables);

        List<String> list = new ArrayList<>();
        list.add(processInstance.getId());
        list.add(FlowThreeTask.FTR_VCD_ALLOT_EXECUTOR.getId()+";"+vcdPrincipal);
        list.add(FlowThreeTask.FTR_EOD_ALLOT_EXECUTOR.getId()+";"+eodPrincipal);

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),tel,param);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),tel,processInstance.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
        }

        return list;

    }

//    /**
//     * 开启完流程，数据插入完之后执行补充数据方法
//     * @param moduleType            模块类型
//     * @param processInstance       流程id
//     */
//    public  void supplementaryData(Integer moduleType,String processInstance){
//
//        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(moduleType,FlowConstants.FLOW_THREE_ID,processInstance,
//            null,getTypes());
//    }


    private Long[] getTypes() {
        FlowThreeRoleType[] values = FlowThreeRoleType.values();
        Long[] types =new Long[values.length];
        for (int i=0;i<values.length;i++){
            types[i]=values[i].getCode().longValue();
        }

        return types;
    }

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    public AjaxResult completeTask(Task task, SubmitFlowVo param){

        FlowThreeTask flowThreeTask = FlowThreeTask.getById(task.getFormKey());
        if(flowThreeTask==null){
            return AjaxResult.error("不存的任务");
        }
        String username = SecurityUtils.getUsername();
        try {
            //拾取任务
            taskService.claim(task.getId(),username);
        }catch (ActivitiTaskAlreadyClaimedException e){
            e.printStackTrace();
            return AjaxResult.error("当前任务已处理，请刷新页面获取最新数据");
        }

        switch (flowThreeTask){
            case FTR_EOD_ALLOT_EXECUTOR:
                return FTR_EOD_ALLOT_EXECUTOR(task,param);
            case FTR_EOD_FEEDBACK:
                return FTR_EOD_FEEDBACK(task,param);
            case FTR_EOD_AUDIT:
                return FTR_EOD_AUDIT(task,param);
            case FTR_VCD_ALLOT_EXECUTOR:
                return  FTR_VCD_ALLOT_EXECUTOR(task,param);
            case FTR_VCD_FEEDBACK:
                return FTR_VCD_FEEDBACK(task,param);
            case FTR_VCD_AUDIT:
                return FTR_VCD_AUDIT(task,param);
            default:
                //不可能出现
                return AjaxResult.error("异常任务");
        }

    }




    /**
     * 生态办安排处置人员
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_EOD_ALLOT_EXECUTOR(Task task, SubmitFlowVo param) {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String eodExecutor=formDataDTO.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(eodExecutor);
        formDataDTO.setControlDefault(sysUser.getNickName());


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);
        flowThreeKPOV.setEodExecutor(eodExecutor);

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.EDO.getCode().longValue(),null,
            HandleState.ARRANGE,null,null,null,null,2L,2,new Date());

        //查询具有相同任务的数据
        Boolean isHasTask = flowCommonService.queryTask(flowThreeKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
        //选了自己或别的负责人
        if(isHasTask){
            //更新自己的相同角色的流程任务
            flowCommonService.updateAppointTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(),FlowThreeRoleType.EDO.getCode().longValue(),
                FlowThreeTask.FTR_EOD_ALLOT_EXECUTOR.getId(),sysUser.getUserId(),
                FlowConstants.FLOW_THREE_ID,FlowThreeTask.FTR_EOD_FEEDBACK.getId());
        }else{
            //设置角色类型
            sysUser.setDeptId(FlowThreeRoleType.EDO.getCode().longValue());
            //新增用户处理数据
            flowCommonService.addTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,new String[]{sysUser.getUserName()}
                ,FlowThreeTask.FTR_EOD_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ARRANGE,null,true,
                FlowThreeRoleType.EDO.getCode().longValue());
        }
        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
//            sysUser.getUserId(),getTypes());

        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_THREE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
        }


        return AjaxResult.success();
    }


    /**
     * 生态办处置结果反馈
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_EOD_FEEDBACK(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);

        String imgUrl = null;
        if(formData.size()>1){
            ActWorkflowFormDataDTO img = formData.get(1);
            img.setControlDefault(img.getControlValue());
            imgUrl = img.getControlValue();
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.EDO.getCode().longValue(),null,
            HandleState.SUBMIT,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);


        //更新指定角色用户任务
        flowCommonService.updateRoleTask(flowThreeKPOV.getModuleType(),task.getProcessInstanceId(),
            FlowConstants.FLOW_THREE_ID,SysRoleEnum.STB_MANAGER.getCode(),FlowThreeRoleType.EDO.getCode());


        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.STB_MANAGER.getCode());
        String tel="";
        for (SysUser sysUser:sysUsers) {
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                FlowConstants.FLOW_THREE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),tel,task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
        }

        return AjaxResult.success();
    }

    /**
     * 生态办负责人审核
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_EOD_AUDIT(Task task, SubmitFlowVo param) {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        Boolean eodIsPass=Boolean.valueOf(formDataDTO.getControlValue());
        formDataDTO.setControlDefault(eodIsPass?"审核通过":"审核不通过");

        if(formData.size()>1){
            ActWorkflowFormDataDTO auditOpinion = formData.get(1);
            auditOpinion.setControlDefault(auditOpinion.getControlValue());
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);
        flowThreeKPOV.setEodIsPass(eodIsPass);

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        if(eodIsPass){
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.EDO.getCode().longValue(),null,
                HandleState.FINISH,null,null,null,null,2L,null,null);
        }else{

            //更新流程信息全部相同数据
            flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.EDO.getCode().longValue(),null,
                HandleState.ARRANGE,null,null,null,null,2L,null,null);

            //更新指定节点任务
            Boolean isUpdate = flowCommonService.updateTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(), FlowThreeTask.FTR_EOD_FEEDBACK.getId(),
                FlowConstants.FLOW_THREE_ID, FlowThreeTask.FTR_EOD_FEEDBACK.getId());
            //选了自己
            if(!isUpdate){
                flowCommonService.updateTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(), FlowThreeTask.FTR_EOD_AUDIT.getId(),
                    FlowConstants.FLOW_THREE_ID, FlowThreeTask.FTR_EOD_FEEDBACK.getId());
            }

            SysUser sysUser = sysUserMapper.selectUserByUserName(flowThreeKPOV.getEodExecutor());
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                //发送短信通知
                flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                    FlowConstants.FLOW_THREE_ID);
//                //发送短信给管理部门
//                flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
            }

        }


        return AjaxResult.success();
    }

    /**
     * 村建站所安排处置人员
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_VCD_ALLOT_EXECUTOR(Task task, SubmitFlowVo param) {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String vcdExecutor=formDataDTO.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(vcdExecutor);
        formDataDTO.setControlDefault(sysUser.getNickName());


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);
        flowThreeKPOV.setVcdExecutor(vcdExecutor);

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.VCD.getCode().longValue(),null,
            HandleState.ARRANGE,null,null,null,null,2L,2,new Date());

        //查询具有相同任务的数据
        Boolean isHasTask = flowCommonService.queryTask(flowThreeKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
        //选了自己或别的负责人
        if(isHasTask){
            //更新自己的相同角色的流程任务
            flowCommonService.updateAppointTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(),FlowThreeRoleType.VCD.getCode().longValue(),
                FlowThreeTask.FTR_VCD_ALLOT_EXECUTOR.getId(),sysUser.getUserId(),
                FlowConstants.FLOW_THREE_ID,FlowThreeTask.FTR_VCD_FEEDBACK.getId());
        }else{
            //设置角色类型
            sysUser.setDeptId(FlowThreeRoleType.VCD.getCode().longValue());
            //新增用户处理数据
            flowCommonService.addTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,new String[]{sysUser.getUserName()}
                ,FlowThreeTask.FTR_VCD_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ARRANGE,null,true,
                FlowThreeRoleType.VCD.getCode().longValue());
        }
        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
//            sysUser.getUserId(),getTypes());


        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_THREE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
        }

        return AjaxResult.success();
    }


    /**
     * 村建站处置结果反馈
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_VCD_FEEDBACK(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);

        String imgUrl = null;
        if(formData.size()>1){
            ActWorkflowFormDataDTO img = formData.get(1);
            img.setControlDefault(img.getControlValue());
            imgUrl=img.getControlValue();
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);

        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.VCD.getCode().longValue(),null,
            HandleState.SUBMIT,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);


        //更新指定角色用户任务
        flowCommonService.updateRoleTask(flowThreeKPOV.getModuleType(),task.getProcessInstanceId(),
            FlowConstants.FLOW_THREE_ID,SysRoleEnum.CJZ_MANAGER.getCode(),FlowThreeRoleType.VCD.getCode());


        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.CJZ_MANAGER.getCode());
        String tel="";
        for (SysUser sysUser:sysUsers) {
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                FlowConstants.FLOW_THREE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),tel,task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
        }

        return AjaxResult.success();
    }


    /**
     * 村建站负责人审核
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FTR_VCD_AUDIT(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        Boolean vcdIsPass=Boolean.valueOf(formDataDTO.getControlValue());
        formDataDTO.setControlDefault(vcdIsPass?"审核通过":"审核不通过");

        if(formData.size()>1){
            ActWorkflowFormDataDTO auditOpinion = formData.get(1);
            auditOpinion.setControlDefault(auditOpinion.getControlValue());
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV) variables.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);
        flowThreeKPOV.setVcdIsPass(vcdIsPass);

        formDataService.saveFormData(formData,task,flowThreeKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowThreeKPOV.getModuleType(),FlowConstants.FLOW_THREE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        if(vcdIsPass){
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.VCD.getCode().longValue(),null,
                HandleState.FINISH,null,null,null,null,2L,null,null);
        }else{

            //更新流程信息全部相同数据
            flowCommonService.updateData(flowThreeKPOV.getModuleType(),task,FlowConstants.FLOW_THREE_ID,FlowThreeRoleType.VCD.getCode().longValue(),null,
                HandleState.ARRANGE,null,null,null,null,2L,null,null);

            //更新指定节点任务
            Boolean isUpdate = flowCommonService.updateTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(), FlowThreeTask.FTR_VCD_FEEDBACK.getId(),
                FlowConstants.FLOW_THREE_ID, FlowThreeTask.FTR_VCD_FEEDBACK.getId());
            //选了自己
            if(!isUpdate){
                flowCommonService.updateTask(flowThreeKPOV.getModuleType(), task.getProcessInstanceId(), FlowThreeTask.FTR_VCD_AUDIT.getId(),
                    FlowConstants.FLOW_THREE_ID, FlowThreeTask.FTR_VCD_FEEDBACK.getId());
            }

            SysUser sysUser = sysUserMapper.selectUserByUserName(flowThreeKPOV.getVcdExecutor());
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                //发送短信通知
                flowCommonService.sendMessageToUser(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                    FlowConstants.FLOW_THREE_ID);
//                //发送短信给管理部门
//                flowCommonService.sendMessageToDepart(flowThreeKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_THREE_ID);
            }

        }


        return AjaxResult.success();
    }

}
