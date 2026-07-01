package com.park.common.utils;

import com.cloopen.rest.sdk.BodyType;
import com.cloopen.rest.sdk.CCPRestSmsSDK;
import com.park.common.config.MessagesConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;

/**
 * 短信发送工具类
 * @Author: WenWeiJing
 * @Date: 2022/4/14
 */
@Component
@Slf4j
public class SendMessagesUtils {

    @Autowired
    private MessagesConfig  messagesConfig;


    /**
     * 发送短信工具类
     * @param tel             电话号码，多个逗号分隔
     * @param templateId      短信模板id
     * @param datas           短信变量
     * @param subAppend       可选 扩展码，四位数字 0~9999
     * @param reqId           可选 第三方自定义消息id，最大支持32位英文数字，同账号下同一自然天内不允许重复
     */
    public boolean sendMessage(String tel,String templateId,String[] datas,String subAppend,String reqId){

        if(StringUtils.isBlank(messagesConfig.getAccountSId()) ){
            log.warn("短信accountSId缺失");
            return false;
        }

        if(StringUtils.isBlank(messagesConfig.getAccountToken()) ){
            log.warn("短信accountToken缺失");
            return false;
        }

        if(StringUtils.isBlank(messagesConfig.getAppId()) ){
            log.warn("短信appId缺失");
            return false;
        }

        CCPRestSmsSDK sdk = new CCPRestSmsSDK();
        sdk.init(messagesConfig.getServerIp(), messagesConfig.getServerPort());
        sdk.setAccount(messagesConfig.getAccountSId(), messagesConfig.getAccountToken());
        sdk.setAppId(messagesConfig.getAppId());
        sdk.setBodyType(BodyType.Type_JSON);

        HashMap<String, Object> result = sdk.sendTemplateSMS(tel,templateId,datas,subAppend,reqId);
        if("000000".equals(result.get("statusCode"))){
//            //正常返回输出data包体信息（map）
//            HashMap<String,Object> data = (HashMap<String, Object>) result.get("data");
//            Set<String> keySet = data.keySet();
//            for(String key:keySet){
//                Object object = data.get(key);
//                System.out.println(key +" = "+object);
//            }

            return true;
        }else{
            log.error("短信发送失败，电话：{},模板id：{},参数：{},错误码：{},错误信息：{}",tel,templateId,datas,result.get("statusCode"),result.get("statusMsg"));
            return false;
        }
    }
}
