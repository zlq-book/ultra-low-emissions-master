package com.park.biz.domain.vo;

import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("档案返参")
public class ArchiveVo {

    private static final long serialVersionUID = 1L;

    /**
     * 档案id
     */
    @ApiModelProperty("档案id")
    private Long archiveId;
    /**
     * 档案类型
     */
    @ApiModelProperty("档案类型")
    private Integer archiveType;
    /**
     * 档案编号
     */
    @ApiModelProperty("档案编号")
    private String archiveNo;
    /**
     * 档案名称
     */
    @ApiModelProperty("档案名称")
    private String archiveName;
    /**
     * 档案位置
     */
    @ApiModelProperty("档案位置")
    private String archiveLocation;

    @ApiModelProperty("管网档案信息")
    private DrainPipeNetworkArchivesVo drainPipeNetworkArchivesVo;

    @ApiModelProperty("入河排口档案信息")
    private DrainIntoRiverArchivesVo drainIntoRiverArchivesVo;

    @ApiModelProperty("雨污井档案信息")
    private DrainRainSewageWellArchivesVo drainRainSewageWellArchivesVo;

    @ApiModelProperty("泵站档案信息")
    private DrainPumpStationArchivesVo drainPumpStationArchivesVo;


    /**
     * 管网类型:1.雨水管网,2.污水管网
     */
    @ApiModelProperty("管网类型:1.雨水管网,2.污水管网")
    private Integer pipeType;

    /**
     * 排口类型:1.雨水排口,2.污水排口
     */
    @ApiModelProperty("排口类型:1.雨水排口,2.污水排口")
    private Integer drainType;

    /**
     * 窨井类别
     */
    @ApiModelProperty("窨井类别")
    private Integer wellType;

    /**
     * 泵站类别
     */
    @ApiModelProperty("泵站类别")
    private Long pumpStationType;

}
