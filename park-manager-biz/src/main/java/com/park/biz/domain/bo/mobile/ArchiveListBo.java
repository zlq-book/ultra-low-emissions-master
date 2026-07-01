package com.park.biz.domain.bo.mobile;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("移动端-设施-列表查询入参")
public class ArchiveListBo extends BaseEntity {

    @ApiModelProperty(value = "档案类型:1.管网档案,2.入河排口档案,3.雨污井档案,4.泵站档案", required = true)
    @NotNull(message = "档案类型不能为空")
    private Integer archiveType = 1;

}
