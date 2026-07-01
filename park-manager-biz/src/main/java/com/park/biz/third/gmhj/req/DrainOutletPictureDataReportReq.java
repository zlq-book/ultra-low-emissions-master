package com.park.biz.third.gmhj.req;

import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class DrainOutletPictureDataReportReq {

    /*
     * 终端编号
     * */
    private String deviceId;

    /*
     * 摄像头地址
     * */
    private Long cameraAddress;

    /*
     * 媒体类型
     * */
    private String contentType;

    /*
     * 图片数据
     * */
    private String snapData;

    /*
     * 抓拍时间 (格式:`yyyy-MM-dd HH:mm:ss`)
     * */
    private String snapTime;



}
