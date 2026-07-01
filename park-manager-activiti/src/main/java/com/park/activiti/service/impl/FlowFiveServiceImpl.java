package com.park.activiti.service.impl;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.FlowFiveKPOV;
import com.park.activiti.domain.dto.FlowTwoKPOV;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowFiveConstants;
import com.park.common.constant.FlowTwoConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlowFiveTask;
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

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author: Wanghailin
 * @Date: 2023/12/1
 */
@Service
public class FlowFiveServiceImpl {

    @Autowired
    private TaskService taskService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService iSysUserService;

    @Resource
    private SysUserMapper sysUserMapper;

    @Autowired
    private  formDataService formDataService;

    @Autowired
    private  FlowCommonService  flowCommonService;


    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    public List<String> startFlow(Integer moduleType, Object param){

        //根据流程图获取，对应流程节点的用户
        //查询生态办管理员用户(例:业务审核人员)
        List<SysUser> stbUsers = iSysUserService.selectUserListByRole(SysRoleEnum.STB_MANAGER.getCode());
        //查询环保所管理员用户(例:部门负责人)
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
            throw new UserException("***角色用户不存在");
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
            throw new UserException("****角色用户不存在");
        }else{
            hbsPrincipal=hbsPrincipal.substring(0,hbsPrincipal.length()-1);
        }

        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowFiveKPOV flowFiveKPOV = new FlowFiveKPOV();
        //模块类型 1:设备告警模块  2:问题上报模块
        flowFiveKPOV.setModuleType(moduleType);
//        //生态办负责人
//        flowFiveKPOV.setParkUsers(eodPrincipal);
//        //环保所负责人
//        flowFiveKPOV.setManagers(hbsPrincipal);
        //全局流程变量key
        variables.put(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE,flowFiveKPOV);
        //通过工作流引擎，启动流程2
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_Five_ID,variables);

        List<String> list = new ArrayList<>();
//        list.add(processInstance.getId());
//        list.add(FlowTwoTask.FT_EOD_ALLOT_EXECUTOR.getId()+";"+eodPrincipal);
//        list.add(FlowTwoTask.FT_HBS_ALLOT_EXECUTOR.getId()+";"+hbsPrincipal);
//
//        if(!tel.equals("")){
//            tel=tel.substring(0,tel.length()-1);
//            //发送短信通知
//            flowCommonService.sendMessageToDepart(flowFiveKPOV.getModuleType(),tel,param);
////            //发送短信给管理部门
////            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),tel,processInstance.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
//        }

        return list;


    }


    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    public AjaxResult completeTask(Task task, SubmitFlowVo param){

        FlowFiveTask flowFiveTask = FlowFiveTask.getById(task.getFormKey());
        if(flowFiveTask==null){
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

        switch (flowFiveTask){
            case DX_BUS_REVIEWERS_REVIEW_START:
                return DX_BUS_REVIEWERS_REVIEW_START(task,param);
            case DX_BUS_REVIEWERS_DISTRIBUTION:
                return DX_BUS_REVIEWERS_DISTRIBUTION(task,param);
            case DX_DEPARTMENT_HEADER_DISPOSAL:
                return DX_DEPARTMENT_HEADER_DISPOSAL(task,param);
            case DX_BUS_REVIEWERS_REVIEW_END:
                return  DX_BUS_REVIEWERS_REVIEW_END(task,param);
            default:
                //不可能出现
                return AjaxResult.error("异常任务");
        }

    }




    /**
     * 业务审核人员审核事件
     * @param task
     * @param param
     * @return
     */
    private AjaxResult DX_BUS_REVIEWERS_REVIEW_START(Task task, SubmitFlowVo param) {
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
        FlowFiveKPOV flowFiveKPOV = (FlowFiveKPOV) variables.get(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE);
        //获取任务值
        //设置当前节点负责人的名称
//        flowFiveKPOV.setParkUsers(eodExecutor);
        //审核通过
        flowFiveKPOV.setIsPass(true);

        //存储表单？ 该表单的作用是？
        formDataService.saveFormData(formData,task,flowFiveKPOV.getModuleType());//保存表单

        //完成任务（数据同步数据库）
        taskService.setVariables(task.getId(),variables);
        //该节点完成任务
        taskService.complete(task.getId());
        return AjaxResult.success();
    }


    /**
     * 事件派发
     * @param task
     * @param param
     * @return
     */
    private AjaxResult DX_BUS_REVIEWERS_DISTRIBUTION(Task task, SubmitFlowVo param) {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);
        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowFiveKPOV flowFiveKPOV = (FlowFiveKPOV) variables.get(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE);
        List<String> list = Arrays.asList("17788566410","17788566411");
        //该list用来存放 设置的部门负责人id或名称，从而来动态生成实例
        variables.put("managerList", list);
        formDataService.saveFormData(formData,task,flowFiveKPOV.getModuleType());//保存表单
        taskService.complete(task.getId(),variables);

        return AjaxResult.success();
    }

    /**
     * 多部门负责人处置
     * @param task
     * @param param
     * @return
     */
    private AjaxResult DX_DEPARTMENT_HEADER_DISPOSAL(Task task, SubmitFlowVo param) {
        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);
        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowFiveKPOV flowFiveKPOV = (FlowFiveKPOV) variables.get(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE);
        formDataService.saveFormData(formData,task,flowFiveKPOV.getModuleType());//保存表单
        taskService.complete(task.getId(),variables);

        return AjaxResult.success();
    }

    /**
     * 业务审核人员审核事件
     * @param   task
     * @param   param
     * @return  AjaxResult
     */
    private AjaxResult DX_BUS_REVIEWERS_REVIEW_END(Task task, SubmitFlowVo param) {
        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);
        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowFiveKPOV flowFiveKPOV = (FlowFiveKPOV) variables.get(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE);
        formDataService.saveFormData(formData,task,flowFiveKPOV.getModuleType());//保存表单
        taskService.complete(task.getId(),variables);
        return AjaxResult.success();
    }

}
