package com.park.activiti.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.park.common.utils.JsonUtils;
import com.park.common.utils.SendMessagesUtils;
import com.park.system.SysMessages;
import com.park.system.mapper.SysMessagesMapper;

import lombok.extern.slf4j.Slf4j;

/**
 * @Author: WenWeiJing
 * @Date: 2022/4/14
 */
@Service
@Slf4j
public class MessageService {

    @Autowired
    private SendMessagesUtils sendMessagesUtils;

    @Autowired
    private SysMessagesMapper sysMessagesMapper;

    /**
     * 异步发送短信服务
     *
     * @param bussinessKey  业务id
     * @param bussinessType 业务类型
     * @param tel           电话号码
     * @param templateId    模块
     * @param datas         发送参数
     */
    @Async
    public void sendMessage(String bussinessKey, Integer bussinessType, String tel, String templateId, String[] datas) {
        try {
            boolean b = sendMessagesUtils.sendMessage(tel, templateId,
                datas, null, null);
            //发送成功,记录数据库
            if (b) {
                SysMessages sysMessages = new SysMessages();
                //模板id,发送参数
                sysMessages.setContent("[" + templateId + "]" + "," + JsonUtils.toJsonString(datas));
                sysMessages.setBusinessKey(bussinessKey);
                sysMessages.setBusinessType(bussinessType.longValue());
                sysMessages.setTel(tel);

                sysMessagesMapper.insert(sysMessages);

            }
        } catch (Exception e) {
            log.error("异步发送短信服务，发生异常 -> ", e);
        }
    }
}
