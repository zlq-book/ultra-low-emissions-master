package com.park.activiti.service.impl;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.FlowFourKPOV;
import com.park.activiti.domain.dto.FlowTwoKPOV;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.FlowFourService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowTwoConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlowFourTask;
import com.park.common.enums.eventCenter.FlowTwoRoleType;
import com.park.common.enums.eventCenter.FlowTwoTask;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.exception.user.UserException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysUserService;
import org.activiti.api.task.model.Task;
import org.activiti.engine.ActivitiTaskAlreadyClaimedException;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.park.common.enums.eventCenter.FlowFourTask.*;
import static com.park.common.enums.eventCenter.FlowTwoTask.*;

/**
 * @Author: WangHaiLin
 * @Date: 2023/7/21
 */
@Service
public class FlowFourServiceImpl implements FlowFourService {

    //Activiti 对流程任务进行管理，例如任务提醒、任务完成和创建任务等。
    @Autowired
    private TaskService taskService;

    //Activiti 在流程运行时对流程实例进行管理与控制
    @Autowired
    private RuntimeService runtimeService;

    //管理人员service
    @Autowired
    private ISysUserService iSysUserService;


    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    @Override
    public ProcessInstance startFlow(Integer moduleType, Object param) {
        //根据流程图获取，对应流程节点的用户
        //获取园区管委会员工信息
        SysUser sysUser = iSysUserService.selectUserById(7L);
        //相关负责人姓名
        String  Principal=sysUser.getUserName();
        //相关负责人手机号
        String tel=sysUser.getPhonenumber();


        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowFourKPOV flowFourKPOV = new FlowFourKPOV();
        //模块类型 1:设备告警模块  2:问题上报模块
        flowFourKPOV.setModuleType(moduleType);
        //负责人
        flowFourKPOV.setGwhStaff(Principal);
        //全局流程变量key ---- key = flow
        /**
        注意：这里的key=flow
        作用是为了，让我们已经定义好的流程中，从flow中拿到数值
        ${flow.gwhManager}  该表达式从流程中取值
         */
        variables.put(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE,flowFourKPOV);
        //通过工作流引擎，启动流程4
        /**
         * 启动工作流程后 应该将
         */
        //ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_Four_ID,variables);

        //return processInstance;
        return null;
    }

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    @Override
    public AjaxResult completeTask(Task task, SubmitFlowVo param) {
        FlowFourTask flowFourTask = FlowFourTask.getById(task.getFormKey());
        if(flowFourTask==null){
            return AjaxResult.error("不存的任务");
        }
        //获取当前登录用户的用户名
        String username = SecurityUtils.getUsername();
        try {
            //拾取任务
            taskService.claim(task.getId(),username);
        }catch (ActivitiTaskAlreadyClaimedException e){
            e.printStackTrace();
            return AjaxResult.error("当前任务已处理，请刷新页面获取最新数据");
        }

        switch (flowFourTask){
            case TE_TEST_GWH_STAFF:
                return TE_TEST_GWH_STAFF(task,param);
            case TE_TEST_GWH_MANAGER:
                return TE_TEST_GWH_MANAGER(task,param);
            case TE_TEST_WHL1:
                return TE_TEST_WHL1(task,param);
            case TE_TEST_WHL2:
                return  TE_TEST_WHL2(task,param);
            default:
                //不可能出现
                return AjaxResult.error("异常任务");
        }
    }




    /**
     * 园区管委会安排处置员工
     * @param task
     * @param param
     * @return
     */
    private AjaxResult TE_TEST_GWH_STAFF(Task task, SubmitFlowVo param) {

//
//        List<ActWorkflowFormDataDTO> formData = param.getFormData();
//        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
//        //eod节点执行人
//        String eodExecutor=formDataDTO.getSelectControlValue().get(0);
//        //根据UserName查询到节点执行人的信息
//        SysUser sysUser = sysUserMapper.selectUserByUserName(eodExecutor);
//        //controlDefault（控制默认值）设置为该用户昵称
//        formDataDTO.setControlDefault(sysUser.getNickName());
//
//
//        //TaskService：对流程任务进行管理，例如任务提醒、任务完成和创建任务等。
//        //根据任务id来获取任务（任务集是一个map）
//        Map<String, Object> variables = taskService.getVariables(task.getId());
//        FlowTwoKPOV flowTwoKPOV = (FlowTwoKPOV) variables.get(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE);
//        //获取任务值
//        //设置当前节点负责人的名称
//        flowTwoKPOV.setEodExecutor(eodExecutor);
//
//        //存储表单？ 该表单的作用是？
//        formDataService.saveFormData(formData,task,flowTwoKPOV.getModuleType());//保存表单
//
//        //完成任务（数据同步数据库）
//        taskService.setVariables(task.getId(),variables);
//        //该节点完成任务
//        taskService.complete(task.getId());
//
//        //更新处置过任务
//        flowCommonService.updateHandledTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
//            SecurityUtils.getUserId(),task.getId());
//
//        //更新流程信息全部相同数据
//        flowCommonService.updateData(flowTwoKPOV.getModuleType(),task,FlowConstants.FLOW_TWO_ID,FlowTwoRoleType.EDO.getCode().longValue(),null,
//            HandleState.ARRANGE,null,null,null,null,2L,2,new Date());
//
//        //查询具有相同任务的数据
//        Boolean isHasTask = flowCommonService.queryTask(flowTwoKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
//        //选了自己或别的负责人
//        if(isHasTask){
//            //更新自己的相同角色的流程任务
//            flowCommonService.updateAppointTask(flowTwoKPOV.getModuleType(), task.getProcessInstanceId(),FlowTwoRoleType.EDO.getCode().longValue(),
//                FlowTwoTask.FT_EOD_ALLOT_EXECUTOR.getId(),sysUser.getUserId(),
//                FlowConstants.FLOW_TWO_ID,FlowTwoTask.FT_EOD_FEEDBACK.getId());
//        }else{
//            //设置角色类型
//            sysUser.setDeptId(FlowTwoRoleType.EDO.getCode().longValue());
//            //新增用户处理数据
//            flowCommonService.addTask(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,new String[]{sysUser.getUserName()}
//                ,FlowTwoTask.FT_EOD_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ARRANGE,null,true,
//                FlowTwoRoleType.EDO.getCode().longValue());
//        }
//        //拷贝别的角色用户任务流程数据
////        flowCommonService.copyFlowTwoOrThreeTypeData(flowTwoKPOV.getModuleType(),FlowConstants.FLOW_TWO_ID,task.getProcessInstanceId(),
////            sysUser.getUserId(),getTypes());
//
//        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
//            //发送短信通知
//            flowCommonService.sendMessageToUser(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
//                FlowConstants.FLOW_TWO_ID);
////            //发送短信给管理部门
////            flowCommonService.sendMessageToDepart(flowTwoKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_TWO_ID);
//        }
//
//
        return AjaxResult.success();
    }



    /**
     * 园区管委会安排处置管理员
     * @param task
     * @param param
     * @return
     */
    private AjaxResult TE_TEST_GWH_MANAGER(Task task, SubmitFlowVo param) {

        return AjaxResult.success();
    }

    /**
     * 测试人员：王海林1 测试
     * @param task
     * @param param
     * @return
     */
    private AjaxResult TE_TEST_WHL1(Task task, SubmitFlowVo param) {

        return AjaxResult.success();
    }


    /**
     * 测试人员：王海林2 测试
     * @param task
     * @param param
     * @return
     */
    private AjaxResult TE_TEST_WHL2(Task task, SubmitFlowVo param) {

        return AjaxResult.success();
    }
}
