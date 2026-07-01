package com.park.activiti.domain.dto;

import java.util.Date;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/27
 */
public class ActReDeploymentVO {

    private String id;
    private Date deployTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDeployTime() {
        return deployTime;
    }

    public void setDeployTime(Date deployTime) {
        this.deployTime = deployTime;
    }
}
