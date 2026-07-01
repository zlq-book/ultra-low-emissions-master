package com.park.common.config;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/21
 */
@Data
@Component
@ApiModel("系统配置")
@ConfigurationProperties(prefix = "park-sys-info")
public class ParkSysInfo {


    @ApiModelProperty("驾驶舱地址")
    private String cockpitUrl;

    @ApiModelProperty("oss地址")
    private String ossUrl;

    @ApiModelProperty("环保码地址")
    private String epCodeUrl;

    @ApiModelProperty("智慧河道地址")
    private String wisdomRiverUrl;

    @ApiModelProperty("3D模块地址")
    private String threeDModuleUrl;

    @ApiModelProperty("h5地址")
    private String h5Url;
}
