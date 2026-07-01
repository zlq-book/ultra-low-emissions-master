package com.park.biz.third.jiapu.henLanYun.constant;

/**
 * 恒蓝云设备
 *
 * @author whl
 */
public class HLYDeviceConstant {


	/**
	 * accessToken
	 */
	public static final String GRANT_TYPE_REFRESH_TOKEN = "accessToken";

	/**
	 * 刷新token时间
	 */
	public static final Integer REFRESH_EXPIRES_IN = 7200;

	/**
	 * 接口-token
	 */
	public static final String API_TOKEN = "/getMyAccessToken";

	/**
	 * 接口-获取设备列表
	 */
	public static final String API_GETDEVICE = "/getMyDevList";

	/**
	 * 接口-获取用户设备传感器列表
	 */
	public static final String API_GETDEVICESENSORDATAS = "/getDevData";
}
