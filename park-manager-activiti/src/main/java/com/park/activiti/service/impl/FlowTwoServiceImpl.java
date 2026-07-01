package com.park.activiti.service.impl;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.FlowTwoKPOV;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.FlowTwoService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowTwoConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlowTwoRoleType;
import com.park.common.enums.eventCenter.FlowTwoTask;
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
public class FlowTwoServiceImpl implements FlowTwoService {

    @Autowired
    private TaskService taskService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private SysUserMapper  sysUserMapper;

    @Autowired
    private  formDataService formDataService;

    @Autowired
    private  FlowCommonService  flowCommonService;


    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    public List<String> startFlow(Integer moduleType,Object param){

        //根据流程图获取，对应流程节点的用户
        //查询生态办管理员用户
        List<SysUser> stbUsers = iSysUserService.selectUserListByRole(SysRoleEnum.STB_MANAGER.getCode());
        //查询环保所管理员用户
        List<SysUser> hbsUsers = iSysUserService.selectUserListByRole(SysRoleEnum.HBS_MANAGER.getCode());

        //生态办委托人
        String  eodPrincipal="";
        //手机号
        String tel="";
        //遍历查询到的 生态办管理员用户组
        //将所有生态办管理员用户名，通过“,”分割，转为string
        //将所有生态办管理员手机号，通过“,”分割，转为string
        for (SysUser sysUser:stbUsers) {
            eodPrincipal+=(sysUser.getUserName()+",");
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        //委托人为null 则说明该节点负责人为null
        if(eodPrincipal.equals("")){
            throw new UserException("生态办管理员角色用户不存在");
        }else{
            //否则，将eodPrincipal字符串的最后一个逗号去掉
            eodPrincipal=eodPrincipal.substring(0,eodPrincipal.length()-1);
        }


        //环保所委托人
        String  hbsPrincipal="";
        for (SysUser sysUser:hbsUsers) {
            hbsPrincipal+=(sysUser.getUserName()+",");
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(hbsPrincipal.equals("")){
            throw new UserException("环保所管理员角色用户不存在");
        }else{
            hbsPrincipal=hbsPrincipal.substring(0,hbsPrincipal.length()-1);
        }

        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowTwoKPOV flowTwoKPOV = new FlowTwoKPOV();
        //模块类型 1:设备告警模块  2:问题上报模块
        flowTwoKPOV.setModuleType(moduleType);
        //生态办负责人
        flowTwoKPOV.setEodPrincipal(eodPrincipal);
        //环保所负责人
        flowTwoKPOV.setHbsPrincipal(hbsPrincipal);
        //全局流程变量key
        variables.put(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE,flowTwoKPOV);
        //通过工作流引擎，启动流程2
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_TWO_ID,variables);

        List<String> list = new ArrayList<>();
        list.add(processInstance.getId());
        list.add(FlowTwoTask.FT_EOD_ALLOT_EXECUTOR.getId()+";"+eodPrincipal);
        list.add(FlowTwoTask.FT_HBS_ALLOT_EXECUTOR.getId()+";"+hbsPrincipal);

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),tel,param);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),tel,processInstance.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
        }

        return list;


    }


//    /**
//     * 开启完流程，数据插入完之后执行补充数据方法
//     * @param moduleType            模块类型
//     * @param processInstance       流程id
//     */
//    public void supplementaryData(Integer moduleType,String processInstance){
//        Long[] types = getTypes();
//        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(moduleType,FlowConstants.FLOW_TWO_ID,processInstance,
//            null,types);
//    }

    private Long[] getTypes() {
        FlowTwoRoleType[] values = FlowTwoRoleType.values();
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

        FlowTwoTask flowTwoTask = FlowTwoTask.getById(task.getFormKey());
        if(flowTwoTask==null){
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

        switch (flowTwoTask){
            case FT_EOD_ALLOT_EXECUTOR:
                return FT_EOD_ALLOT_EXECUTOR(task,param);
            case FT_EOD_FEEDBACK:
                return FT_EOD_FEEDBACK(task,param);
            case FT_EOD_AUDIT:
                return FT_EOD_AUDIT(task,param);
            case FT_HBS_ALLOT_EXECUTOR:
                return  FT_HBS_ALLOT_EXECUTOR(task,param);
            case FT_HBS_FEEDBACK:
                return FT_HBS_FEEDBACK(task,param);
            case FO_HBS_AUDIT:
                return FO_HBS_AUDIT(task,param);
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
    private AjaxResult FT_EOD_ALLOT_EXECUTOR(Task task, SubmitFlowVo param) {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        //eod节点执行人
        String eodExecutor=formDataDTO.getSelectControlValue().get(0);
        //根据UserName查询到节点执行人的信息
        SysUser sysUser = sysUserMapper.selectUserByUserName(eodExecutor);
        //controlDefault（控制默认值）设置为该用户昵称
        formDataDTO.setControlDefault(sysUser.getNickName());


        //TaskService：对流程任务进行管理，例如任务提醒、任务完成和创建任务等。
        //根据任务id来获取任务（任务集是一个map）
        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);
        //获取任务值
        //设置当前节点负责人的名称
        flowTwoKPOV.setEodExecutor(eodExecutor);

        //存储表单？ 该表单的作用是？
        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        //完成任务（数据同步数据库）
        taskService.setVariables(task.getId(),variables);
        //该节点完成任务
        taskService.complete(task.getId());

        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.EDO.getCode().longValue(),null,
            HandleState.ARRANGE,null,null,null,null,2L,2,new Date());

        //查询具有相同任务的数据
        Boolean isHasTask = flowCommonService.queryTask(flowTwoKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
        //选了自己或别的负责人
        if(isHasTask){
            //更新自己的相同角色的流程任务
            flowCommonService.updateAppointTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(),FlowTwoRoleType.EDO.getCode().longValue(),
                FlowTwoTask.FT_EOD_ALLOT_EXECUTOR.getId(),sysUser.getUserId(),
                FlowConstants.FLOW_TWO_ID,FlowTwoTask.FT_EOD_FEEDBACK.getId());
        }else{
            //设置角色类型
            sysUser.setDeptId(FlowTwoRoleType.EDO.getCode().longValue());
            //新增用户处理数据
            flowCommonService.addTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,new String[]{sysUser.getUserName()}
                ,FlowTwoTask.FT_EOD_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ARRANGE,null,true,
                FlowTwoRoleType.EDO.getCode().longValue());
        }
        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
//            sysUser.getUserId(),getTypes());

        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_TWO_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
        }


        return AjaxResult.success();
    }


    /**
     * 生态办处置结果反馈
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FT_EOD_FEEDBACK(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);

        String imgUrl= null;
        if(formData.size()>1){
            ActWorkflowFormDataDTO img = formData.get(1);
            img.setControlDefault(img.getControlValue());
            imgUrl=img.getControlValue();
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);

        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.EDO.getCode().longValue(),null,
            HandleState.SUBMIT,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);


        //更新指定角色用户任务
        flowCommonService.updateRoleTask(flowTwoKPOV.getModuleType(),task.getProcessInstanceId(),
            FlowConstants.FLOW_TWO_ID,SysRoleEnum.STB_MANAGER.getCode(),FlowTwoRoleType.EDO.getCode());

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
            flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                FlowConstants.FLOW_TWO_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),tel,task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
        }

        return AjaxResult.success();
    }

    /**
     * 生态办负责人审核
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FT_EOD_AUDIT(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        Boolean eodIsPass=Boolean.valueOf(formDataDTO.getControlValue());
        formDataDTO.setControlDefault(eodIsPass?"审核通过":"审核不通过");

        if(formData.size()>1){
            ActWorkflowFormDataDTO auditOpinion = formData.get(1);
            auditOpinion.setControlDefault(auditOpinion.getControlValue());
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);
        flowTwoKPOV.setEodIsPass(eodIsPass);

        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        if(eodIsPass){
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.EDO.getCode().longValue(),null,
                HandleState.FINISH,null,null,null,null,2L,null,null);
        }else{

            //更新流程信息全部相同数据
            flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.EDO.getCode().longValue(),null,
                HandleState.ARRANGE,null,null,null,null,2L,null,null);

            //更新指定节点任务
            Boolean isUpdate = flowCommonService.updateTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(), FlowTwoTask.FT_EOD_FEEDBACK.getId(),
                FlowConstants.FLOW_TWO_ID, FlowTwoTask.FT_EOD_FEEDBACK.getId());
            //选了自己
            if(!isUpdate){
                flowCommonService.updateTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(), FlowTwoTask.FT_EOD_AUDIT.getId(),
                    FlowConstants.FLOW_TWO_ID, FlowTwoTask.FT_EOD_FEEDBACK.getId());
            }

            SysUser sysUser = sysUserMapper.selectUserByUserName(flowTwoKPOV.getEodExecutor());
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                //发送短信通知
                flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                    FlowConstants.FLOW_TWO_ID);
//                //发送短信给管理部门
//                flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
            }
        }




        return AjaxResult.success();
    }

    /**
     * 环保所安排处置人员
     * @param   task
     * @param   param
     * @return  AjaxResult
     */
    private AjaxResult FT_HBS_ALLOT_EXECUTOR(Task task, SubmitFlowVo param) {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String hbsExecutor=formDataDTO.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(hbsExecutor);
        formDataDTO.setControlDefault(sysUser.getNickName());


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);
        flowTwoKPOV.setHbsExecutor(hbsExecutor);

        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.HBS.getCode().longValue(),null,
            HandleState.ARRANGE,null,null,null,null,2L,2,new Date());

        //查询具有相同任务的数据
        Boolean isHasTask = flowCommonService.queryTask(flowTwoKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
        //选了自己或别的负责人
        if(isHasTask){
            //更新自己的相同角色的流程任务
            flowCommonService.updateAppointTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(),FlowTwoRoleType.HBS.getCode().longValue(),
                FlowTwoTask.FT_HBS_ALLOT_EXECUTOR.getId(),sysUser.getUserId(),
                FlowConstants.FLOW_TWO_ID,FlowTwoTask.FT_HBS_FEEDBACK.getId());
        }else{
            //设置角色类型
            //新增用户处理数据
            flowCommonService.addTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,new String[]{sysUser.getUserName()}
                ,FlowTwoTask.FT_HBS_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ARRANGE,null,true,
                FlowTwoRoleType.HBS.getCode().longValue());
        }
        //拷贝别的角色用户任务流程数据
//        flowCommonService.copyFlowTwoOrThreeTypeData(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
//            sysUser.getUserId(),getTypes());

        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_TWO_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
        }

        return AjaxResult.success();
    }


    /**
     * 环保所处置结果反馈
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FT_HBS_FEEDBACK(Task task, SubmitFlowVo param) {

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
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);

        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.HBS.getCode().longValue(),null,
            HandleState.SUBMIT,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);


        //更新指定角色用户任务
        flowCommonService.updateRoleTask(flowTwoKPOV.getModuleType(),task.getProcessInstanceId(),
            FlowConstants.FLOW_TWO_ID,SysRoleEnum.HBS_MANAGER.getCode(),FlowTwoRoleType.HBS.getCode());

        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.HBS_MANAGER.getCode());
        String tel="";
        for (SysUser sysUser:sysUsers) {
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                FlowConstants.FLOW_TWO_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),tel,task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
        }

        return AjaxResult.success();

    }


    /**
     * 环保所负责人审核
     * @param task
     * @param param
     * @return
     */
    private AjaxResult FO_HBS_AUDIT(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        Boolean hbsIsPass=Boolean.valueOf(formDataDTO.getControlValue());
        formDataDTO.setControlDefault(hbsIsPass?"审核通过":"审核不通过");

        if(formData.size()>1){
            ActWorkflowFormDataDTO auditOpinion = formData.get(1);
            auditOpinion.setControlDefault(auditOpinion.getControlValue());
        }

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);
        flowTwoKPOV.setHbsIsPass(hbsIsPass);

        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        if(hbsIsPass){
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.HBS.getCode().longValue(),null,
                HandleState.FINISH,null,null,null,null,2L,null,null);
        }else{

            //更新流程信息全部相同数据
            flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.HBS.getCode().longValue(),null,
                HandleState.ARRANGE,null,null,null,null,2L,null,null);

            //更新指定节点任务
            Boolean isUpdate = flowCommonService.updateTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(), FlowTwoTask.FT_HBS_FEEDBACK.getId(),
                FlowConstants.FLOW_TWO_ID, FlowTwoTask.FT_HBS_FEEDBACK.getId());
            //选了自己
            if(!isUpdate){
                flowCommonService.updateTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(), FlowTwoTask.FO_HBS_AUDIT.getId(),
                    FlowConstants.FLOW_TWO_ID, FlowTwoTask.FT_HBS_FEEDBACK.getId());
            }

            SysUser sysUser = sysUserMapper.selectUserByUserName(flowTwoKPOV.getHbsExecutor());
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                //发送短信通知
                flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                    FlowConstants.FLOW_TWO_ID);
//                //发送短信给管理部门
//                flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
            }

        }


        return AjaxResult.success();
    }

}
