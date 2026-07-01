package com.park.activiti.controller;


import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.park.activiti.domain.dto.*;
import com.park.activiti.domain.util.SecurityUtil;
import com.park.activiti.service.*;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowFiveConstants;
import com.park.common.constant.FlowFourConstants;
import com.park.common.constant.FlowOneConstants;
import com.park.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.*;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

import static com.park.common.enums.eventCenter.FlowFiveTask.DX_DEPARTMENT_HEADER_DISPOSAL;

@Slf4j
@Validated
@Api(value = "测试activiti流程引擎接口", tags = { "测试activiti接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/actuator/testStartInstance")
public class TestController {

    @Autowired
    private AlarmModuleStartFlowService  alarmModuleStartFlowService;

    @Autowired
    private ReportModuleStartFlowService reportModuleStartFlowService;

    @Autowired
    private IFlReportInfoService iFlReportInfoService;

    @Autowired
    private IFlAlarmInfoService  iFlAlarmInfoService;

    @Autowired
    private StatService  statService;
//
//    @RequestMapping("startAlarmFlowOne")
//    @ResponseBody
//    public AjaxResult startAlarmFlowOne(){
//        AlarmModuleFlowParam alarmModuleFlowParam = new AlarmModuleFlowParam();
//        alarmModuleFlowParam.setAlarmContent("测试报警内容");
//        alarmModuleFlowParam.setDeviceId(1L);
//        alarmModuleFlowParam.setDeviceName("姚庄-宝群东路");
//        alarmModuleFlowParam.setSerialNumber("H621370");
//        alarmModuleFlowParam.setDeviceType(3L);
//        alarmModuleFlowParam.setDevicePlace("测试位置");
//        alarmModuleFlowParam.setSensor("化学需氧量");
//        alarmModuleFlowParam.setAlarmData("9.12");
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setLastReportTime(new Date());
//        alarmModuleFlowParam.setPointSerialNumber("H621369");
//        alarmModuleFlowParam.setPointName("姚庄-宝群东路");
//        alarmModuleFlowParam.setPointPlace("测试位置");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_ONE_ID);
//
//
//        alarmModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }
//
//    @RequestMapping("/startAlarmFlowTwo")
//    @ResponseBody
//    public AjaxResult startAlarmFlowTwo(){
//        AlarmModuleFlowParam alarmModuleFlowParam = new AlarmModuleFlowParam();
//        alarmModuleFlowParam.setAlarmContent("测试报警内容2");
//        alarmModuleFlowParam.setDeviceId(3L);
//        alarmModuleFlowParam.setDeviceName("姚庄-益群路");
//        alarmModuleFlowParam.setSerialNumber("H621369");
//        alarmModuleFlowParam.setDeviceType(3L);
//        alarmModuleFlowParam.setDevicePlace("测试位置2");
//        alarmModuleFlowParam.setSensor("电导率");
//        alarmModuleFlowParam.setAlarmData("1.12");
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setPointSerialNumber("H621369");
//        alarmModuleFlowParam.setPointName("姚庄-益群路");
//        alarmModuleFlowParam.setPointPlace("测试位置2");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_TWO_ID);
//
//        alarmModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }
//
//    @RequestMapping("/startAlarmFlowThree")
//    @ResponseBody
//    public AjaxResult startAlarmFlowThree(){
//        AlarmModuleFlowParam alarmModuleFlowParam = new AlarmModuleFlowParam();
//        alarmModuleFlowParam.setAlarmContent("测试报警内容3");
//        alarmModuleFlowParam.setDeviceId(2L);
//        alarmModuleFlowParam.setDeviceName("姚庄-宝群西路");
//        alarmModuleFlowParam.setSerialNumber("H621370");
//        alarmModuleFlowParam.setDeviceType(3L);
//        alarmModuleFlowParam.setDevicePlace("测试位置3");
//        alarmModuleFlowParam.setSensor("浊度");
//        alarmModuleFlowParam.setAlarmData("12.41");
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setPointSerialNumber("H621370");
//        alarmModuleFlowParam.setPointName("姚庄-宝群西路");
//        alarmModuleFlowParam.setPointPlace("测试位置3");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_THREE_ID);
//
//        alarmModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }


    /**
     * 流程4：启动测试接口
     * @return
     */
    @RequestMapping("/startAlarmFlowFour")
    @ResponseBody
    public AjaxResult startAlarmFlowFour(){
        AlarmModuleFlowParam alarmModuleFlowParam = new AlarmModuleFlowParam();
        alarmModuleFlowParam.setAlarmContent("测试报警内容4");
        alarmModuleFlowParam.setDeviceId(2L);
        alarmModuleFlowParam.setDeviceName("杭州-宝群西路");
        alarmModuleFlowParam.setSerialNumber("H621370");
        alarmModuleFlowParam.setDeviceType(3L);
        alarmModuleFlowParam.setDevicePlace("污水零直排流程预警测试");
        alarmModuleFlowParam.setSensor("PH");
        alarmModuleFlowParam.setAlarmData("12.41");
        alarmModuleFlowParam.setReportTime(new Date());
        alarmModuleFlowParam.setPointSerialNumber("H621370");
        alarmModuleFlowParam.setPointName("杭州-宝群西路");
        alarmModuleFlowParam.setPointPlace("测试位置4");
        alarmModuleFlowParam.setPointMark("其他");
        alarmModuleFlowParam.setPointType(0);
        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_Four_ID);
        alarmModuleStartFlowService.startFlow(alarmModuleFlowParam);

        return AjaxResult.success();
    }


//======================流程5测试==========================

    //部署流程5，通过接口直接部署流程
    @GetMapping("/arrangeStart5")
    @ApiOperation("部署流程5")
    public String arrangeStart5(){
        //1、创建ProcessEngine
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //2、得到RepositoryService实例
        RepositoryService repositoryService = processEngine.getRepositoryService();
        //3、使用RepositoryService进行部署
        Deployment deployment = repositoryService.createDeployment()
            .addClasspathResource("processes/flowFive.bpmn20.xml") // 添加bpmn资源
            //png资源命名是有规范的。Leave.myLeave.png|jpg|gif|svg  或者Leave.png|jpg|gif|svg
            .addClasspathResource("processImg/flowFive.png")  // 添加png资源
            .name("测试流程5")
            .deploy();
        //4、输出部署信息
        System.out.println("流程部署id：" + deployment.getId());
        System.out.println("流程部署名称：" + deployment.getName());
        return  "ok";
    }



    /**
     * 删除流程实例5
     */
    @ApiOperation("删除流程实例5")
    @GetMapping("/deleteTaskTest5")
    public AjaxResult deleteTaskTest5(){
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建 repositoryService
        RepositoryService repositoryService = processEngine.getRepositoryService();
        Long count1 = runtimeService.createProcessInstanceQuery().count();
        log.info("删除前流程实例数量：" + count1);
        //获取部署
        ProcessDefinition processDefinition= repositoryService.createProcessDefinitionQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .singleResult();
        //根据部署id删除已部署的流程
        repositoryService.deleteDeployment(processDefinition.getDeploymentId(), true);
        Long count2 = runtimeService.createProcessInstanceQuery().count();
        log.info("删除后流程实例数量：" + count2);
        Map<String, Long> map = new HashMap<>();
        map.put("before",count1);
        map.put("after",count2);
        return AjaxResult.success(map);
    }

    /**
     * 查询流程实例5
     */
    @ApiOperation("查询流程实例5")
    @GetMapping("/viewTaskTest5")
    public AjaxResult viewTaskTest5(){
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        // 获取RunTimeService
        RuntimeService runtimeService = processEngine.getRuntimeService();
        List<ProcessInstance> list = runtimeService
            .createProcessInstanceQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .list();
        for (ProcessInstance processInstance : list) {
            System.out.println("----------------------------");
            System.out.println("流程实例id："
                + processInstance.getProcessInstanceId());
            System.out.println("所属流程定义id："
                + processInstance.getProcessDefinitionId());
            System.out.println("是否执行完成：" + processInstance.isEnded());
            System.out.println("是否暂停：" + processInstance.isSuspended());
            System.out.println("当前活动标识：" + processInstance.getActivityId());
            System.out.println("业务关键字："+processInstance.getBusinessKey());
            System.out.println("-------------------------");
        }
        return AjaxResult.success();
    }

    //启动流程4，通过接口直接启动流程
    @GetMapping("/start5")
    @ApiOperation("启动流程5")
    public String testStart5Instance(){
        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowFiveKPOV flowFiveKPOV = new FlowFiveKPOV();
        //设置部门业务审核候选人
        flowFiveKPOV.setBusReviewers("17826738805,gwh_staff_1");
        flowFiveKPOV.setMessage("测试并行实例流程");
        flowFiveKPOV.setModuleType(1);
        flowFiveKPOV.setIsPass(false);
        flowFiveKPOV.setAllTasksRejected(false);
        variables.put(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE,flowFiveKPOV);
        //启动流程5
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_Five_ID,variables);
        //查看流程获取情况
        System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
        System.out.println("流程实例id：" + processInstance.getId());
        System.out.println("当前活动Id：" + processInstance.getActivityId());
        return  "ok";
    }


    /**
     * 业务审核人员审核事件-拾取任务-并处理该节点审核
     */
    @ApiOperation("执行流程5：节点1 审核")
    @GetMapping("/process5Task1")
    public AjaxResult process5Task1(){
        String parkUser = "gwh_staff_1";
        //任务4:节点1负责人
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskCandidateUser(parkUser)
            .singleResult();
        if(task != null){
            //拾取组流程第一个任务 (注：拾取任务后同组内其它成员，无法查看已拾取的任务)
            taskService.claim(task.getId(),parkUser);
            System.out.println("任务被："+parkUser+"拾取~");
            //通过流程id 拿到具体设置的流程内容
            Map<String, Object> variables = taskService.getVariables(task.getId());
            System.out.println(variables+"=================原variables===================");
            //对流程内容进行修改，使之接着走流程
            FlowFiveKPOV flowFive = (FlowFiveKPOV)variables.get("flow");
            flowFive.setIsPass(true);
            flowFive.setBusReviewer("gwh_staff_1");
            //重新设置流程内容
            Map<String, Object> newVariables = new HashMap<String, Object>();
            newVariables.put(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE,flowFive);
            taskService.setVariables(task.getId(),newVariables);
            System.out.println(task.getProcessDefinitionId()+"================");
            System.out.println(newVariables+"=================新variables===================");
            System.out.println(flowFive);
            //该流程节点负责人 完成该节点任务,参数：任务id
            taskService.complete(task.getId());
            System.out.println(parkUser+"===========完成当前任务============");
        }
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);
        return ajaxResult;
    }



    /**
     * 执行流程5：审核处理
     */
    @ApiOperation("执行流程5：节点2 派发")
    @GetMapping("/process5Task2")
    public AjaxResult process5Task2(){
        String busReviewer = "gwh_staff_1";
        //执行流程5：节点2
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskAssignee(busReviewer)
            .singleResult();
        System.out.println("审核负责人:"+task.getAssignee());
        if(task != null) {
            Map<String, Object> variables = taskService.getVariables(task.getId());
            Map<String, Object> newVariables = new HashMap<String, Object>();
            FlowFiveKPOV flowFive = (FlowFiveKPOV)variables.get("flow");
            List<String> list = Arrays.asList("17788566410","17788566411");
            flowFive.setManagerList(list);
            newVariables.put(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE,flowFive);
            //完成任务,参数：任务id
            taskService.setVariables(task.getId(),newVariables);
            taskService.complete(task.getId());
            System.out.println("任务执行成功");
        }else {
            System.out.println("无任务执行");
        }
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);
        return ajaxResult;
    }




    /**
     * 执行流程5：多部门负责人处置
     */
    @ApiOperation("执行流程5：节点3 多部门负责人处置 - 负责人10")
    @GetMapping("/process5Task3_10")
    public AjaxResult process5Task3_10(){
        //17788566410,17788566411
        String manager = "17788566410";
        //任务4:节点1负责人
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskAssignee(manager)
            .singleResult();
        if(task!=null){
            Map<String, Object> variables = taskService.getVariables(task.getId());
            Map<String, Object> newVariables = new HashMap<String, Object>();
            FlowFiveKPOV flowFive = (FlowFiveKPOV)variables.get("flow");
            //部门处置人分派
            flowFive.setDisposer("17826738805");
            newVariables.put(FlowFiveConstants.GLOBAL_PROCESS_VARIABLE,flowFive);
            //完成任务,参数：任务id
            taskService.setVariables(task.getId(),newVariables);
            taskService.complete(task.getId());
            System.out.println("任务执行成功");

        }else {
            System.out.println("无任务执行");
        }
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }



    /**
     * 执行流程5：多部门负责人处置
     */
    @ApiOperation("执行流程5：节点3 多部门负责人处置 - 负责人11")
    @GetMapping("/process5Task3_11")
    public AjaxResult process5Task3_11(){

        //17788566410,17788566411
        String manager = "17788566411";
        //任务4:节点1负责人
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskAssignee(manager)
            .singleResult();
        if(task!=null){
            taskService.complete(task.getId());
            System.out.println("任务执行成功");
        }else {
            System.out.println("无任务执行");
        }
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }

    /**
     * 执行流程5：节点4 业务审核人员审核事件
     */
    @ApiOperation("执行流程5：节点4 业务审核人员审核事件")
    @GetMapping("/process5Task4")
    public AjaxResult process5Task4(){
        String disposer = "17826738805";
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        TaskService taskService = processEngine.getTaskService();
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskAssignee(disposer)
            .singleResult();
        if(task!=null){
            taskService.complete(task.getId());
            System.out.println("任务执行成功");
        }else {
            System.out.println("无任务执行");
        }
        //该流程节点负责人 完成该节点任务,参数：任务id
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);
        return ajaxResult;
    }



    /**
     * 执行流程5：节点5 归档审核
     */
    @ApiOperation("执行流程5：节点5 归档审核")
    @GetMapping("/process5Task5")
    public AjaxResult process5Task5(){
        String parkUser = "gwh_staff_1";
        //任务4:节点1负责人
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Five_ID)
            .taskCandidateUser(parkUser)
            .singleResult();
        if(task!=null){
            //拾取任务后完成任务
            taskService.claim(task.getId(),parkUser);
            taskService.complete(task.getId());
            System.out.println("任务执行成功");
        }else {
            System.out.println("无任务执行");
        }
        //该流程节点负责人 完成该节点任务,参数：任务id
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }

    //======================流程5测试==========================


    //启动流程4，通过接口直接启动流程
    @GetMapping("/start4")
    @ApiOperation("启动流程4")
    public String testStart4Instance(){

        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowFourKPOV flowFourKPOV = new FlowFourKPOV();
        flowFourKPOV.setGwhStaff("gwh_staff_1");
        flowFourKPOV.setGwhManager("gwh_manager_1");
        flowFourKPOV.setTester("tester");
        flowFourKPOV.setIsPass(true);

        variables.put(FlowFourConstants.GLOBAL_PROCESS_VARIABLE,flowFourKPOV);
        //启动流程4
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_Four_ID,variables);

        //查看流程获取情况
        System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
        System.out.println("流程实例id：" + processInstance.getId());
        System.out.println("当前活动Id：" + processInstance.getActivityId());


        return  "ok";
    }

    /**
     * 园区管委会安排处置员工-处理该节点审核
     */
    @ApiOperation("执行流程4：节点1")
    @GetMapping("/processTask1")
    public AjaxResult processTask1(){

        //任务4:节点1负责人
        String assignee = "gwh_staff_1";
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
            .taskAssignee(assignee)
            .singleResult();


        //该流程节点负责人 完成该节点任务,参数：任务id
        taskService.complete(task.getId());
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }



    /**
     * 园区管委会安排处置管理员-处理节点
     */
    @ApiOperation("执行流程4：节点2")
    @GetMapping("/processTask2")
    public AjaxResult processTask2(){
        //任务4:节点2负责人
        String assignee = "gwh_manager_1";
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //创建repositoryService
        RepositoryService repositoryService = processEngine.getRepositoryService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
            .taskAssignee(assignee)
            .singleResult();
//        List<Task> list = taskService
//            .createTaskQuery()
//            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
//            .taskAssignee(assignee)
//            .list();
//        for (Task task:
//            list) {
//            System.out.println(task.getId());
//            System.out.println(task.getProcessDefinitionId());
//            //runtimeService.deleteProcessInstance(task.getProcessInstanceId(),"test");
//            //repositoryService.deleteDeployment(task.getProcessInstanceId(),true);
//        }

        //该流程节点负责人 完成该节点任务,参数：任务id
        taskService.complete(task.getId());
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }

    /**
     * 测试人员：王海林1 审核-处理节点
     */
    @ApiOperation("执行流程4：节点3-1")
    @GetMapping("/processTaskTest3")
    public AjaxResult processTaskTest3(){

        //任务4:节点2负责人
        String assignee = "tester";
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
            .taskAssignee(assignee)
            .singleResult();


        //该流程节点负责人 完成该节点任务,参数：任务id
        taskService.complete(task.getId());
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }

    /**
     * 测试人员：王海林1 审核-处理节点
     */
    @ApiOperation("执行流程4：节点3-2")
    @GetMapping("/processTaskTest4")
    public AjaxResult processTaskTest4(){

        //任务4:节点2负责人
        String assignee = "tester";
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建TaskService
        TaskService taskService = processEngine.getTaskService();
        //根据流程key 和 任务负责人 查询任务
        Task task = taskService
            .createTaskQuery()
            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
            .taskAssignee(assignee)
            .singleResult();



        //该流程节点负责人 完成该节点任务,参数：任务id
        taskService.complete(task.getId());
        JSONObject jsonObject = JSONUtil.parseObj(task);
        AjaxResult<Object> ajaxResult = new AjaxResult<>();
        ajaxResult.setData(jsonObject);

        return ajaxResult;
    }

    /**
     * 删除流程实例
     */
    @ApiOperation("删除流程实例")
    @GetMapping("/deleteTaskTest4")
    public AjaxResult deleteTaskTest4(){
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        //创建 repositoryService
        RepositoryService repositoryService = processEngine.getRepositoryService();
        Long count1 = runtimeService.createProcessInstanceQuery().count();
        log.info("删除前流程实例数量：" + count1);
        //获取部署
        ProcessDefinition processDefinition= repositoryService.createProcessDefinitionQuery()
        .processDefinitionKey(FlowConstants.FLOW_Four_ID)
        .singleResult();
        //根据部署id删除已部署的流程
        repositoryService.deleteDeployment(processDefinition.getDeploymentId(), true);
        Long count2 = runtimeService.createProcessInstanceQuery().count();
        log.info("删除后流程实例数量：" + count2);
        Map<String, Long> map = new HashMap<>();
        map.put("before",count1);
        map.put("after",count2);
        return AjaxResult.success(map);
    }

    /**
     * 查询流程实例
     */
    @ApiOperation("查询流程实例")
    @GetMapping("/viewTaskTest4")
    public AjaxResult viewTaskTest4(){
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        // 获取RunTimeService
        RuntimeService runtimeService = processEngine.getRuntimeService();
        List<ProcessInstance> list = runtimeService
            .createProcessInstanceQuery()
            .processDefinitionKey(FlowConstants.FLOW_Four_ID)
            .list();
        for (ProcessInstance processInstance : list) {
            System.out.println("----------------------------");
            System.out.println("流程实例id："
                + processInstance.getProcessInstanceId());
            System.out.println("所属流程定义id："
                + processInstance.getProcessDefinitionId());
            System.out.println("是否执行完成：" + processInstance.isEnded());
            System.out.println("是否暂停：" + processInstance.isSuspended());
            System.out.println("当前活动标识：" + processInstance.getActivityId());
            System.out.println("业务关键字："+processInstance.getBusinessKey());
        }

        return AjaxResult.success(list);
    }

//
//    @RequestMapping("/startReportFlowOne")
//    @ResponseBody
//    public AjaxResult startReportFlowOne(){
//        ReportModuleFlowParam alarmModuleFlowParam = new ReportModuleFlowParam();
//
//        alarmModuleFlowParam.setProblemPlace("测试位置1");
//        alarmModuleFlowParam.setProblemType(ProblemType.SUPERVISION_REPORT.getCode());
//        alarmModuleFlowParam.setProblemDescribe("这里有点问题1");
//        alarmModuleFlowParam.setImage("https://img0.baidu.com/it/u=319710131,1313463800&fm=253&fmt=auto&app=120&f=PNG?w=286&h=590");
//        alarmModuleFlowParam.setReportId(104L);
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setProblemSource(1);
//        alarmModuleFlowParam.setTableType(1);
//        alarmModuleFlowParam.setTableId(1L);
//        alarmModuleFlowParam.setPointSerialNumber("H621369");
//        alarmModuleFlowParam.setPointName("姚庄-宝群东路");
//        alarmModuleFlowParam.setPointPlace("测试位置");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_ONE_ID);
//
//        reportModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }
//
//    @RequestMapping("/startReportFlowTwo")
//    @ResponseBody
//    public AjaxResult startReportFlowTwo(){
//        ReportModuleFlowParam alarmModuleFlowParam = new ReportModuleFlowParam();
//
//        alarmModuleFlowParam.setProblemPlace("测试位置2");
//        alarmModuleFlowParam.setProblemType(ProblemType.ABNORMAL_INSPECTION.getCode());
//        alarmModuleFlowParam.setProblemDescribe("这里有点问题2");
//        alarmModuleFlowParam.setImage("https://img0.baidu.com/it/u=319710131,1313463800&fm=253&fmt=auto&app=120&f=PNG?w=286&h=590");
//        alarmModuleFlowParam.setReportId(105L);
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setProblemSource(2);
//        alarmModuleFlowParam.setTableType(2);
//        alarmModuleFlowParam.setTableId(2L);
//        alarmModuleFlowParam.setPointSerialNumber("H621369");
//        alarmModuleFlowParam.setPointName("姚庄-益群路");
//        alarmModuleFlowParam.setPointPlace("测试位置2");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_TWO_ID);
//
//        reportModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }
//
//
//    @RequestMapping("/startReportFlowThree")
//    @ResponseBody
//    public AjaxResult startReportFlowThree(){
//        ReportModuleFlowParam alarmModuleFlowParam = new ReportModuleFlowParam();
//
//        alarmModuleFlowParam.setProblemPlace("测试位置3");
//        alarmModuleFlowParam.setProblemType(ProblemType.SUPERVISION_REPORT.getCode());
//        alarmModuleFlowParam.setProblemDescribe("这里有点问题3");
//        alarmModuleFlowParam.setImage("https://img0.baidu.com/it/u=319710131,1313463800&fm=253&fmt=auto&app=120&f=PNG?w=286&h=590");
//        alarmModuleFlowParam.setReportId(106L);
//        alarmModuleFlowParam.setReportTime(new Date());
//        alarmModuleFlowParam.setProblemSource(3);
//        alarmModuleFlowParam.setTableType(3);
//        alarmModuleFlowParam.setTableId(3L);
//        alarmModuleFlowParam.setPointSerialNumber("H621370");
//        alarmModuleFlowParam.setPointName("姚庄-宝群西路");
//        alarmModuleFlowParam.setPointPlace("测试位置3");
//        alarmModuleFlowParam.setPointMark("其他");
//        alarmModuleFlowParam.setPointType(0);
//        alarmModuleFlowParam.setFlowId(FlowConstants.FLOW_THREE_ID);
//
//        reportModuleStartFlowService.startFlow(alarmModuleFlowParam);
//
//        return AjaxResult.success();
//    }
//
//
//    @RequestMapping("/statMonth")
//    @ResponseBody
//    public AjaxResult statMonth(String month) throws ParseException {
//
//        List<Object> list = new ArrayList<>();
//        Date parse = new SimpleDateFormat("yyyy-MM").parse(month);
//        ProblemStat problemStat = iFlReportInfoService.stat(parse);
//        AlarmStat alarmStat = iFlAlarmInfoService.stat(parse);
//        PersonWorkStat personWorkStat = statService.personWorkStat(parse);
//
//        list.add(problemStat);
//        list.add(alarmStat);
//        list.add(personWorkStat);
//
//        return AjaxResult.success(list);
//    }

    @Autowired
    private RuntimeService runtimeService;


    @Autowired
    private TaskExecuteService taskExecuteService;

    @Autowired
    private TaskService taskService;


    //启动实例测试
    @RequestMapping("/start")
    public String testStartInstance(){

        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowOneKPOV  flowOneKPOV = new FlowOneKPOV();
        flowOneKPOV.setParkUsers("admin,ry");
        variables.put(FlowOneConstants.GLOBAL_PROCESS_VARIABLE,flowOneKPOV);
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_ONE_ID,variables);

        System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
        System.out.println("流程实例id：" + processInstance.getId());
        System.out.println("当前活动Id：" + processInstance.getActivityId());
        System.out.println("当前流程节点名称：" + processInstance.getName());

        return  "ok";
    }

    @Autowired
    private SecurityUtil securityUtil;
//
//
//    /**
//     *
//     * 开始审核未通过实例
//     *
//     * 1. userName:ry;isPass:false
//     *
//     */
//    @RequestMapping("/processTask1")
//    public AjaxResult processTask1(@RequestParam Map<String,Object> map){
//
//
//        Object userName = map.get("userName");
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//                                         processDefinitionKey(FlowConstants.FLOW_ONE_ID).
//                                         taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_ONE_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//    /**
//     *
//     * 开始审核-企业审核通过
//     *
//     * 1. userName:admin;isPass:true
//     * 2. userName:ry;mecitp:test,test1;mendOutDate:2022-01-15 18:00:00
//     * 3. userName:test;companyExecutor:lisi
//     * 4. userName:lisi
//     * 5. userName:ry;againPass:true;
//     *
//     */
//    @RequestMapping("/processTask2")
//    public AjaxResult processTask2(@RequestParam Map<String,Object> map) throws ParseException {
//
//
//        Object userName = map.get("userName");
//        Object mendOutDate = map.get("mendOutDate");
//        //解析时间
//        if(mendOutDate!=null){
//            map.put("mendOutDate",new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(mendOutDate.toString()));
//        }
//
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//            processDefinitionKey(FlowConstants.FLOW_ONE_ID).
//            taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_ONE_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//    /**
//     *
//     * 开始审核-企业循环审核通过
//     *
//     * 1. userName:admin;isPass:true
//     *
//     * 2. userName:ry;mecitp:test,test1;mendOutDate:2022-01-15 22:00:00
//     * 3. userName:test1;companyExecutor:lisi
//     * 4. userName:lisi
//     * 5. userName:ry;againPass:false;
//     * 6. userName:admin;isSetMecitp:true;mecitp:test,test1;mendOutDate:2022-01-15 22:00:00;
//     *
//     * 6. userName:test;companyExecutor:wangwu
//     * 7. userName:wangwu
//     * 8. userName:admin;againPass:true;
//     */
//    @RequestMapping("/processTask3")
//    public AjaxResult processTask3(@RequestParam Map<String,Object> map) throws ParseException {
//
//
//        Object userName = map.get("userName");
//        Object mendOutDate = map.get("mendOutDate");
//        //解析时间
//        if(mendOutDate!=null){
//            map.put("mendOutDate",new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(mendOutDate.toString()));
//        }
//
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//            processDefinitionKey(FlowConstants.FLOW_ONE_ID).
//            taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        System.out.println(task);
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_ONE_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//    /**
//     *
//     * 测试子流程审核
//     *
//     * 1. userName:admin;isPass:true
//     * 2. userName:ry;depts:1,2,3
//     *
//     * 3. userName:wubing;deptCheckingPerson:zhaoliu
//     * 4. userName:yaoyao;deptCheckingPerson:nihao
//     * 5. userName:zhongjin;deptCheckingPerson:hongli
//     *
//     * 6.userName:zhaoliu
//     * 7.userName:nihao
//     * 8.userName:hongli
//     *
//     */
//    @RequestMapping("/processTask4")
//    public AjaxResult processTask4(@RequestParam Map<String,Object> map) throws ParseException {
//
//
//        Object userName = map.get("userName");
//
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//            processDefinitionKey(FlowConstants.FLOW_ONE_ID).
//            taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        System.out.println(task);
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_ONE_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//
//
//
//
//    //启动流程2实例测试
//    @RequestMapping("/start2")
//    public String testStart2Instance(){
//
//        // 定义流程变量
//        Map<String, Object> variables = new HashMap<String, Object>();
//        FlowTwoKPOV flowTwoKPOV = new FlowTwoKPOV();
//        flowTwoKPOV.setEodPrincipal("admin,ry");
//        flowTwoKPOV.setHbsPrincipal("test,test1");
//
//        variables.put(FlowTwoConstants.GLOBAL_PROCESS_VARIABLE,flowTwoKPOV);
//        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_TWO_ID,variables);
//
//
//        System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
//        System.out.println("流程实例id：" + processInstance.getId());
//        System.out.println("当前活动Id：" + processInstance.getActivityId());
//
//
//        return  "ok";
//    }
//
//
//    /**
//     *
//     * 测试流程2审核
//     *
//     * 1. userName:ry;eodExecutor:zhaoliu
//     * 2. userName:test;hbsExecutor:wangwu
//     * 3. userName:zhaoliu
//     * 4. userName:wangwu
//     * 3. userName:admin;eodIsPass:true
//     * 4. userName:test1;hbsIsPass:true
//     *
//     */
//    @RequestMapping("/processTask5")
//    public AjaxResult processTask5(@RequestParam Map<String,Object> map) throws ParseException {
//
//
//        Object userName = map.get("userName");
//
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//            processDefinitionKey(FlowConstants.FLOW_TWO_ID).
//            taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        System.out.println(task);
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_TWO_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//
//    //启动流程3实例测试
//    @RequestMapping("/start3")
//    public String testStart3Instance(){
//
//        // 定义流程变量
//        Map<String, Object> variables = new HashMap<String, Object>();
//        FlowThreeKPOV flowTwoKPOV = new FlowThreeKPOV();
//        flowTwoKPOV.setEodPrincipal("admin,ry");
//        flowTwoKPOV.setVcdPrincipal("test,test1");
//
//        variables.put(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE,flowTwoKPOV);
//        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_THREE_ID,variables);
//
//
//        System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
//        System.out.println("流程实例id：" + processInstance.getId());
//        System.out.println("当前活动Id：" + processInstance.getActivityId());
//
//
//        return  "ok";
//    }
//
//
//    /**
//     *
//     * 测试流程3审核
//     *
//     * 1. userName:ry;eodExecutor:zhaoliu
//     * 2. userName:test;vcdExecutor:wangwu
//     * 3. userName:zhaoliu
//     * 4. userName:wangwu
//     * 3. userName:admin;eodIsPass:true
//     * 4. userName:test1;vcdIsPass:true
//     *
//     */
//    @RequestMapping("/processTask6")
//    public AjaxResult processTask6(@RequestParam Map<String,Object> map) throws ParseException {
//
//
//        Object userName = map.get("userName");
//
//        securityUtil.logInAs(userName.toString());
//        TaskQuery taskQuery = taskService.createTaskQuery().
//            processDefinitionKey(FlowConstants.FLOW_THREE_ID).
//            taskCandidateUser(userName.toString());
//        //查询任务
//        Task task = taskQuery .singleResult();
//        System.out.println(task);
//        AjaxResult ajaxResult = taskExecuteService.executeTask(FlowConstants.FLOW_THREE_ID, task.getId(), map);
//
//        return ajaxResult;
//    }
//
//
//    @Autowired
//    private FlowCommonService  flowCommonService;

//    /**
//     * 测试发送短信
//     * @param map
//     * @return
//     */
//    @RequestMapping("/sendMessageToWSCompany")
//    public AjaxResult sendMessageToWSCompany(@RequestParam Map<String,String> map) {
//
//
//        flowCommonService.sendMessageToWSCompany(map.get("tel"),map.get("flowInstanceId"),map.get("flowId"));
//
//        return AjaxResult.success();
//    }
//
//    /**
//     * 测试发送短信
//     * @param map
//     * @return
//     */
//    @RequestMapping("/sendMessageToCompany")
//    public AjaxResult sendMessageToCompany(@RequestParam Map<String,String> map) {
//
//        flowCommonService.sendMessageToCompany(Integer.valueOf(map.get("moduleType")),map.get("tel"),map.get("flowInstanceId"),
//            map.get("flowId"),map.get("companyName"),new Date());
//
//        return AjaxResult.success();
//    }
//
//    /**
//     * 测试发送短信
//     * @param map
//     * @return
//     */
//    @RequestMapping("/sendMessageToDepart")
//    public AjaxResult sendMessageToDepart(@RequestParam Map<String,String> map) {
//
//        flowCommonService.sendMessageToDepart(Integer.valueOf(map.get("moduleType")),map.get("tel"),
//            map.get("flowInstanceId"),map.get("flowId"));
//
//        return AjaxResult.success();
//    }


}
