package com.park.biz.third.zdds.resp;

import lombok.Data;
import org.apache.poi.ss.formula.functions.T;

import java.util.List;

/**
 * @Description: 分页获取用户设备(不含传感器数据)接口 接收参数
 * @Author: wanghailin
 * @Date: 2023/5/30
 */
@Data
public class ZddsGetDevicesResp {
    /**
     * 添加时间
     */
    private String createDate;

    /**
     * 掉线延时单位（秒）
     */
    private String defaultTimescale;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 编号
     */
    private String deviceNo;

    /**
     * 组id
     */
    private Integer groupId;

    /**
     * id
     */
    private Integer id;

    /**
     * 图标
     */
    private String iocUrl;


    /**
     * 是否报警 0 和 “”表示未报警，1 报警
     */
    private String isAlarms;

    /**
     * 是否已删除 0 否 1 是
     */
    private Integer isDelete;

    /**
     * 是否在线 0 否 1 是
     */
    private Integer isLine;

    /**
     * 设备在地图上的纬度
     */
    private String lat;

    /**
     * 协议类型
     */
    private String linktype;

    /**
     * 设备在地图上的经度
     */
    private String lng;

    /**
     * 业务数据 获取传感器数据
     */
    private T sensorsList;

}
