package com.park.biz.domain.vo.drain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象视图对象 drain_device
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@ApiModel("智慧设备-设备返参")
@ExcelIgnoreUnannotated
public class DrainDeviceVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty("主建")
    private Long id;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    @ApiModelProperty("设备名称")
    private String deviceName;
    /**
     * 所属河道
     */
    @ExcelProperty(value = "所属河道")
    @ApiModelProperty("所属河道")
    private String belongRiverCourse;
    /**
     * 目标水质
     */
    @ExcelProperty(value = "目标水质")
    @ApiModelProperty("目标水质")
    private Integer targetWaterQuality;

    /**
     * 设备编号
     */
    @ExcelProperty(value = "设备编号")
    @ApiModelProperty("设备编号")
    private String deviceSerial;

    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    @ExcelProperty(value = "设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控")
    private Integer deviceType;

    /**
     * 传感器名称(多个以,隔开)
     */
    @ApiModelProperty("传感器名称(多个以,隔开)")
    private String sensorNames;

    /**
     * 关联目标名称(多个以,隔开)
     */
    @ApiModelProperty("关联目标名称(多个以,隔开)")
    private String relationName;

    /**
     * 阀门状态:0.关,1.开
     */
    @ApiModelProperty("阀门状态: 0：关  1：开  2：运行中")
    private Integer valveStatus;

    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @ApiModelProperty("经度")
    private BigDecimal lon;

    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @ApiModelProperty("纬度")
    private BigDecimal lat;

    /**
     * 位置名称
     */
    @ExcelProperty(value = "位置名称")
    @ApiModelProperty("位置名称")
    private String locationName;

    /**
     * 设备状态:1.离线,2.正常,3.报警,4.故障
     */
    @ApiModelProperty("设备状态:1.离线,2.正常,3.报警,4.故障")
    private Integer deviceStatus;
    /**
     * 数据上报时间
     */
    @ApiModelProperty("数据上报时间")
    @ExcelProperty(value = "监测时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dataReportTime;
    /**
     * 最后连接时间
     */
    @ApiModelProperty("最后连接时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date activeTime;
    /**
     * 预警开关：0关闭 1开启（默认开启为0）
     */
    @ApiModelProperty("预警开关：1开启 2关闭（默认开启为1)")
    private Integer earlyWarning;

    /**
     * 设备负责人（关联用户id，默认为1 admin用户）
     */
    @ApiModelProperty("设备负责人（关联用户id，默认为1 admin用户）")
    private String deviceDirector;


    /**
     * 水质类别：1类 2类 3类 4类 5类
     */
    @TableField(exist = false)
    private Integer waterCategory;

    /**
     * 水质状态：1:达标 / 0:不达标
     */
    @TableField(exist = false)
    private Integer waterStatus;

    /**
     * 入河排口图片
     */
    @ApiModelProperty("入河排口图片")
    private String picture;

    @ApiModelProperty("传感器列表")
    private List<DrainSensorVo> sensorVoList;

    @ApiModelProperty("关联目标列表")
    private List<DrainDeviceRelationVo> deviceRelationVoList;

    public void setSensorNames(String sensorNames) {
        //判断是否包含 ',园区累计降雨量'
        if(sensorNames != null){
            this.sensorNames = sensorNames.replace(",园区累计降雨量","");
        }
    }
}
