package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.biz.third.video.resp.HIKVISIONCameraResp;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName DrainCamera
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/4 10:46
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("drain_camera")
public class DrainCamera extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 设备通道编号（通用识别码UUID）
     */
    private String cameraIndexCode;
    /**
     * 设备通道名称
     */
    private String name;
    /**
     * 所属设备编号（通用识别码UUID）
     */
    private String deviceIndexCode;
    /**
     * 经度（WGS84坐标系）
     */
    private String longitude;
    /**
     * 纬度（WGS84坐标系）
     */
    private String latitude;
    /**
     * 设备通道类型(0-枪机,1-半球,2-快球,3-带云台枪机)
     */
    private Integer cameraType;
    /**
     * 设备通道类型说明
     */
    private String cameraTypeName;
    /**
     * 安装位置
     */
    private String installPlace;
    /**
     * 通道号
     */
    private Integer chanNum;
    /**
     * 传输协议（0-UDP，1-TCP)
     */
    private Integer transType;
    /**
     * 传输协议类型说明
     */
    private String transTypeName;
    /**
     * 接入协议
     */
    private String treatyType;
    /**
     * 接入协议类型说明
     */
    private String treatyTypeName;
    /**
     * 在线状态（0-不在线，1-在线）
     */
    private Integer status;
    /**
     * 状态说明
     */
    private String statusName;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    public DrainCamera() {
    }

    public DrainCamera(HIKVISIONCameraResp resp) {
        this.cameraIndexCode = resp.getCameraIndexCode();
        this.name = resp.getName();
        this.deviceIndexCode = resp.getDeviceIndexCode();
        this.longitude = resp.getLongitude();
        this.latitude = resp.getLatitude();
        this.cameraType = resp.getCameraType();
        this.cameraTypeName = resp.getCameraTypeName();
        this.chanNum = resp.getChanNum();
        this.transType = resp.getTransType();
        this.transTypeName = resp.getTransTypeName();
        this.treatyType = resp.getTreatyType();
        this.treatyTypeName = resp.getTreatyTypeName();
        this.status = resp.getStatus();
        this.statusName = resp.getStatusName();
    }
}
