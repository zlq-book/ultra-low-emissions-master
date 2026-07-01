package com.park.activiti.service;

import com.park.activiti.domain.dto.PersonWorkStat;

import java.util.Date;

/**
 * 统计service
 * @Author: WenWeiJing
 * @Date: 2022/2/4
 */
public interface StatService {


    /**
     * 统计指定月份工作人员情况
     * @param date    月份日期
     * @return
     */
    public PersonWorkStat personWorkStat(Date date);

    /**
     * 统计指定月份短信发送条数
     * @param date    月份日期
     * @return
     */
    public Integer msgSize(Date date);


}
