package com.park.activiti.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 流程历史数据
 * @Author: WenWeiJing
 * @Date: 2022/2/10
 */
@Data
@ApiModel("流程历史数据")
public class ProcessHistoryVo {

    @ApiModelProperty("节点名称")
    private String name;

    @ApiModelProperty("时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date time;

    @ApiModelProperty("内容信息")
    private List<FormContentVo>  contents;

}
