package com.park.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 短信发送记录视图对象 sys_messages
 *
 * @author wenweijing
 * @date 2022-01-19
 */
@Data
@ApiModel("短信发送记录视图对象")
@ExcelIgnoreUnannotated
public class SysMessagesVo {

	private static final long serialVersionUID = 1L;

    /**
     *
     */
	@ExcelProperty(value = "")
	@ApiModelProperty("")
	private Long id;

    /**
     * 业务id
     */
	@ExcelProperty(value = "业务id")
	@ApiModelProperty("业务id")
	private String businessKey;

    /**
     * 业务类型 1：流程业务模块
     */
	@ExcelProperty(value = "业务类型 1：流程业务模块")
	@ApiModelProperty("业务类型 1：流程业务模块")
	private Long businessType;

    /**
     * 发送电话号码
     */
	@ExcelProperty(value = "发送电话号码")
	@ApiModelProperty("发送电话号码")
	private String tel;

    /**
     * 发送内容
     */
	@ExcelProperty(value = "发送内容")
	@ApiModelProperty("发送内容")
	private String content;


}
