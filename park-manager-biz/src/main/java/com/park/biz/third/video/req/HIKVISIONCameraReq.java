package com.park.biz.third.video.req;

import lombok.Data;

/**
 * @ClassName HIKVISIONCameraReq
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/6 14:25
 * @Version 1.0
 */
@Data
public class HIKVISIONCameraReq {

    /**
     * 设备通道编号（通用识别码UUID）
     */
    private String cameraIndexCode;
    /**
     * 码流类型(0-主码流,1-子码流)
     */
    private Integer streamType;
    /**
     * 协议类型（rtsp-rtsp协议,rtmp-rtmp协议,hls-hLS协议,ws-Websocket协议）
     */
    private String protocol;
    /**
     * 传输协议（传输层协议），0:UDP1:TCP
     */
    private Integer transmode;
    /**
     * 开始查询时间（ISO8601格式yyyy-MM-dd'T'HH:mm:ss.SSSXXX）
     */
    private String beginTime;
    /**
     * 结束查询时间（ISO8601格式yyyy-MM-dd'T'HH:mm:ss.SSSXXX）
     */
    private String endTime;
    /**
     * 录像存储位置（0-中心存储，1-设备存储）
     */
    private String recordLocation;
}
