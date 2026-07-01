package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧设备-设备视频信息返参")
@ExcelIgnoreUnannotated
public class DeviceVideoVo {

    private static final long serialVersionUID = 1L;

    /**
     * 设备id
     */
    @ApiModelProperty("设备id")
    private Long deviceId;

    /**
     * 设备编号
     */
    @ApiModelProperty("设备编号")
    private String deviceSerial;

    /**
     * 设备播放token
     */
    @ApiModelProperty("设备播放token")
    private String accessToken;

    /**
     * 设备播放地址
     */
    @ApiModelProperty("设备播放地址")
    private String url;

}
