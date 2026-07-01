package com.park.biz.domain.vo.event;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("统计-企业返参")
@ExcelIgnoreUnannotated
public class StatsCompanyVo  {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("生产信息数")
    private Long companyProductCount;

    @ApiModelProperty("排污信息数")
    private Long companySewageCount;

    @ApiModelProperty("排污许可数")
    private Long companySewageLicenseCount;

    @ApiModelProperty("排水许可数")
    private Long companyDrainLicenseCount;

    @ApiModelProperty("建设项目数")
    private Long companyProjectCount;

    @ApiModelProperty("环保验收数")
    private Long companyEpAcceptanceCount;

    @ApiModelProperty("应急预案数")
    private Long companyEmergencyPlanCount;

    @ApiModelProperty("信访投诉数")
    private Long companyComplaintCount;

    @ApiModelProperty("环保设施数")
    private Long companyEpFacilityCount;

    @ApiModelProperty("自行检测数")
    private Long companySelfTestCount;
}
