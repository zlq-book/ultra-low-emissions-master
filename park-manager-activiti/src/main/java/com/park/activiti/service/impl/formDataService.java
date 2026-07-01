package com.park.activiti.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.config.FlowConfig;
import com.park.activiti.domain.*;
import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.dto.SelectValue;
import com.park.activiti.mapper.*;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.SysRoleTypeEnum;
import com.park.common.enums.UserStatus;
import com.park.common.exception.base.BaseException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysDeptMapper;
import com.park.system.mapper.SysRoleMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysUserService;
import org.activiti.api.task.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 动态表单service
 * @Author: WenWeiJing
 * @Date: 2022/1/20
 */
@Service
public class formDataService {

    @Autowired
    private MyCompanyMapper  myCompanyMapper;

//    @Autowired
//    private SysDeptMapper  sysDeptMapper;

    @Autowired
    private SysUserMapper  sysUserMapper;

    @Autowired
    private WorkflowFormdataMapper  workflowFormdataMapper;

    @Autowired
    private ISysUserService  iSysUserService;

    @Autowired
    private MyPatrolStaffMapper myPatrolStaffMapper;

    @Autowired
    private SysRoleMapper  sysRoleMapper;

    @Autowired
    private FlAlarmUserHandleMapper  flAlarmUserHandleMapper;

    @Autowired
    private FlReportUserHandleMapper  flReportUserHandleMapper;

    /**
     * 选择企业或者部门
     * @return
     */
    public List<SelectValue>  companyOrDept(){

        List<SelectValue> list = new ArrayList<>();
        SelectValue selectValue1 = new SelectValue();
        selectValue1.setName("企业");
        selectValue1.setValue("fafodp2,fafodp4");

        SelectValue selectValue2 = new SelectValue();
        selectValue2.setName("部门");
        selectValue2.setValue("fafodp3");

        list.add(selectValue1);
        list.add(selectValue2);

        return list;
    }

    /**
     * 选择企业或者通知环保所
     * @return
     */
    public List<SelectValue>  companyOrHbs(){

        List<SelectValue> list = new ArrayList<>();
        SelectValue selectValue1 = new SelectValue();
        selectValue1.setName("选择企业");
        selectValue1.setValue("fafohp2,fafohp3");

        SelectValue selectValue2 = new SelectValue();
        selectValue2.setName("通知环保所负责人");
        selectValue2.setValue("none");

        list.add(selectValue1);
        list.add(selectValue2);

        return list;
    }


    /**
     * 查询所有企业
     * @return
     */
    public List<SelectValue> getCompany(){

        List<MyCompany> myCompanies = myCompanyMapper.selectList(Wrappers.<MyCompany>query().lambda()
            .eq(MyCompany::getDelFlag, DelFlagEnum.OK.getCode()));

        List<SelectValue> list = new ArrayList<>();
        for (MyCompany myCompany:myCompanies) {

            //查询该企业负责人
            Long manageUserId = myCompany.getManageUserId();
            if(manageUserId==null){
                continue;
            }
            SysUser sysUser = sysUserMapper.selectById(manageUserId);
            if(sysUser==null){
                continue;
            }
            if(!sysUser.getStatus().equals(UserStatus.OK.getCode())){
                continue;
            }

            SelectValue selectValue = new SelectValue();
            selectValue.setValue(sysUser.getUserName());
            selectValue.setName(sysUser.getNickName()+"("+myCompany.getCompanyName()+")");
            list.add(selectValue);
        }

        return list;
    }


    /**
     * 查询企业人员
     * @return
     */
    public List<SelectValue> getCompanyMember(){
        //当前企业负责人
        LoginUser loginUser = SecurityUtils.getLoginUser();

        List<MyPatrolStaff> myPatrolStaff = myPatrolStaffMapper.selectList(Wrappers.<MyPatrolStaff>query().lambda()
            .eq(MyPatrolStaff::getSysUserId, loginUser.getUserId())
            .eq(MyPatrolStaff::getDelFlag, DelFlagEnum.OK.getCode()));
        if(myPatrolStaff.isEmpty()){
            throw new BaseException("当前用户无绑定企业");
        }
        if(myPatrolStaff.size()>1){
            throw new BaseException("当前用户绑定多个企业");
        }

        Long companyId = myPatrolStaff.get(0).getCompanyId();

        List<MyPatrolStaff> myPatrolStaffs = myPatrolStaffMapper.selectList((Wrappers.<MyPatrolStaff>query().lambda()
            .eq(MyPatrolStaff::getCompanyId, companyId)
            .eq(MyPatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())));

        List<SelectValue> selectValues = new ArrayList<>();
        for (MyPatrolStaff myPatrolStaff1:myPatrolStaffs) {

            SysUser sysUser = sysUserMapper.selectById(myPatrolStaff1.getSysUserId());
            if(!sysUser.getStatus().equals(UserStatus.OK.getCode())){
                continue;
            }

            SelectValue selectValue = new SelectValue();
            selectValue.setName(sysUser.getNickName());
            selectValue.setValue(sysUser.getUserName());
            selectValues.add(selectValue);

        }

        return selectValues;
    }


    /**
     * 查询环保所所有人员
     * @return
     */
    public List<SelectValue> getHbsMember(){

        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.HBS_MANAGER.getCode());
        sysUsers.addAll(iSysUserService.selectUserListByRole(SysRoleEnum.HBS_STAFF.getCode()));

        List<SelectValue>  selectValues = new ArrayList<>();
        for (SysUser sysUser:sysUsers) {

            SelectValue  selectValue = new SelectValue();
            selectValue.setName(sysUser.getNickName());
            selectValue.setValue(sysUser.getUserName());
            selectValues.add(selectValue);
        }

        return selectValues;
    }

    /**
     * 查询所有部门下负责人
     * @return
     */
    public List<SelectValue> getDept(){

        //查询部门管理员角色
        List<SysRole> sysRoles = sysRoleMapper.selectList(Wrappers.<SysRole>query().lambda()
            .eq(SysRole::getRoleType, SysRoleTypeEnum.PARK_MANAGER.getCode())
            .eq(SysRole::getStatus, 0)
            .eq(SysRole::getDelFlag, DelFlagEnum.OK.getCode())
            .ne(SysRole::getRoleKey, SysRoleEnum.GWH_MANAGER.getCode()));//排除园区管委会


        List<SelectValue> list = new ArrayList<>();
        for (SysRole sysRole:sysRoles) {

            List<SysUser> sysUsers = iSysUserService.selectUserListByRole(sysRole.getRoleKey());
            //遍历查询角色下用户
            for (SysUser sysUser:sysUsers) {
                SelectValue selectValue = new SelectValue();
                selectValue.setValue(sysUser.getUserName());
                selectValue.setName(sysUser.getNickName()+"("+sysRole.getRoleName()+")");
                list.add(selectValue);
            }


        }

        return list;

    }

    /**
     * 查询部门下所有人员
     * @return
     */
    public List<SelectValue> getDeptMember(){

        LoginUser sysUser = SecurityUtils.getLoginUser();

        List<SysUser> sysUsers = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
            .eq(SysUser::getDeptId, sysUser.getDeptId())
            .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode()));

        List<SelectValue> selectValues = new ArrayList<>();
        for (SysUser user:sysUsers) {
            SelectValue selectValue = new SelectValue();
            selectValue.setValue(user.getUserName());
            selectValue.setName(user.getNickName());
            selectValues.add(selectValue);
        }

        return selectValues;
    }


    /**
     * 查询生态办底下所有人员
     * @return
     */
    public  List<SelectValue> getEodMember(){
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.STB_MANAGER.getCode());
        sysUsers.addAll(iSysUserService.selectUserListByRole(SysRoleEnum.STB_STAFF.getCode()));

        List<SelectValue>  selectValues = new ArrayList<>();
        for (SysUser sysUser:sysUsers) {

            SelectValue  selectValue = new SelectValue();
            selectValue.setName(sysUser.getNickName());
            selectValue.setValue(sysUser.getUserName());
            selectValues.add(selectValue);
        }

        return selectValues;
    }

    /**
     * 查询村建站底下所有人员
     * @return
     */
    public List<SelectValue> getVcdMember(){
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.CJZ_MANAGER.getCode());
        sysUsers.addAll(iSysUserService.selectUserListByRole(SysRoleEnum.CJZ_STAFF.getCode()));

        List<SelectValue>  selectValues = new ArrayList<>();
        for (SysUser sysUser:sysUsers) {

            SelectValue  selectValue = new SelectValue();
            selectValue.setName(sysUser.getNickName());
            selectValue.setValue(sysUser.getUserName());
            selectValues.add(selectValue);
        }

        return selectValues;
    }


    /**
     * 保存form表单
     * @param formDatas
     */
    public void saveFormData(List<ActWorkflowFormDataDTO> formDatas, Task task,Integer moduleType){

        String formKey = task.getFormKey();
        String flowInstanceId = task.getProcessInstanceId();
        String taskNodeName = FlowConfig.getTaskName(task);
        String id = task.getId();

        Long recordId = null;
        if(moduleType==1){
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getTaskId, id)
                .eq(FlAlarmUserHandle::getIsProcessTask,1));
            recordId = flAlarmUserHandles.get(0).getId();
        }else{

            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getTaskId, id)
                .eq(FlReportUserHandle::getIsProcessTask, 1));
            recordId = flReportUserHandles.get(0).getId();
        }

        //记录id+类型
        String businessKey=recordId+":"+moduleType;

        String uuid = IdUtil.randomUUID();
        for (ActWorkflowFormDataDTO formData:formDatas) {

            if(StringUtils.isNotBlank(formData.getControlValue()) ||
                ( formData.getSelectControlValue()!=null && !formData.getSelectControlValue().isEmpty() &&
                    !StringUtils.isBlank(formData.getSelectControlValue().get(0))  )){

                if( StringUtils.isNotBlank(formData.getControlValue())
                    && !formData.getControlType().equals("file")
                    && formData.getControlValue().length()>300){
                    throw new BaseException(formData.getControlLabel()+"超过300个字符");
                }



                WorkflowFormdata  workflowFormdata = new WorkflowFormdata();
                workflowFormdata.setBusinessKey(businessKey);
                workflowFormdata.setFormKey(formKey);
                workflowFormdata.setControlId(formData.getControlId());
                workflowFormdata.setType(formData.getControlType());
                if(formData.getControlType().equals("file") && formData.getIsImg()){
                    workflowFormdata.setType("image");
                }
                workflowFormdata.setControlName(formData.getControlLabel());

                if(formData.getControlType().equals("select")){
                    List<String> selectControlValue = formData.getSelectControlValue();
                    String values="";
                    for (String value:selectControlValue) {
                        values+=(value+",");
                    }
                    values=values.substring(0,values.length()-1);
                    workflowFormdata.setControlValue(values);
                }else{
                    workflowFormdata.setControlValue(formData.getControlValue());
                }

                workflowFormdata.setControlShowValue(formData.getControlDefault());
                workflowFormdata.setTaskNodeName(taskNodeName);
                workflowFormdata.setFlowInstanceId(flowInstanceId);
                workflowFormdata.setBatchNo(uuid);
                workflowFormdataMapper.insert(workflowFormdata);
            }




        }

    }

}
