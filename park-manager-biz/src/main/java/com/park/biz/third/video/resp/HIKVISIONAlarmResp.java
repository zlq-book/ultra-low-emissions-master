package com.park.biz.third.video.resp;

import lombok.Data;

import java.util.List;

/**
 * @ClassName HIKVISIONAlarmResp
 * @Description 海康报警信息
 * @Author fanxq
 * @Date 2024/12/4 15:49
 * @Version 1.0
 */
@Data
public class HIKVISIONAlarmResp {
    /**
     * 报警ID
     */
    private String alarmId;
    /**
     * 报警标题
     */
    private String alarmTitle;
    /**
     * 报警类型名称
     */
    private String alarmTypeName;
    /**
     * 报警时间
     */
    private String alarmTime;
    /**
     * 报警状态(0待研判,1待反馈,2已完成)
     */
    private Integer alarmStatus;
    /**
     * 设备编码
     */
    private String deviceId;
    /**
     * 监控点编码
     */
    private String cameraId;
    /**
     * 经度
     */
    private String longitude;
    /**
     * 纬度
     */
    private String latitude;
    /**
     * 地点
     */
    private String location;
    /**
     * 图片列表
     */
    private List<String> imageUrlList;
}
