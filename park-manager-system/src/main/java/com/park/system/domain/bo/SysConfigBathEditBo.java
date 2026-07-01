package com.park.system.domain.bo;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.park.system.domain.SysConfig;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("系统配置批量修改入参")
public class SysConfigBathEditBo {

    @ApiModelProperty(value = "配置列表")
    @NotEmpty(message = "配置列表不能为空")
    private List<SysConfig> sysConfigList;
}
