package com.park.activiti.domain.dto;

import org.activiti.engine.repository.ProcessDefinition;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/27
 */
public class DefinitionIdDTO {

    private String deploymentID;
    private String resourceName;

    public String getDeploymentID() {
        return deploymentID;
    }

    public void setDeploymentID(String deploymentID) {
        this.deploymentID = deploymentID;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public DefinitionIdDTO() {
    }

    public DefinitionIdDTO(ProcessDefinition processDefinition) {
        this.deploymentID = processDefinition.getDeploymentId();
        this.resourceName = processDefinition.getResourceName();
    }
}
