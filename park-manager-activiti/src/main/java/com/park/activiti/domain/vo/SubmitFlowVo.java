package com.park.activiti.domain.vo;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/20
 */
@Data
@ApiModel("提交流程任务对象")
public class SubmitFlowVo {

    @ApiModelProperty("流程id")
    private String flowId;

    @ApiModelProperty("任务id")
    private String taskId;

    @ApiModelProperty("动态表单数据")
    private List<ActWorkflowFormDataDTO>  formData;
}
