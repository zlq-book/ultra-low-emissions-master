package com.park.biz.domain.vo;

import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.domain.vo.drain.DrainDeviceVo;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("点位详情返参")
public class PointInfoVo extends PointVo {

	private static final long serialVersionUID = 1L;

    @ApiModelProperty("企业信息")
    private CompanyVo companyVo;

    @ApiModelProperty("企业环保设施信息")
    private CompanyEpFacilityVo companyEpFacilityVo;

    @ApiModelProperty("管网档案信息")
    private DrainPipeNetworkArchivesVo drainPipeNetworkArchivesVo;

    @ApiModelProperty("入河排口档案信息")
    private DrainIntoRiverArchivesVo drainIntoRiverArchivesVo;

    @ApiModelProperty("雨污井档案信息")
    private DrainRainSewageWellArchivesVo drainRainSewageWellArchivesVo;

    @ApiModelProperty("泵站档案信息")
    private DrainPumpStationArchivesVo drainPumpStationArchivesVo;

    @ApiModelProperty("设备信息")
    private DrainDeviceVo drainDeviceVo;

}
