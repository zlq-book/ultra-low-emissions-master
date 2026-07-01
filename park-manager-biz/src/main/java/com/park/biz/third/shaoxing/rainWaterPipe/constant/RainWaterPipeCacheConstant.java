package com.park.biz.third.shaoxing.rainWaterPipe.constant;

/**
 * 绍兴黄酒小镇雨水管网 缓存配置key
 *
 * @author whl
 */
public class RainWaterPipeCacheConstant {
    /**
     * 阀门状态-缓存-前缀
     */
    public static final String PIPE_VALVE_STATUS = "valveStatus";

    /**
     * 阀门操作-缓存-前缀
     */
    public static final String PIPE_VALVE_SWITCH = "valveSwitch";

    /**
     * 刷新缓存时间（默认5分钟）
     */
    public static final Integer REFRESH_EXPIRES_IN = 300;
}
