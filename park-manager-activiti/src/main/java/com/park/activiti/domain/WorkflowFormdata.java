package com.park.activiti.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;


/**
 * 动态单对象 workflow_formdata
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@Accessors(chain = true)
@TableName("workflow_formdata")
public class WorkflowFormdata extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 唯一标识符
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 业务id
     */
    private String businessKey;
    /**
     * 表单Key
     */
    private String formKey;
    /**
     * 表单id
     */
    private String controlId;
    /**
     * 表单名
     */
    private String controlName;
    /**
     * 表单类型
     */
    private String  type;

    /**
     * 表单值
     */
    private String controlValue;
    /**
     * 表单显示值
     */
    private String controlShowValue;
    /**
     * 任务节点名称
     */
    private String taskNodeName;

    /**
     * 实例id
     */
    private String flowInstanceId;

    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 批次号
     */
    private String  batchNo;
}
