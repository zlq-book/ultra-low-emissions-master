package com.park.biz.third.video.constant;

/**
 * @ClassName HIKVISIONConstant
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 14:47
 * @Version 1.0
 */
public class HIKVISIONConstant {
    /**
     * 后台访问前缀
     */
    public static final String ARTEMIS_PATH = "/artemis";
    /**
     * 请求实体正文的媒体类型
     */
    public static final String CONTENTTYPE = "application/json";
    /**
     * 1.2.11分页查询站点信息
     */
    public static final String API_STATION = "/api/v1/water/station/queryPageSimple";
    /**
     * 1.2.1分页查询报警
     */
    public static final String API_EVENTQUERYPAGE = "/api/v1/alarm/event/queryPage";
    /**
     * 1.8.2.3根据区域编号获取下级设备通道列表
     */
    public static final String API_CAMERAS = "/api/resource/v1/regions/regionIndexCode/cameras";
    /**
     * 1.8.4.2根据区域编号获取下级编码设备列表
     */
    public static final String API_DEVICE = "/api/api/resource/v1/device/getDeviceByUnitIndexCodeWithPage";
    /**
     * 1.1.2.1获取设备通道预览取流URL
     */
    public static final String API_PREVIEWURLS = "/api/video/v1/cameras/previewURLs";
    /**
     * 1.1.2.2获取设备通道回放取流URL
     */
    public static final String API_PLAYBACKURLS = "/api/video/v1/cameras/playbackURLs";

    public static final String API_BASE64 = "/api/v1/basic/file/previewPic";
}
