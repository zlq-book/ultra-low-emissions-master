package com.park.activiti.serviceTask;

import com.park.activiti.service.impl.FlowCommonService;
import com.park.common.constant.FlowConstants;
import com.park.common.enums.eventCenter.FlowOneTask;
import com.park.common.enums.eventCenter.HandleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 异步提交任务
 * @Author: WenWeiJing
 * @Date: 2022/1/23
 */
@Component
public class AddUserTaskAysnc {

    @Autowired
    private FlowCommonService flowCommonService;

    @Async
    public void addUserTask(Integer moduleType,String flowId,String[] users,
                            String userTaskId,String processInstanceId,HandleState handleState){

        try {
            //休眠3秒，等待任务提交
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //新增用户任务
        flowCommonService.addTask(moduleType, flowId,
            users, userTaskId,processInstanceId, handleState,null,false,null);
    }
}
