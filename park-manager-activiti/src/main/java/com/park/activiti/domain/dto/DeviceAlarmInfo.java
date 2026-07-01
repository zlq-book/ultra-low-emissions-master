package com.park.activiti.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/29
 */
@Data
public class DeviceAlarmInfo {

    @ApiModelProperty("内容")
    private String content;

    @ApiModelProperty("时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date time;


}
