package com.park.common.config;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author: WenWeiJing
 * @Date: 2022/4/14
 */
@Data
@Accessors(chain = true)
@Component
@ConfigurationProperties(prefix = "messages")
public class MessagesConfig {

    /**
     * 短信服务器ip
     */
    private String serverIp;

    /**
     * 短信服务器端口
     */
    private String serverPort;

    /**
     * 账号id
     */
    private String accountSId;

    /**
     * 账号token
     */
    private String accountToken;

    /**
     * 应用id
     */
    private String appId;

    private String url;

    private String appKey;

    private String appSecret;

    private String signature;

    /**
     * 国内短信签名通道号
     */
    private String sender;

//    /**
//     * 设备告警-通知管理部门短信模板id
//     */
//    private String alarmInformDepart;
//
//    /**
//     * 问题上报-通知管理部门短信模板id
//     */
//    private String problemInformDepart;

    /**
     * 问题上报-通知污水公司短信模板id
     */
    private String problemInformWSCompany;

//    /**
//     * 问题上报-通知企业短信模板id
//     */
//    private String problemInformCompany;
//
//    /**
//     * 问题上报-通知管委会角色短信模板id
//     */
//    private String problemInformGWH;
//
//    /**
//     * 设备告警-通知企业短信模板id
//     */
//    private String alarmInformCompany;
//
//    /**
//     * 设备告警-通知管委会角色短信模板id
//     */
//    private String alarmInformGWH;

    /**
     * 业务审核短信通知（事件生成时的审核）
     */
    private String businessReviewformUser;

    /**
     * 设备告警待处理任务-通知用户
     */
    private String alarmInformUser;

    /**
     * 问题上报待处理任务-通知用户
     */
    private String problemInformUser;

    /**
     * 任务退回通知
     */
    private String taskBackInformUser;

    /**
     * 企业告警通知
     */
    private String enterpriseAlarmInformUser;

    /**
     * 巡检计划提醒
     */
    private String patrolPlanInformUser;

    /**
     * 巡检任务提醒
     */
    private String patrolTaskInformUser;

    /**
     * 巡检任务过期提醒
     */
    private String patrolTaskExpireInformUser;
}
