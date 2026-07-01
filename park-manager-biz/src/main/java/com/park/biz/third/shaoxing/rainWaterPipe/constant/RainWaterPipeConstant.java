package com.park.biz.third.shaoxing.rainWaterPipe.constant;

/**
 * 绍兴黄酒小镇雨水管网 配置常量
 *
 * @author park
 */
public class RainWaterPipeConstant {

	/**
	 * 鉴权-前缀-token
	 */
	public static final String AUTHORIZATION_PREFIX_TOKEN = "Basic ";

	/**
	 * 鉴权-前缀-接口
	 */
	public static final String AUTHORIZATION_PREFIX_API = "Bearer ";

	/**
	 * 鉴权-header入参
	 */
	public static final String HEADER_TLINKAPPID = "tlinkAppId";

	/**
	 * grant_type
	 */
	public static final String GRANT_TYPE_PASSWORD = "password";

	/**
	 * grant_type
	 */
	public static final String GRANT_TYPE_REFRESH_TOKEN = "refresh_token";

	/**
	 * 刷新token时间
	 */
	public static final Integer REFRESH_EXPIRES_IN = 7200;

	/**
	 * 接口-token
	 */
	public static final String API_TOKEN = "/oauth/token";

	/**
	 * 接口-获取设备列表
	 */
	public static final String API_GETDEVICE = "/api/device/getDevices";

	/**
	 * 接口-获取用户设备传感器列表
	 */
	public static final String API_GETDEVICESENSORDATAS = "/api/device/getDeviceSensorDatas";


    /**
     * 接口-设备开关下行控制
     */
    public static final String API_SWITCHERCONTROLLER = "/api/device/switcherController";


}
