package com.park.activiti.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 动态单视图对象 workflow_formdata
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@ApiModel("动态单视图对象")
@ExcelIgnoreUnannotated
public class WorkflowFormdataVo {

	private static final long serialVersionUID = 1L;

    /**
     * 唯一标识符
     */
	@ExcelProperty(value = "唯一标识符")
	@ApiModelProperty("唯一标识符")
	private Long id;

    /**
     * 业务id
     */
	@ExcelProperty(value = "业务id")
	@ApiModelProperty("业务id")
	private String businessKey;

    /**
     * 表单Key
     */
	@ExcelProperty(value = "表单Key")
	@ApiModelProperty("表单Key")
	private String formKey;

    /**
     * 表单id
     */
	@ExcelProperty(value = "表单id")
	@ApiModelProperty("表单id")
	private String controlId;

    /**
     * 表单名
     */
	@ExcelProperty(value = "表单名")
	@ApiModelProperty("表单名")
	private String controlName;

    /**
     * 表单类型
     */
    @ExcelProperty(value = "表单类型")
    @ApiModelProperty("表单类型（file为文件。image为图片）")
    private String  type;

    /**
     * 表单值
     */
	@ExcelProperty(value = "表单值")
	@ApiModelProperty("表单值")
	private String controlValue;

    /**
     * 表单显示值
     */
	@ExcelProperty(value = "表单显示值")
	@ApiModelProperty("表单显示值")
	private String controlShowValue;

    /**
     * 任务节点名称
     */
	@ExcelProperty(value = "任务节点名称")
	@ApiModelProperty("任务节点名称")
	private String taskNodeName;

    /**
     * 实例id
     */
    @ExcelProperty(value = "实例id")
    @ApiModelProperty("实例id")
    private String flowInstanceId;

    /**
     * 创建者姓名
     */
	@ExcelProperty(value = "创建者姓名")
	@ApiModelProperty("创建者姓名")
	private String createName;

    /**
     * 批次号
     */
    @ExcelProperty(value = "batchNo")
    @ApiModelProperty("批次号")
    private String  batchNo;

}
