package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： whl
 * @date： 2024/12/5
 * @description：
 * @modifiedBy： whl
 * @version: 1.0
 */
@Data
@ApiModel("流量设备-列表查询入参")
public class DeviceTotalFlowDataBo extends BaseEntity {

    @ApiModelProperty(value = "设备id")
    private Long deviceId;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    @ApiModelProperty(value = "统计月份")
    private String recordMonth;


    @ApiModelProperty(value = "折线图开始时间")
    private String startRecordMonth;

    @ApiModelProperty(value = "折线图结束时间")
    private String endRecordMonth;
}
