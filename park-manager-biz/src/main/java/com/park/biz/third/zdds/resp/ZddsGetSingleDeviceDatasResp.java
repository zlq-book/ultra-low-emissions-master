package com.park.biz.third.zdds.resp;

import lombok.Data;

/**
 * @Description: 获取单个设备的传感器数据 接收参数
 * @Author: wanghailin
 * @Date: 2023/5/30
 */
@Data
public class ZddsGetSingleDeviceDatasResp {
    /**
     * 小数位
     */
    private String decimalPlacse;

    /**
     * 设备 Id
     */
    private Integer deviceId;

    /**
     * matt 读写标识
     */
    private String flag;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 上报数据心跳包时间
     */
    private String heartbeatDate;

    /**
     * 视频监控地址
     */
    private String hls;

    /**
     * 传感器 Id
     */
    private Integer id;

    /**
     * 图标地址
     */
    private String iocUrl;

    /**
     * 是否报警 0 否 1 是
     */
    private Integer isAlarms;

    /**
     * 是否删除 0 否 1 是
     */
    private Integer isDelete;


    /**
     * 是否在线 0 否 1 是
     */
    private Integer isLine;

    /**
     * 是否添加映射 0 否 1 是
     */
    private Integer isMapping;

    /**
     * 定位数据 纬度
     */
    private String lat;

    /**
     * 视频直播地址
     */
    private String live;

    /**
     * 定位数据 经度
     */
    private String lng;

    /**
     * 关联视频配置 Id
     */
    private Integer openysId;

    /**
     * 显示排序
     */
    private Integer ordernum;

    /**
     * 视频回放地址
     */
    private String replay;

    /**
     * 视频监控地址
     */
    private String rtmp;

    /**
     * 视频 token
     */
    private String accessToken;

    /**
     * 视频 key
     */
    private String appkey;


    /**
     * 视频密钥
     */
    private String secret;

    /**
     * 有效时间
     */
    private String fialtime;


    /**
     * 映射公式
     */
    private String sensorMapping;

    /**
     * 传感器名称
     */
    private String sensorName;

    /**
     * 传感器类型
     */
    private Integer sensorTypeId;


    /**
     * 开关数据
     */
    private String switcher;

    /**
     * tp500 读写标识
     */
    private String tp_flag;

    /**
     * 单位
     */
    private String unit;

    /**
     * 上报数据更新时间
     */
    private String updateDate;

    /**
     * 用户 Id
     */
    private Integer userId;


    /**
     * 值类型 字符串 档位型数据
     */
    private String value;

}
