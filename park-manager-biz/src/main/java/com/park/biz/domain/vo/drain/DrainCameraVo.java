package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName DrainCameraVo
 * @Description 监控通道视图对象
 * @Author fanxq
 * @Date 2024/12/17 14:59
 * @Version 1.0
 */
@Data
@ApiModel("监控通道视图对象")
@ExcelIgnoreUnannotated
public class DrainCameraVo {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 设备通道编号（通用识别码UUID）
     */
    @ApiModelProperty(value = "设备通道编号（通用识别码UUID）")
    private String cameraIndexCode;
    /**
     * 设备通道名称
     */
    @ApiModelProperty(value = "设备通道名称")
    private String name;
    /**
     * 所属设备编号（通用识别码UUID）
     */
    @ApiModelProperty(value = "所属设备编号（通用识别码UUID）")
    private String deviceIndexCode;
    /**
     * 经度（WGS84坐标系）
     */
    @ApiModelProperty(value = "经度（WGS84坐标系）")
    private String longitude;
    /**
     * 纬度（WGS84坐标系）
     */
    @ApiModelProperty(value = "纬度（WGS84坐标系）")
    private String latitude;
    /**
     * 设备通道类型(0-枪机,1-半球,2-快球,3-带云台枪机)
     */
    @ApiModelProperty(value = "设备通道类型(0-枪机,1-半球,2-快球,3-带云台枪机)")
    private Integer cameraType;
    /**
     * 设备通道类型说明
     */
    @ApiModelProperty(value = "设备通道类型说明")
    private String cameraTypeName;
    /**
     * 安装位置
     */
    @ApiModelProperty(value = "安装位置")
    private String installPlace;
    /**
     * 通道号
     */
    @ApiModelProperty(value = "通道号")
    private Integer chanNum;
    /**
     * 传输协议（0-UDP，1-TCP)
     */
    @ApiModelProperty(value = "传输协议（0-UDP，1-TCP)")
    private Integer transType;
    /**
     * 传输协议类型说明
     */
    @ApiModelProperty(value = "传输协议类型说明")
    private String transTypeName;
    /**
     * 接入协议
     */
    @ApiModelProperty(value = "接入协议")
    private String treatyType;
    /**
     * 接入协议类型说明
     */
    @ApiModelProperty(value = "接入协议类型说明")
    private String treatyTypeName;
    /**
     * 在线状态（0-不在线，1-在线）
     */
    @ApiModelProperty(value = "在线状态（0-不在线，1-在线）")
    private Integer status;
    /**
     * 状态说明
     */
    @ApiModelProperty(value = "状态说明")
    private String statusName;
}
