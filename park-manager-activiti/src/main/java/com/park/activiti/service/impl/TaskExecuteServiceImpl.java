package com.park.activiti.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.config.FlowConfig;
import com.park.activiti.config.TaskNodeConfig;
import com.park.activiti.domain.*;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.vo.FormContentVo;
import com.park.activiti.domain.vo.ProcessHistoryVo;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.mapper.*;
import com.park.activiti.service.FlowConvertService;
import com.park.activiti.service.TaskExecuteService;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysUserMapper;
import org.activiti.api.runtime.shared.NotFoundException;
import org.activiti.api.task.model.Task;
import org.activiti.api.task.runtime.TaskRuntime;
import org.activiti.bpmn.model.FormProperty;
import org.activiti.bpmn.model.UserTask;
import org.activiti.engine.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Service
public class TaskExecuteServiceImpl implements TaskExecuteService {


    @Autowired
    private FlowConvertService  flowConvertService;

    @Autowired
    private TaskRuntime taskRuntime;

    @Autowired
    private RepositoryService  repositoryService;

    @Autowired
    private formDataService initFormDataService;

    @Autowired
    private WorkflowFormdataMapper  workflowFormdataMapper;

    @Autowired
    private FlAlarmUserHandleMapper flAlarmUserHandleMapper;

    @Autowired
    private FlReportUserHandleMapper flReportUserHandleMapper;

    @Autowired
    private FlowCommonService  flowCommonService;

    @Autowired
    private FlReportInfoMapper  flReportInfoMapper;

    @Autowired
    private FlAlarmInfoMapper  flAlarmInfoMapper;

    @Autowired
    private SysUserMapper  sysUserMapper;

    /**
     * 执行任务
     * @param submitFlowVo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult executeTask(SubmitFlowVo submitFlowVo) throws ParseException {

        AjaxResult convert = flowConvertService.convertProcess(submitFlowVo);

        return convert;
    }


    /**
     * 渲染表单
     * @param flowId
     * @param taskId
     * @return
     */
    public  AjaxResult<List<ActWorkflowFormDataDTO>> formDataShow(String flowId, String taskId){

        Task task;
        try {
            task = taskRuntime.task(taskId);
        }catch (NotFoundException e){
            e.printStackTrace();
            return AjaxResult.error("当前任务已处理，请刷新页面获取最新数据",null);
        }

//        UserTask userTask = (UserTask) repositoryService.getBpmnModel(task.getProcessDefinitionId())
//            .getFlowElement(task.getFormKey());
//        List<FormProperty> formProperties = userTask.getFormProperties();

        TaskNodeConfig nodeConfig = FlowConfig.getNodeConfig(task);
        List<FormProperty> formProperties = nodeConfig.getFormList();

        List<ActWorkflowFormDataDTO> awfs=new ArrayList<>();

        for (FormProperty formProperty:formProperties) {
            String id = formProperty.getId();
            String[] expire = formProperty.getName().split("@#");
            String name = expire[0];
            if(name.contains("生态办")){
                name=name.replace("生态办","环保办");
            }
            if(name.contains("环保所")){
                name=name.replace("环保所","环境所");
            }

            String[] split = expire[1].split("-!");

            String[] expire2 = formProperty.getType().split("@#");
            String type=expire2[0];

            ActWorkflowFormDataDTO  formData = new ActWorkflowFormDataDTO();
            formData.setControlId(id);
            formData.setControlType(type);
            if(type.equals("select")){
                formData.setSelectControlValue(new ArrayList<>());
            }else{
                formData.setControlValue("");
            }

            formData.setDatePattern(formProperty.getDatePattern());
            if(!split[1].equals("n")){
                formData.setIsSearch(Boolean.valueOf(split[1]));
            }
            if(!split[2].equals("n")){
                formData.setIsMultipleSelect(Boolean.valueOf(split[2]));
            }
            if(!split[3].equals("n")){
                formData.setIsMultipleFile(Boolean.valueOf(split[3]));
            }
            if(!split[4].equals("n")){
                formData.setIsImg(Boolean.valueOf(split[4]));
            }
            if(!split[5].equals("n")){
                formData.setControlIsParam(Boolean.valueOf(split[5]));
            }
            if(!split[6].equals("n")){
                formData.setControlDefault(split[6]);
            }
            if(!split[7].equals("n")){
                formData.setRadioList(split[7]);
            }
            if(!split[8].equals("n")){
                formData.setIsBindSelect(Boolean.valueOf(split[8]));
            }
            if(!split[9].equals("n")){
                formData.setIsByBind(Boolean.valueOf(split[9]));
            }
            if(!split[10].equals("n")){
                formData.setRequired(Boolean.valueOf(split[10]));
            }

            formData.setControlLabel(name);

            //根据表达式生成select值
            if(expire2.length>1){

                String getValueMethod=expire2[1];
                switch (getValueMethod){

                    case "companyOrDept":
                        formData.setSelectControlList(initFormDataService.companyOrDept());
                        break;

                    case "getCompany":
                        formData.setSelectControlList(initFormDataService.getCompany());
                        break;

                    case "getDept":
                        formData.setSelectControlList(initFormDataService.getDept());
                        break;

                    case "companyOrHbs" :
                        formData.setSelectControlList(initFormDataService.companyOrHbs());
                        break;

                    case "getCompanyMember" :
                        formData.setSelectControlList(initFormDataService.getCompanyMember());
                        break;

                    case "getHbsMember" :
                        formData.setSelectControlList(initFormDataService.getHbsMember());
                        break;

                    case "getDeptMember" :
                        formData.setSelectControlList(initFormDataService.getDeptMember());
                        break;
                    case "getEodMember" :
                        formData.setSelectControlList(initFormDataService.getEodMember());
                        break;
                    case "getVcdMember" :
                        formData.setSelectControlList(initFormDataService.getVcdMember());
                        break;
                }

            }

            awfs.add(formData);
        }


        return AjaxResult.success(awfs);
    }


    /**
     * 加载流程历史数据
     * @param flowInstanceId
     * @return
     */
    public AjaxResult<List<ProcessHistoryVo>>  processHistory(String flowInstanceId){

        List<WorkflowFormdata> workflowFormdata = workflowFormdataMapper.selectList(Wrappers.<WorkflowFormdata>query().lambda()
            .eq(WorkflowFormdata::getFlowInstanceId, flowInstanceId)
            .eq(WorkflowFormdata::getDelFlag, DelFlagEnum.OK.getCode()));

        List<ProcessHistoryVo>  processHistoryVos = new ArrayList<>();

        FlReportInfo flReportInfo = flReportInfoMapper.selectOne(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getFlowInstanceId, flowInstanceId));


        if(flReportInfo!=null){

            if(flReportInfo.getReportId()!=null){

                SysUser sysUser = sysUserMapper.selectById(flReportInfo.getReportId());
                ProcessHistoryVo processHistoryVo = new ProcessHistoryVo();
                processHistoryVo.setName(sysUser.getNickName());
                processHistoryVo.setTime(flReportInfo.getReportTime());

                FormContentVo one = new FormContentVo();
                one.setType(1);
                one.setContent("上报问题");
                processHistoryVo.setContents(Arrays.asList(one));
                processHistoryVos.add(processHistoryVo);

            }else{

                ProcessHistoryVo processHistoryVo = new ProcessHistoryVo();
                processHistoryVo.setName("系统");
                processHistoryVo.setTime(flReportInfo.getReportTime());

                FormContentVo one = new FormContentVo();
                one.setType(1);
                one.setContent("上报问题");
                processHistoryVo.setContents(Arrays.asList(one));
                processHistoryVos.add(processHistoryVo);

            }


        }else{

            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(Wrappers.<FlAlarmInfo>query().lambda()
                .eq(FlAlarmInfo::getFlowInstanceId, flowInstanceId));


            ProcessHistoryVo processHistoryVo = new ProcessHistoryVo();
            processHistoryVo.setName("系统");
            processHistoryVo.setTime(flAlarmInfo.getReportTime());

            FormContentVo one = new FormContentVo();
            one.setType(1);
            one.setContent("上报故障");
            processHistoryVo.setContents(Arrays.asList(one));
            processHistoryVos.add(processHistoryVo);
        }


        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //根据时间进行分组的list
        List<WorkflowFormdata>  tempList = new ArrayList<>();
        for (WorkflowFormdata formdata:workflowFormdata) {

            if(tempList.isEmpty()){
                tempList.add(formdata);
                continue;
            }
            if(tempList.get(0).getBatchNo().equals(formdata.getBatchNo())){
                tempList.add(formdata);
                continue;
            }


            ProcessHistoryVo processHistoryVo = new ProcessHistoryVo();
            processHistoryVo.setName(tempList.get(0).getTaskNodeName());
            processHistoryVo.setTime(tempList.get(0).getCreateTime());

            List<FormContentVo>  formContentVos = new ArrayList<>();

            for (WorkflowFormdata tempFormData:tempList) {

                FormContentVo formContentVo = new FormContentVo();
                formContentVo.setContent(tempFormData.getControlName()+":"+tempFormData.getControlShowValue());

                if(tempFormData.getType().equals("file")){
                    formContentVo.setType(3);
                }else if(tempFormData.getType().equals("image")){
                    formContentVo.setContent(tempFormData.getControlShowValue());
                    formContentVo.setType(2);
                }else{
                    formContentVo.setType(1);
                }
                formContentVos.add(formContentVo);
            }
            processHistoryVo.setContents(formContentVos);

            processHistoryVos.add(processHistoryVo);

            //清空
            tempList.clear();
            tempList.add(formdata);
        }

        if(!tempList.isEmpty()){

            ProcessHistoryVo processHistoryVo = new ProcessHistoryVo();
            processHistoryVo.setName(tempList.get(0).getTaskNodeName());
            processHistoryVo.setTime(tempList.get(0).getCreateTime());

            List<FormContentVo>  formContentVos = new ArrayList<>();

            for (WorkflowFormdata tempFormData:tempList) {

                FormContentVo formContentVo = new FormContentVo();
                formContentVo.setContent(tempFormData.getControlName()+":"+tempFormData.getControlShowValue());

                if(tempFormData.getType().equals("file")){
                    formContentVo.setType(3);
                }else if(tempFormData.getType().equals("image")){
                    formContentVo.setContent(tempFormData.getControlShowValue());
                    formContentVo.setType(2);
                }else{
                    formContentVo.setType(1);
                }
                formContentVos.add(formContentVo);
            }
            processHistoryVo.setContents(formContentVos);

            processHistoryVos.add(processHistoryVo);
        }


        return AjaxResult.success(processHistoryVos);
    }



    /**
     * 修改流程为处置中状态
     * @param moduleType
     * @param id
     * @return
     * @throws ParseException
     */
    public AjaxResult updateDoingState(Integer moduleType,Integer id){

        if(moduleType==1){

            FlAlarmUserHandle selectById = flAlarmUserHandleMapper.selectById(id);

            //能处置任务且分配了人员状态
            if(selectById.getIsProcessTask()==1
                && ( selectById.getHandleState().equals(HandleState.ALLOT.getCode().longValue()) ||
                     selectById.getHandleState().equals(HandleState.ARRANGE.getCode().longValue())
                   )){
//                flowCommonService.updateAllState(moduleType,flAlarmUserHandle.getFlowId(),flAlarmUserHandle.getFlowInstanceId(),
//                    HandleState.DOING.getCode().longValue());
                //创建表单
                createIsDoingForm(selectById.getFlowInstanceId());


                Long depId = selectById.getSubDeptId();
                LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                    .eq(FlAlarmUserHandle::getFlowId, selectById.getFlowId())
                    .eq(FlAlarmUserHandle::getFlowInstanceId, selectById.getFlowInstanceId());
                //查询当前流程实例所有相关数据
                List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);

                for (FlAlarmUserHandle flAlarmUserHandle:flAlarmUserHandles) {

                    //无部门改所有，有则改自己部门相关状态数据
                    if(depId==null || ( flAlarmUserHandle.getSubDeptId()!=null && flAlarmUserHandle.getSubDeptId().equals(depId) )){
                        flAlarmUserHandle.setHandleState(HandleState.DOING.getCode().longValue());
                        flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
                    }

                }


            }

        }else{
            FlReportUserHandle selectById = flReportUserHandleMapper.selectById(id);
            //能处置任务且分配了人员状态
            if(selectById.getIsProcessTask()==1
                && ( selectById.getHandleState().equals(HandleState.ALLOT.getCode().longValue()) ||
                     selectById.getHandleState().equals(HandleState.ARRANGE.getCode().longValue())
                    )){
//                flowCommonService.updateAllState(moduleType,flReportUserHandle.getFlowId(),flReportUserHandle.getFlowInstanceId(),
//                    HandleState.DOING.getCode().longValue());

                //创建表单
                createIsDoingForm(selectById.getFlowInstanceId());

                Long depId = selectById.getSubDeptId();

                LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                    .eq(FlReportUserHandle::getFlowId, selectById.getFlowId())
                    .eq(FlReportUserHandle::getFlowInstanceId, selectById.getFlowInstanceId());
                //查询当前流程实例所有相关数据
                List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);


                for (FlReportUserHandle  flReportUserHandle:flReportUserHandles) {

                    //无部门改所有，有则改自己部门相关状态数据
                    if(depId==null ||  ( flReportUserHandle.getSubDeptId()!=null && flReportUserHandle.getSubDeptId().equals(depId) )){
                        flReportUserHandle.setHandleState(HandleState.DOING.getCode().longValue());
                        flReportUserHandleMapper.updateById(flReportUserHandle);
                    }

                }

            }
        }

        return AjaxResult.success();
    }



    /**
     * 创建处置中表单数据
     * @param flowInstanceId
     */
    private void createIsDoingForm(String flowInstanceId){
        Long userId = SecurityUtils.getUserId();
        SysUser sysUser = sysUserMapper.selectById(userId);
        String uuid = IdUtil.randomUUID();
        WorkflowFormdata formDataDTO = new WorkflowFormdata();
        formDataDTO.setControlName(sysUser.getNickName());
        formDataDTO.setType("input");
        formDataDTO.setControlId("SYSTEM_CREATE");
        formDataDTO.setControlValue("点击处置");
        formDataDTO.setControlShowValue("点击处置");
        formDataDTO.setFormKey("IS_DOING");
        formDataDTO.setTaskNodeName("处置中");
        formDataDTO.setFlowInstanceId(flowInstanceId);
        formDataDTO.setBatchNo(uuid);
        workflowFormdataMapper.insert(formDataDTO);
    }

}
