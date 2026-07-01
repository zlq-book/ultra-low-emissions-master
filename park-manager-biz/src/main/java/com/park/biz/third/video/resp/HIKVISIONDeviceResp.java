package com.park.biz.third.video.resp;

import lombok.Data;

/**
 * @ClassName HIKVISIONDeviceResp
 * @Description 海康设备
 * @Author fanxq
 * @Date 2024/12/3 15:59
 * @Version 1.0
 */
@Data
public class HIKVISIONDeviceResp {
    /**
     * 编码设备编号（通用识别码UUID）
     */
    private String deviceIndexCode;
    /**
     * 编码设备名称
     */
    private String deviceName;
    /**
     * IP地址
     */
    private String ip;
    /**
     * 端口
     */
    private String port;
    /**
     * 设备序列号
     */
    private String serialNo;
    /**
     * 设备类型
     */
    private String deviceModel;
    /**
     * 设备类型
     */
    private String devClass;
    /**
     * 在线状态，0-不在线，1-在线
     */
    private Integer status;
}
