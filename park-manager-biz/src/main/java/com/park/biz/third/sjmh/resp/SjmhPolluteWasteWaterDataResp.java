package com.park.biz.third.sjmh.resp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;

import lombok.Data;

/**
 * @Description: 生态环境厅返参-污染源在线监测废水小时数据
 * @Author: park
 * @Date: 2022/1/5
 */
@Data
public class SjmhPolluteWasteWaterDataResp {

    /**
     * 序号
     */
    private String XH;

    /**
     * 排口编号
     */
    private String PKBH;

    /**
     * 因子名称
     */
    private String YZMC;

    /**
     * 排口名称
     */
    private String PKMC;

    /**
     * 企业编号
     */
    private String QYBH;

    /**
     * 企业名称
     */
    private String QYMC;

    /**
     * 因子编号
     */
    private String YZBH;

    /**
     * 监测时间
     */
    private String JCSJ;

    /**
     * 监测值
     */
    private String JCZ;

    /**
     * 污染物排放量
     */
    private String WRWPFL;

    /**
     * 超标状态
     */
    private String CBZT;

    /**
     * 创建时间
     */
    private String CJSJ;

    /**
     * 修改时间
     */
    private String XGSJ;

    public static SensorReportDataDto convertToSensorReportDataDto(SjmhPolluteWasteWaterDataResp req) {
        if (req == null) {
            return null;
        }
        SensorUnitEnum unitEnum = SensorUnitEnum.getBySjmhNo(req.getYZBH());
        if (unitEnum == null) {
            return null;
        }

        SensorReportDataDto dto = new SensorReportDataDto();
        dto.setDeviceSerial(req.getPKBH());
        dto.setReportTime(DateUtils.parseDate(req.getJCSJ()));

        List<SensorReportDataContentDto> contentList = new ArrayList<>();
        //上报数据值单位转换
        Double sensorValue = Double.valueOf(req.getJCZ());
        if (unitEnum.getCode().equals(SensorUnitEnum.FLOW.getCode())) {
            sensorValue = BigDecimal.valueOf(sensorValue)
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP).doubleValue();
        }
        contentList.add(new SensorReportDataContentDto(
            unitEnum.getCode(), unitEnum.getName(), sensorValue));

        //dto.setContentList(contentList);
        return dto;
    }

}
