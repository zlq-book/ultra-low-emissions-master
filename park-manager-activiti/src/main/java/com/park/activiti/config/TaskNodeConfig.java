package com.park.activiti.config;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.activiti.bpmn.model.FormProperty;

import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/3/23
 */
@Data
@AllArgsConstructor
public class TaskNodeConfig {

    /**
     * 节点名称
     */
    private String nodeName;

    /**
     * 节点表单
     */
    private List<FormProperty> formList;
}
