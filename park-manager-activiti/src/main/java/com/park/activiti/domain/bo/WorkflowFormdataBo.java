package com.park.activiti.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;


/**
 * 动态单业务对象 workflow_formdata
 *
 * @author wenweijing
 * @date 2022-01-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("动态单业务对象")
public class WorkflowFormdataBo extends BaseEntity {

    /**
     * 唯一标识符
     */
    @ApiModelProperty(value = "唯一标识符", required = true)
    @NotNull(message = "唯一标识符不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 业务id
     */
    @ApiModelProperty(value = "业务id", required = true)
    @NotBlank(message = "业务id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String businessKey;

    /**
     * 表单Key
     */
    @ApiModelProperty(value = "表单Key", required = true)
    @NotBlank(message = "表单Key不能为空", groups = { AddGroup.class, EditGroup.class })
    private String formKey;

    /**
     * 表单类型
     */
    @ApiModelProperty("表单类型")
    @NotBlank(message = "表单类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String  type;

    /**
     * 表单id
     */
    @ApiModelProperty(value = "表单id", required = true)
    @NotBlank(message = "表单id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlId;

    /**
     * 表单名
     */
    @ApiModelProperty(value = "表单名", required = true)
    @NotBlank(message = "表单名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlName;

    /**
     * 表单值
     */
    @ApiModelProperty(value = "表单值", required = true)
    @NotBlank(message = "表单值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlValue;

    /**
     * 表单显示值
     */
    @ApiModelProperty(value = "表单显示值", required = true)
    @NotBlank(message = "表单显示值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlShowValue;

    /**
     * 任务节点名称
     */
    @ApiModelProperty(value = "任务节点名称", required = true)
    @NotBlank(message = "任务节点名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskNodeName;

    /**
     * 实例id
     */
    @ApiModelProperty("实例id")
    @NotBlank(message = "实例id", groups = { AddGroup.class, EditGroup.class })
    private String flowInstanceId;

    /**
     * 创建者姓名
     */
    @ApiModelProperty(value = "创建者姓名", required = true)
    @NotBlank(message = "创建者姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String createName;

    /**
     * 批次号
     */
    @ApiModelProperty("批次号")
    @NotBlank(message = "批次号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String  batchNo;

}
