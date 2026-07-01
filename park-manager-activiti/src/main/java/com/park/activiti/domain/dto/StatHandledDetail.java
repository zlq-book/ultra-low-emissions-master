package com.park.activiti.domain.dto;

import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/4
 */
@Data
public class StatHandledDetail {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户姓名
     */
    private String name;

    /**
     * 处理报警数量
     */
    private Integer alarmSize;

    /**
     * 处置问题数量
     */
    private Integer problemSize;

    /**
     * 总数
     */
    private Integer total;
}
