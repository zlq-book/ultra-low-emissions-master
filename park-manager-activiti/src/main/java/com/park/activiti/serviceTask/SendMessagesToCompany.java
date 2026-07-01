package com.park.activiti.serviceTask;

import com.park.activiti.domain.dto.FlowThreeKPOV;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.service.impl.FlowCommonService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowThreeConstants;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysUserService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 短信通知大地污水公司serviceTask
 * @Author: WenWeiJing
 * @Date: 2022/1/16
 */
@Service("sendMessagesToCompany")
public class SendMessagesToCompany implements JavaDelegate {

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private FlowCommonService  flowCommonService;

    @Override
    public void execute(DelegateExecution delegateExecution) {

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String processInstanceId = delegateExecution.getProcessInstanceId();
        Map<String, Object> variablesMap = runtimeService.getVariables(processInstanceId);
        FlowThreeKPOV flowThreeKPOV = (FlowThreeKPOV)variablesMap.get(FlowThreeConstants.GLOBAL_PROCESS_VARIABLE);

        //查询大地污水公司用户
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(SysRoleEnum.EARTH_SEWAGE.getCode());

        String tel="";
        for (SysUser sysUser:sysUsers) {
            if(StringUtils.isNotBlank(sysUser.getPhonenumber())){
                tel+=sysUser.getPhonenumber()+",";
            }
        }
        if(!tel.equals("")) {
            tel = tel.substring(0, tel.length() - 1);
            ReportModuleFlowParam param= (ReportModuleFlowParam)flowThreeKPOV.getParam();
            flowCommonService.sendMessageToWSCompany(tel,param);
        }


    }
}
