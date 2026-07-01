package com.park.biz.third.gmhj.constant;

/**
 * 管迈环境 配置属性
 *
 * @author park
 */
public class GmhjConstant {

    /**
     * 河长接口-获取设备列表
     */
    public static final String API_QUERY_BASE_FACILITY_LIST = "/gmhj/output/queryBaseFacilityList";

    /**
     * 河长接口-获取设备历史数据
     */
    public static final String API_QUERY_BIZ_MONITOR_LIST = "/gmhj/output/queryBizMonitorList";


    /**
     * 河长接口-获取设备实时视频
     */
    public static final String API_GET_VIODE_ADDRESS = "/gmhj/output/getViodeAddress";


    /**
     * 井下接口-获取井下设备列表
     */
    public static final String API_QUERY_YZ_WELL_FACILITY_LIST = "/gmhj/output/queryYzWellFacilityList";


    /**
     * 井下接口-获取井下设备历史数据
     */
    public static final String API_QUERY_YZ_WELL_DATA_LIST = "/gmhj/output/queryYzWellDataList";


    /**
     * 井下接口-电磁阀控制
     */
    public static final String API_SET_VALVE_STATUS = "/gmhj/output/setValveStatus";

    /**
     * 井下接口-获取阀门信息
     */
    public static final String API_GET_VALVE_STATUS = "/gmhj/output/getValveStatus";


}
