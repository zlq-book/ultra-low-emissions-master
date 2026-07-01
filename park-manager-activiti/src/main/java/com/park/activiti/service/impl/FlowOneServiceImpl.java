package com.park.activiti.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.*;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.FlowOneKPOV;
import com.park.activiti.domain.dto.SelectValue;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.mapper.MyCompanyMapper;
import com.park.activiti.mapper.MyPatrolStaffMapper;
import com.park.activiti.service.FlowOneService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowOneConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.enums.eventCenter.FlowOneTask;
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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/15
 */
@Service
public class FlowOneServiceImpl implements FlowOneService {


    @Autowired
    private TaskService taskService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService  iSysUserService;

    @Autowired
    private formDataService initFormDataService;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private MyPatrolStaffMapper  myPatrolStaffMapper;

    @Autowired
    private MyCompanyMapper  myCompanyMapper;

    @Autowired
    private  FlowCommonService  flowCommonService;

//    @Autowired
//    private ParkSysInfo  parkSysInfo;
//
//    @Autowired
//    private MessageService  messageService;
//
//    @Autowired
//    private MessagesConfig messagesConfig;

//    @Autowired
//    private FlAlarmUserHandleMapper  flAlarmUserHandleMapper;


    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    public List<String> startFlow(Integer moduleType, Object paramData){

        //查询园区管理员用户
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.GWH_MANAGER.getCode());
        String tel="";
        String parkUsers="";
        for (SysUser sysUser:sysUsers) {
            parkUsers+=sysUser.getUserName()+",";
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(parkUsers.equals("")){
            throw new UserException("园区管理员角色用户不存在");
        }else{
            parkUsers=parkUsers.substring(0,parkUsers.length()-1);
        }

        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
        }

        // 定义流程变量
        Map<String, Object> variables = new HashMap<String, Object>();
        FlowOneKPOV  flowOneKPOV = new FlowOneKPOV();
        flowOneKPOV.setModuleType(moduleType);
        flowOneKPOV.setParkUsers(parkUsers);
        variables.put(FlowOneConstants.GLOBAL_PROCESS_VARIABLE,flowOneKPOV);
        //启动流程
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(FlowConstants.FLOW_ONE_ID,variables);

        List<String> list = new ArrayList<>();
        list.add(processInstance.getId());
        list.add(FlowOneTask.FO_PARK_MAGE_AUDIT.getId()+";"+parkUsers);

        if(!tel.equals("")) {
            //发送短信给园区管委会
            flowCommonService.sendMessageToParkManager(moduleType,tel,paramData);
        }


        return list;
    }

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    public AjaxResult completeTask(Task task, SubmitFlowVo param) throws ParseException {

        FlowOneTask flowOneTask = FlowOneTask.getById(task.getFormKey());
        if(flowOneTask==null){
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


        switch (flowOneTask){
            case FO_PARK_MAGE_AUDIT:
                return FO_PARK_MAGE_AUDIT(task,param);
//            case FO_ASSIGN_FIRM_OR_DEPT_PRINCIPAL:
//                return FO_ASSIGN_FIRM_OR_DEPT_PRINCIPAL(task,param);
            case FO_FIRM_ASSIGN_EXECUTOR:
                return FO_FIRM_ASSIGN_EXECUTOR(task,param);
            case FO_MEND_FEEDBACK:
                return  FO_MEND_FEEDBACK(task,param);
            case FO_PARK_MAGE_AGAIN_AUDIT:
                return FO_PARK_MAGE_AGAIN_AUDIT(task,param);
            case FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL:
                return FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL(task,param);
            case FO_ASSIGN_EXECUTOR:
                return FO_ASSIGN_EXECUTOR(task,param);
            case FO_EXECUTE_FEEDBACK:
                return FO_EXECUTE_FEEDBACK(task,param);
            case FO_C_DEPT_EXECUTOR:
                return FO_C_DEPT_EXECUTOR(task,param);
            case FO_SCENE_RESULT_FEEDBACK:
                return FO_SCENE_RESULT_FEEDBACK(task,param);
            default:
                //不可能出现
                return AjaxResult.error("异常任务");
        }

    }





    /**
     * 园区管委会负责人审核
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_PARK_MAGE_AUDIT(Task task, SubmitFlowVo param) throws ParseException {

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO actWorkflowFormDataDTO = formData.get(0);
        if(actWorkflowFormDataDTO.getControlType().equals("radio")){

            Boolean isPass = Boolean.valueOf(actWorkflowFormDataDTO.getControlValue());
            actWorkflowFormDataDTO.setControlDefault("误报");


            Map<String, Object> variables = taskService.getVariables(task.getId());
            FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
            flowOneKPOV.setIsPass(isPass);
            taskService.setVariables(task.getId(),variables);
            taskService.complete(task.getId());

            initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

            //更新处置过任务
            flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
                SecurityUtils.getUserId(),task.getId());

            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,HandleState.MISS,
                "误报",new Date(),null,SecurityUtils.getUserId(),2L, null,null);

        }else{

            ActWorkflowFormDataDTO chooseMecitpOrdepts = formData.get(0);
            String chooseValue = chooseMecitpOrdepts.getSelectControlValue().get(0);

            ActWorkflowFormDataDTO mendOut=null;//整改超时日期
            ActWorkflowFormDataDTO mecitp=null;//企业负责人
            ActWorkflowFormDataDTO depts =null;//部门负责人

            MyCompany myCompany = null;
            //设置表单数据(非指派其它部门负责人)
            if(!chooseValue.equals("fafodp3")){
                chooseMecitpOrdepts.setControlDefault("指派企业");
                mecitp = formData.get(1);

                SysUser sysUser = sysUserMapper.selectUserByUserName(mecitp.getSelectControlValue().get(0));
                //查询所属企业
                MyPatrolStaff myPatrolStaff = myPatrolStaffMapper.selectOne(Wrappers.<MyPatrolStaff>query().lambda()
                    .eq(MyPatrolStaff::getSysUserId, sysUser.getUserId())
                    .eq(MyPatrolStaff::getDelFlag, DelFlagEnum.OK.getCode()));
                Long companyId = myPatrolStaff.getCompanyId();
                myCompany = myCompanyMapper.selectById(companyId);
                mecitp.setControlDefault(sysUser.getNickName()+"("+myCompany.getCompanyName()+")");



                mendOut = formData.get(2);
                mendOut.setControlDefault(mendOut.getControlValue());


            }else{
                chooseMecitpOrdepts.setControlDefault("指派其它部门负责人");
                depts = formData.get(1);

                List<SelectValue> selectControlList = depts.getSelectControlList();
                Map<String, SelectValue> collect = selectControlList.stream().collect(Collectors.toMap(SelectValue::getValue, a -> a, (k1, k2) -> k1));
                List<String> selectControlValue = depts.getSelectControlValue();
                String showValue="指派";
                for (String str:selectControlValue) {
                    SelectValue selectValue = collect.get(str);
                    String name = selectValue.getName();
                    showValue+=name+",";
                }
                showValue=showValue.substring(0,showValue.length()-1);
                depts.setControlDefault(showValue);

            }

            Map<String, Object> variables = taskService.getVariables(task.getId());
            FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);

            initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

            //更新处置过任务
            flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
                SecurityUtils.getUserId(),task.getId());

            //选择企业
            if(mecitp!=null){

                flowOneKPOV.setMecitp(mecitp.getSelectControlValue().get(0));
                Calendar instance = Calendar.getInstance();
                Date date=new SimpleDateFormat(mendOut.getDatePattern()).parse(mendOut.getControlValue());
                instance.setTime(date);
                instance.set(Calendar.HOUR_OF_DAY,23);
                instance.set(Calendar.MINUTE,59);
                instance.set(Calendar.SECOND,59);
                Date deadline=instance.getTime();
                //添加三分钟处理超时任务的容错时间
                instance.add(Calendar.MINUTE,3);

                String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(instance.getTime());
                flowOneKPOV.setMendOutDate(format);

                //完成任务
                taskService.setVariables(task.getId(),variables);
                taskService.complete(task.getId());
                //更新流程信息全部相同数据
                flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,deadline,
                    HandleState.ASSIGN,null,null,null,null,2L,FlAlarmInfoOrReportInfoState.WELL.getCode(),new Date());
                String[] split = mecitp.getSelectControlValue().get(0).split(",");
                //新增用户处理数据
                flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,split,
                    FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId(),task.getProcessInstanceId(),HandleState.ASSIGN,deadline,
                    false,null);

                SysUser sysUser = sysUserMapper.selectUserByUserName(split[0]);
                if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                    //发送短信通知
                    flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                        FlowConstants.FLOW_ONE_ID);
                }




            //选择部门负责人
            }else{

                List<String> selectControlValue = depts.getSelectControlValue();
                String deptCandidateUsers="";
                String tel="";
                for (String userName:selectControlValue) {
                    deptCandidateUsers+=(userName+",");
                    SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
                    if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                        tel+=sysUser.getPhonenumber()+",";
                    }
                }
                deptCandidateUsers=deptCandidateUsers.substring(0,deptCandidateUsers.length()-1);
                String[] deptArr = deptCandidateUsers.split(",");
                //指派的部门负责人
                flowOneKPOV.setDepts(deptCandidateUsers);
                flowOneKPOV.setDeptCollection(Arrays.asList(deptArr));

                //完成任务
                taskService.setVariables(task.getId(),variables);
                taskService.complete(task.getId());

                //更新流程信息全部相同数据
                flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
                    HandleState.ASSIGN,null,null,null,null,2L,FlAlarmInfoOrReportInfoState.WELL.getCode(),new Date());
                //新增用户处理数据
                flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,deptArr,
                    FlowOneTask.FO_C_DEPT_EXECUTOR.getId(),task.getProcessInstanceId(),HandleState.ASSIGN,
                    null,true,null);

                //拷贝新增子流程数据
//                flowCommonService.copyFlowOneDeptData(flowOneKPOV.getModuleType(),task.getProcessInstanceId(),null,deptArr);

                if(!tel.equals("")){
                    tel=tel.substring(0,tel.length()-1);
                    //发送短信通知
                    flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                        FlowConstants.FLOW_ONE_ID);
                }
            }


        }





        return AjaxResult.success();
    }


//    /**
//     * 指派企业或其它部门负责人
//     * @param task
//     * @param param
//     * @return
//     */
//    public AjaxResult FO_ASSIGN_FIRM_OR_DEPT_PRINCIPAL(Task task, SubmitFlowVo param) throws ParseException {
//
//
//        List<ActWorkflowFormDataDTO> formData = param.getFormData();
//        ActWorkflowFormDataDTO chooseMecitpOrdepts = formData.get(0);
//        String chooseValue = chooseMecitpOrdepts.getSelectControlValue().get(0);
//
//        ActWorkflowFormDataDTO mendOut=null;//整改超时日期
//        ActWorkflowFormDataDTO mecitp=null;//企业负责人
//        ActWorkflowFormDataDTO depts =null;//部门负责人
//
//        //设置表单数据
//        if(chooseValue.equals("fafodp2,fafodp4")){
//            chooseMecitpOrdepts.setControlDefault("指派企业");
//            mecitp = formData.get(1);
//
//            SysUser sysUser = sysUserMapper.selectUserByUserName(mecitp.getSelectControlValue().get(0));
//            mecitp.setControlDefault(sysUser.getNickName());
//
//            mendOut = formData.get(2);
//            mendOut.setControlDefault(mendOut.getControlValue());
//
//
//        }else{
//            chooseMecitpOrdepts.setControlDefault("指派其它部门负责人");
//            depts = formData.get(1);
//
//            List<SelectValue> selectControlList = depts.getSelectControlList();
//            Map<String, SelectValue> collect = selectControlList.stream().collect(Collectors.toMap(SelectValue::getValue, a -> a, (k1, k2) -> k1));
//            List<String> selectControlValue = depts.getSelectControlValue();
//            String showValue="指派";
//            for (String str:selectControlValue) {
//                SelectValue selectValue = collect.get(str);
//                String name = selectValue.getName();
//                showValue+=name+",";
//            }
//            showValue=showValue.substring(0,showValue.length()-1);
//            depts.setControlDefault(showValue);
//
//        }
//        initFormDataService.saveFormData(formData,task.getFormKey(),
//            task.getProcessInstanceId(),task.getName(),null);//保存表单
//
//
//        Map<String, Object> variables = taskService.getVariables(task.getId());
//        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
//
//        //更新处置过任务
//        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
//            SecurityUtils.getUserId(),task.getId());
//
//        //选择企业
//        if(mecitp!=null){
//
//            flowOneKPOV.setMecitp(mecitp.getSelectControlValue().get(0));
//            Calendar instance = Calendar.getInstance();
//            instance.setTime(new SimpleDateFormat(mendOut.getDatePattern()).parse(mendOut.getControlValue()) );
//            instance.set(Calendar.HOUR_OF_DAY,23);
//            instance.set(Calendar.MINUTE,59);
//            instance.set(Calendar.SECOND,59);
//
//            String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(instance.getTime());
//            flowOneKPOV.setMendOutDate(format);
//
//            //完成任务
//            taskService.setVariables(task.getId(),variables);
//            taskService.complete(task.getId());
//            //更新流程信息全部相同数据
//            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,
//                HandleState.ASSIGN,null,null,null,2L,2,null);
//            String[] split = mecitp.getSelectControlValue().get(0).split(",");
//            //新增用户处理数据
//            flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,split,
//                FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId(),task.getProcessInstanceId(),HandleState.ASSIGN,
//                false,null);
//
//
//
//        //选择部门负责人
//        }else{
//
//            List<String> selectControlValue = depts.getSelectControlValue();
//            String deptCandidateUsers="";
//            for (String userName:selectControlValue) {
//                deptCandidateUsers+=(userName+",");
//            }
//            deptCandidateUsers=deptCandidateUsers.substring(0,deptCandidateUsers.length()-1);
//            String[] deptArr = deptCandidateUsers.split(",");
//            //指派的部门负责人
//            flowOneKPOV.setDepts(deptCandidateUsers);
//            flowOneKPOV.setDeptCollection(Arrays.asList(deptArr));
//
//            //完成任务
//            taskService.setVariables(task.getId(),variables);
//            taskService.complete(task.getId());
//
//            //更新流程信息全部相同数据
//            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,
//                HandleState.ASSIGN,null,null,null,2L,2,null);
//            //新增用户处理数据
//            flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,deptArr,
//                FlowOneTask.FO_C_DEPT_EXECUTOR.getId(),task.getProcessInstanceId(),HandleState.ASSIGN,
//                true,null);
//
//            //拷贝新增子流程数据
//            flowCommonService.copyFlowOneDeptData(flowOneKPOV.getModuleType(),task.getProcessInstanceId(),null,deptArr);
//
//        }
//
//
//        return AjaxResult.success();
//    }


    /**
     * 企业分配执行人
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_FIRM_ASSIGN_EXECUTOR(Task task, SubmitFlowVo param){

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        String mendOutDate = flowOneKPOV.getMendOutDate();

        long outTime=0;
        if(StringUtils.isNotBlank(mendOutDate)){

            try {
                Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(mendOutDate);
                //减三分钟
                outTime = parse.getTime() - (1000 * 60 * 3);
                //超时时间小于当前时间
                if(outTime<= System.currentTimeMillis()){
                    return AjaxResult.error("当前任务已超时，不允许提交",null);
                }

            }catch (Exception e){
                e.printStackTrace();
                return AjaxResult.error("数据异常，请刷新页面提交",null);
            }


        }


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String userName = formDataDTO.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
        formDataDTO.setControlDefault(sysUser.getNickName());

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单




        flowOneKPOV.setCompanyExecutor(userName);

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());

        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //查询对应企业
        MyPatrolStaff myPatrolStaff = myPatrolStaffMapper.selectOne(Wrappers.<MyPatrolStaff>query().lambda()
            .eq(MyPatrolStaff::getSysUserId, sysUser.getUserId())
            .eq(MyPatrolStaff::getDelFlag, DelFlagEnum.OK.getCode()));
        MyCompany myCompany = myCompanyMapper.selectById(myPatrolStaff.getCompanyId());


        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
            HandleState.ALLOT,null,null,null,null,2L,null,null);
        //选了自己
        if(myCompany.getManageUserId().equals(sysUser.getUserId())){
            //更新自己任务
            flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(),null,
                FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId(),sysUser.getUserId(),
                FlowConstants.FLOW_ONE_ID,FlowOneTask.FO_MEND_FEEDBACK.getId());
            //选了别人
        }else{

            SysUser chooseUser = sysUserMapper.selectUserByUserName(userName);
            //查询是否有数据
            Boolean isHasTask = flowCommonService.queryTask(flowOneKPOV.getModuleType(), chooseUser.getUserId(), task.getProcessInstanceId());

            if(!isHasTask){
                //新增用户处理数据
                flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,new String[]{userName}
                    ,FlowOneTask.FO_MEND_FEEDBACK.getId(),task.getProcessInstanceId(),HandleState.ALLOT,
                    new Date(outTime),false,null);
            }else{
                //更新用户任务
                flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(),null,
                    FlowOneTask.FO_MEND_FEEDBACK.getId(), chooseUser.getUserId(),FlowConstants.FLOW_ONE_ID,FlowOneTask.FO_MEND_FEEDBACK.getId());
            }

        }

        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_ONE_ID);
//            //发送短信给企业
//            flowCommonService.sendMessageToCompany(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
//                FlowConstants.FLOW_ONE_ID,myCompany.getCompanyName(),new Date(outTime));
        }


        return AjaxResult.success();
    }


    /**
     * 企业整改情况反馈
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_MEND_FEEDBACK(Task task, SubmitFlowVo param){

        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        String mendOutDate = flowOneKPOV.getMendOutDate();

        if(StringUtils.isNotBlank(mendOutDate)){

            try {
                Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(mendOutDate);
                //减三分钟
                long outTime = parse.getTime() - (1000 * 60 * 3);
                //超时时间小于当前时间
                if(outTime<= System.currentTimeMillis()){
                    return AjaxResult.error("当前任务已超时，不允许提交",null);
                }

            }catch (Exception e){
                e.printStackTrace();
            }


        }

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
        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单


        //完成任务
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());
        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
            HandleState.SUBMIT,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);

        //更新指定节点任务
        Boolean isUpdate = flowCommonService.updateTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(), FlowOneTask.FO_PARK_MAGE_AUDIT.getId(),
            FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_PARK_MAGE_AGAIN_AUDIT.getId());

        //未更新
        if(!isUpdate){
            flowCommonService.updateTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(), FlowOneTask.FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL.getId(),
                FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_PARK_MAGE_AGAIN_AUDIT.getId());
        }

        //查询园区管理员用户
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.GWH_MANAGER.getCode());
        String tel="";
        for (SysUser sysUser:sysUsers) {
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知
            flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                FlowConstants.FLOW_ONE_ID);
        }


        return AjaxResult.success();
    }


    /**
     * 园区管委会负责人再审核
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_PARK_MAGE_AGAIN_AUDIT(Task task, SubmitFlowVo param){

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        Boolean againPass=Boolean.valueOf(formDataDTO.getControlValue());
        formDataDTO.setControlDefault(againPass?"审核通过":"审核不通过");

        if(formData.size()>1){
            ActWorkflowFormDataDTO auditOpinion = formData.get(1);
            auditOpinion.setControlDefault(auditOpinion.getControlValue());
        }


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        flowOneKPOV.setAgainPass(againPass);

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        if(againPass){
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
                HandleState.FINISH,null,null,null,null,2L,null,null);
        }else{
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
                HandleState.SUBMIT,null,null,null,null,1L,null,null);
            //更新指定节点任务
            flowCommonService.updateTask(flowOneKPOV.getModuleType(),task.getProcessInstanceId(),FlowOneTask.FO_PARK_MAGE_AGAIN_AUDIT.getId(),
                FlowConstants.FLOW_ONE_ID,FlowOneTask.FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL.getId());
        }


        return AjaxResult.success();
    }


    /**
     * 指派企业或通知环保所负责人
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL(Task task, SubmitFlowVo param) throws ParseException {


        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO choose = formData.get(0);

        ActWorkflowFormDataDTO mendOut=null;//整个超时日期
        ActWorkflowFormDataDTO mecitp=null;//企业负责人
        SysUser sysUser = null;//指派的企业用户
        Boolean isSetMecitp = null;//是否指派企业
        List<SysUser> hbsUsers = null;//环保所负责人
        String hbsValue=null;

        MyCompany myCompany = null;
        String tel="";
        //非指派环保所负责人
        if(!choose.getSelectControlValue().get(0).equals("none")){
            choose.setControlDefault("指派企业");
            isSetMecitp=true;
            mecitp = formData.get(1);

            sysUser = sysUserMapper.selectUserByUserName(mecitp.getSelectControlValue().get(0));
            //查询所属企业
            MyPatrolStaff myPatrolStaff = myPatrolStaffMapper.selectOne(Wrappers.<MyPatrolStaff>query().lambda()
                .eq(MyPatrolStaff::getSysUserId, sysUser.getUserId())
                .eq(MyPatrolStaff::getDelFlag, DelFlagEnum.OK.getCode()));
            Long companyId = myPatrolStaff.getCompanyId();
            myCompany = myCompanyMapper.selectById(companyId);
            mecitp.setControlDefault(sysUser.getNickName()+"("+myCompany.getCompanyName()+")");

            mendOut = formData.get(2);
            mendOut.setControlDefault(mendOut.getControlValue());


        }else{
            isSetMecitp=false;
            choose.setControlDefault("通知环保所负责人");
            //查询环保所负责人
            hbsUsers = iSysUserService.selectUserListByRole(SysRoleEnum.HBS_MANAGER.getCode());

            String showValue="";
            String value="";
            for (SysUser user:hbsUsers) {

                showValue+=(user.getNickName()+",");
                value+=(user.getUserName()+",");
                if(StringUtils.isNotBlank(user.getPhonenumber())){
                    tel+=user.getPhonenumber()+",";
                }

            }
            showValue=showValue.substring(0,showValue.length()-1);
            value=value.substring(0,value.length()-1);
            hbsValue=value;

            ActWorkflowFormDataDTO  formDataDTO = new ActWorkflowFormDataDTO();
            formDataDTO.setControlLabel("环保所负责人");
            formDataDTO.setControlType("input");
            formDataDTO.setControlId("SYSTEM_CREATE");
            formDataDTO.setControlValue(value);
            formDataDTO.setControlDefault(showValue);
            formData.add(formDataDTO);//添加进去

        }


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        flowOneKPOV.setIsSetMecitp(isSetMecitp);


        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());
        //选择企业
        if(isSetMecitp){

            flowOneKPOV.setMecitp(mecitp.getSelectControlValue().get(0));
            Calendar instance = Calendar.getInstance();
            Date deadline=new SimpleDateFormat(mendOut.getDatePattern()).parse(mendOut.getControlValue());
            instance.setTime(deadline);
            instance.set(Calendar.HOUR_OF_DAY,23);
            instance.set(Calendar.MINUTE,59);
            instance.set(Calendar.SECOND,59);
            //添加三分钟处理超时任务的容错时间
            instance.add(Calendar.MINUTE,3);

            String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(instance.getTime());
            flowOneKPOV.setMendOutDate(format);

            //完成任务
            taskService.setVariables(task.getId(),variables);
            taskService.complete(task.getId());
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,deadline,
                HandleState.ASSIGN,null,null,null,null,2L,null,null);


            Long userId = sysUser.getUserId();
            //查询是否有数据
            Boolean isHasTask = flowCommonService.queryTask(flowOneKPOV.getModuleType(), userId, task.getProcessInstanceId());
            if(isHasTask){

                //更新用户任务
                Boolean isUpdate = flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(),null,
                    FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId(),userId, FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId());
                //未更新则换任务节点
                if(!isUpdate){
                    flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(), null,
                        FlowOneTask.FO_MEND_FEEDBACK.getId(), userId, FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId());
                }

            }else{
                //新增用户任务
                flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,
                    new String[]{sysUser.getUserName()},FlowOneTask.FO_FIRM_ASSIGN_EXECUTOR.getId(),
                    task.getProcessInstanceId(),HandleState.ASSIGN,deadline,false,null);
            }

            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                //发送短信通知
                flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                    FlowConstants.FLOW_ONE_ID);
//                //发送短信给企业
//                flowCommonService.sendMessageToCompany(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
//                    FlowConstants.FLOW_ONE_ID,myCompany.getCompanyName(),deadline);
            }

        }else{

            String mendOutDate = flowOneKPOV.getMendOutDate();
            long outTime=0;
            if(StringUtils.isNotBlank(mendOutDate)){
                try {
                    Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(mendOutDate);
                    //减三分钟
                    outTime = parse.getTime() - (1000 * 60 * 3);
                }catch (Exception e){
                    e.printStackTrace();
                    return AjaxResult.error("数据异常，请刷新页面提交",null);
                }
            }

            flowOneKPOV.setHbsPrincipal(hbsValue);
            //完成任务
            taskService.setVariables(task.getId(),variables);
            taskService.complete(task.getId());
            //更新流程信息全部相同数据
            flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
                HandleState.INFORM,null,null,null,null,2L,null,null);


            String[] split = hbsValue.split(",");
            //新增用户任务
            flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,split,
                FlowOneTask.FO_ASSIGN_EXECUTOR.getId(),task.getProcessInstanceId(),HandleState.INFORM,outTime==0?null:new Date(outTime),
                false,null);

            if(!tel.equals("")){
                tel=tel.substring(0,tel.length()-1);
                //发送短信通知
                flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),tel,task.getProcessInstanceId(),
                    FlowConstants.FLOW_ONE_ID);
//                //发送短信给管理部门
//                flowCommonService.sendMessageToDepart(flowOneKPOV.getModuleType(),tel,task.getProcessInstanceId(), FlowConstants.FLOW_ONE_ID);
            }
        }

        return AjaxResult.success();
    }


    /**
     * 环保所负责人分配执行人
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_ASSIGN_EXECUTOR(Task task, SubmitFlowVo param){

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO choose = formData.get(0);
        String hbsExecutor = choose.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(hbsExecutor);
        choose.setControlDefault(sysUser.getNickName());


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        flowOneKPOV.setHbsExecutor(hbsExecutor);

        String mendOutDate = flowOneKPOV.getMendOutDate();
        long outTime=0;
        if(StringUtils.isNotBlank(mendOutDate)){
            try {
                Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(mendOutDate);
                //减三分钟
                outTime = parse.getTime() - (1000 * 60 * 3);
            }catch (Exception e){
                e.printStackTrace();
                return AjaxResult.error("数据异常，请刷新页面提交",null);
            }
        }

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        //完成任务
        taskService.setVariables(task.getId(),variables);
        taskService.complete(task.getId());

        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
            HandleState.ARRANGE,null,null,null,null,2L,null,null);

        //查询是否有数据
        Boolean isHasTask = flowCommonService.queryTask(flowOneKPOV.getModuleType(), sysUser.getUserId(), task.getProcessInstanceId());
        //选择了负责人
        if(isHasTask){

            //更新负责人任务
            flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(),null,
                FlowOneTask.FO_ASSIGN_EXECUTOR.getId(),sysUser.getUserId(), FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_EXECUTE_FEEDBACK.getId());

        }else{
            //新增用户任务
            flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,
                new String[]{hbsExecutor},FlowOneTask.FO_EXECUTE_FEEDBACK.getId(),
                task.getProcessInstanceId(),HandleState.ARRANGE,outTime==0?null:new Date(outTime),false,null);
        }


        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_ONE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_ONE_ID);
        }


        return AjaxResult.success();
    }


    /**
     * 环保所现场执法反馈
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_EXECUTE_FEEDBACK(Task task, SubmitFlowVo param){

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String handleResult = formDataDTO.getControlValue();
        formDataDTO.setControlDefault(handleResult);

        String imgUrl=null;
        if(formData.size()>1){
            ActWorkflowFormDataDTO img = formData.get(1);
            img.setControlDefault(img.getControlValue());
            imgUrl=img.getControlValue();
        }


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        //完成任务
        taskService.complete(task.getId());
        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,null,null,
            HandleState.FINISH,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);

        return AjaxResult.success();
    }


    /**
     * 部门分配执行人
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_C_DEPT_EXECUTOR(Task task, SubmitFlowVo param){

        List<ActWorkflowFormDataDTO> formData = param.getFormData();
        ActWorkflowFormDataDTO formDataDTO = formData.get(0);
        String deptCheckingPerson=formDataDTO.getSelectControlValue().get(0);
        SysUser sysUser = sysUserMapper.selectUserByUserName(deptCheckingPerson);
        formDataDTO.setControlDefault(sysUser.getNickName());


        Map<String, Object> variables = taskService.getVariables(task.getId());
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        Map<String,Object> map = new HashMap<>();
        map.put("deptCheckingPerson",deptCheckingPerson);
        //完成任务
        taskService.setVariables(task.getId(),map);
        taskService.complete(task.getId());

        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,sysUser.getDeptId(),null,
            HandleState.ARRANGE,null,null,null,null,2L,null,null);

        if(deptCheckingPerson.equals(SecurityUtils.getUsername())){

            //更新自己的相同部门的子流程任务
            flowCommonService.updateAppointTask(flowOneKPOV.getModuleType(), task.getProcessInstanceId(),SecurityUtils.getDeptId(), FlowOneTask.FO_C_DEPT_EXECUTOR.getId(),
                SecurityUtils.getUserId(), FlowConstants.FLOW_ONE_ID, FlowOneTask.FO_SCENE_RESULT_FEEDBACK.getId());

        }else{
            //新增用户任务
            flowCommonService.addTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,
                new String[]{deptCheckingPerson},FlowOneTask.FO_SCENE_RESULT_FEEDBACK.getId(),
                task.getProcessInstanceId(),HandleState.ARRANGE,null,true,null);
        }



//        String[] split=String.join(",",flowOneKPOV.getDeptCollection()).split(",");
        //拷贝新增的用户任务子流程数据
//        flowCommonService.copyFlowOneDeptData(flowOneKPOV.getModuleType(),task.getProcessInstanceId(),
//            sysUser.getUserId(),split);

        if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
            //发送短信通知
            flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(),
                FlowConstants.FLOW_ONE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowOneKPOV.getModuleType(),sysUser.getPhonenumber(),task.getProcessInstanceId(), FlowConstants.FLOW_ONE_ID);
        }

        return AjaxResult.success();
    }

    /**
     * 现场排查结果反馈
     * @param task
     * @param param
     * @return
     */
    public AjaxResult FO_SCENE_RESULT_FEEDBACK(Task task, SubmitFlowVo param){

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
        FlowOneKPOV flowOneKPOV = (FlowOneKPOV) variables.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);

        initFormDataService.saveFormData(formData,task,flowOneKPOV.getModuleType());//保存表单

        //完成任务
        taskService.complete(task.getId());

        //更新处置过任务
        flowCommonService.updateHandledTask(flowOneKPOV.getModuleType(),FlowConstants.FLOW_ONE_ID,task.getProcessInstanceId(),
            SecurityUtils.getUserId(),task.getId());

        Long deptId = SecurityUtils.getDeptId();
        //更新流程信息全部相同数据
        flowCommonService.updateData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,deptId,null,
            HandleState.FINISH,handleResult,new Date(),imgUrl,SecurityUtils.getUserId(),2L,null,null);

        //更新管委会数据
        flowCommonService.updateGWHData(flowOneKPOV.getModuleType(),task,FlowConstants.FLOW_ONE_ID,
            null,handleResult,new Date(),imgUrl,SecurityUtils.getUserId());

        return AjaxResult.success();
    }

}
