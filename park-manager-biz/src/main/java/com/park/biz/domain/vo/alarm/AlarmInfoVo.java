package com.park.biz.domain.vo.alarm;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.common.core.domain.BaseVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;


/**
 * 告警信息视图对象 alarm_info
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Data
@ApiModel("告警信息视图对象")
@ExcelIgnoreUnannotated
public class AlarmInfoVo extends BaseVo {

	private static final long serialVersionUID = 1L;

    /**
     *
     */
	@ExcelProperty(value = "")
	@ApiModelProperty("")
	private Long id;

    /**
     * 预警名称
     */
    @ExcelProperty(value = "")
    @ApiModelProperty("预警名称")
    private String alarmName;

    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
	@ExcelProperty(value = "设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控")
	@ApiModelProperty("设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控")
	private Integer deviceType;

    /**
     * 设备id
     */
	@ExcelProperty(value = "设备id")
	@ApiModelProperty("设备id")
	private Long deviceId;

    /**
     * 设备名称
     */
	@ExcelProperty(value = "设备名称")
	@ApiModelProperty("设备名称")
	private String deviceName;

    /**
     * 序列号
     */
	@ExcelProperty(value = "序列号")
	@ApiModelProperty("序列号")
	private String serialNumber;

    /**
     * 设备位置
     */
	@ExcelProperty(value = "设备位置")
	@ApiModelProperty("设备位置")
	private String devicePlace;

    /**
     * 传感器名称
     */
	@ExcelProperty(value = "传感器名称")
	@ApiModelProperty("传感器名称")
	private String sensorName;

    /**
     * 报警数值
     */
	@ExcelProperty(value = "报警数值")
	@ApiModelProperty("报警数值")
	private String alarmData;

    /**
     * 报警单位
     */
	@ExcelProperty(value = "报警单位")
	@ApiModelProperty("报警单位")
	private String unit;

    /**
     * 报警内容
     */
	@ExcelProperty(value = "报警内容")
	@ApiModelProperty("报警内容")
	private String alarmContent;

    /**
     * 设备告警次数
     */
	@ExcelProperty(value = "设备告警次数")
	@ApiModelProperty("设备告警次数")
	private Long alarmSize;

    /**
     * 确认时间
     */
	@ExcelProperty(value = "确认时间")
	@ApiModelProperty("确认时间")
	private Date affirmTime;

    /**
     * 最后上报时间
     */
	@ExcelProperty(value = "最后上报时间")
	@ApiModelProperty("最后上报时间")
	private Date lastReportTime;

    /**
     * 流程归档时间
     */
	@ExcelProperty(value = "流程归档时间")
	@ApiModelProperty("流程归档时间")
	private Date filingTime;

    /**
     * 信息状态
1:待处置，2：误报，3：处置中：4：已完成
     */
	@ExcelProperty(value = "信息状态 1:待处置，2：误报，3：处置中：4：已完成 ")
	@ApiModelProperty("信息状态 1:待处置，2：误报，3：处置中：4：已完成 ")
	private Long state;

    /**
     * 点位类型 1:设备,2:问题上报,3:巡检维护,4:系统上报
     */
	@ExcelProperty(value = "点位类型 1:设备,2:问题上报,3:巡检维护,4:系统上报")
	@ApiModelProperty("点位类型 1:设备,2:问题上报,3:巡检维护,4:系统上报")
	private Integer pointType;

    /**
     * 上报时间
     */
	@ExcelProperty(value = "上报时间")
	@ApiModelProperty("上报时间")
	private Date reportTime;

    /**
     * 点位经度
     */
	@ExcelProperty(value = "点位经度")
	@ApiModelProperty("点位经度")
	private Long deviceLongitude;

    /**
     * 点位纬度
     */
	@ExcelProperty(value = "点位纬度")
	@ApiModelProperty("点位纬度")
	private Long deviceLatitude;


    /**
     * 对应的处置信息
     */
    @ExcelProperty(value = "对应的处置信息")
    @ApiModelProperty("对应的处置信息")
    private List<AlarmHandleProcess> handleProcessList;
    /**
     * 对应的处置信息
     */
    @ExcelProperty(value = "对应的处置节点")
    @ApiModelProperty("对应的处置节点")
    private List<Process> processList;


    /**
     * 报警类型统计数量
     */
    @ApiModelProperty("报警类型统计数量")
    private Integer sum;

    /**
     * 用户名称
     */
    @ApiModelProperty("用户名称")
    private String userName;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;
    /**
     * 水平衡统计月份
     */
    @ApiModelProperty(value = "水平衡统计月份")
    private String recordMonth;
    /**
     * 报警照片
     */
    @ApiModelProperty(value = "报警照片")
    private String alarmPhoto;
}
