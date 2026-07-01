package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName DrainClassificationAlarmVo
 * @Description 智能监控视图对象
 * @Author fanxq
 * @Date 2024/9/12 16:29
 * @Version 1.0
 */
@Data
@ApiModel("智能监控视图对象")
@ExcelIgnoreUnannotated
public class DrainClassificationAlarmVo {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 报警信息id
     */
    @ApiModelProperty(value = "报警信息id")
    private Long alarmId;
    /**
     * 问题类型
     */
    @ExcelProperty(value = "问题类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_device_type_new")
    @ApiModelProperty(value = "问题类型")
    private Integer deviceType;
    /**
     * id
     */
    @ApiModelProperty(value = "设备id")
    private Long deviceId;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String deviceName;
    /**
     * 排口id
     */
    @ApiModelProperty(value = "排口id")
    private Long drainId;
    /**
     * 排口名称
     */
    @ExcelProperty(value = "排口名称")
    @ApiModelProperty(value = "排口名称")
    private String drainName;
    /**
     * 报警内容
     */
    @ExcelProperty(value = "详情")
    @ApiModelProperty(value = "报警内容")
    private String alarmContent;
    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间")
    private Date reportTime;
    /**
     * 确认时间
     */
    @ExcelProperty(value = "确认时间")
    @ApiModelProperty(value = "确认时间")
    private Date affirmTime;
    /**
     * 是否确认(0否，1是)
     */
    @ExcelProperty(value = "是否确认", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_drain_alarm_confirm")
    @ApiModelProperty(value = "是否确认(0否，1是)")
    private Integer isConfirm;
    /**
     * 信息状态
     * 1:待处置，2：误报，3：处置中：4：已完成
     */
    @ExcelProperty(value = "处置状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_alarm_state")
    @ApiModelProperty(value = "状态 1:待处置，2：误报，3：处置中：4：已完成")
    private Long state;
    /**
     * 创建时间
     */
    @ExcelProperty(value = "上报时间")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
}
