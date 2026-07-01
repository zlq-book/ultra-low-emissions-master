package com.park.common.constant;

/**
 * 系统配置常量信息
 *
 * @author park
 */
public interface SysConfigConstants {

    /**
     * 默认报警值最小值后缀
     */
    String ALARM_SETTING_MIN_SUFFIX = ".min";
    /**
     * 默认报警值最大值后缀
     */
    String ALARM_SETTING_MAX_SUFFIX = ".max";
    /**
     * 雨水管网监控设备默认报警值-前缀
     */
    String ALARM_SETTING_RAIN_PIPELINE_MONITORING_PREFIX = "alarm-setting.rain-pipeline-monitoring.";
    /**
     * 雨排口控制设备默认报警值-前缀
     */
    String ALARM_SETTING_RAIN_DRAIN_CONTROL_PREFIX = "alarm-setting.rain-drain-control.";
    /**
     * 污水管网监控设备默认报警值-前缀
     */
    String ALARM_SETTING_SEWER_PIPELINE_MONITORING_PREFIX = "alarm-setting.sewer-pipeline-monitoring.";
    /**
     * 水质监控设备默认报警值-前缀
     */
    String ALARM_SETTING_WATER_QUALITY_MONITORING_PREFIX = "alarm-setting.water-quality-monitoring.";
    /**
     * 废水标排口设备默认报警值-前缀
     */
    String ALARM_SETTING_FSBPK_PREFIX = "alarm-setting.fsbpk.";



    /**
     * 企业水平衡比合理范围默认值-最小值
     */
    String ALARM_SETTING_WATER_BALANCE_MIN = "company.water-balance.min";
    /**
     * 企业水平衡比合理范围默认值-最大值
     */
    String ALARM_SETTING_WATER_BALANCE_MAX = "company.water-balance.max";

    /**
     * 巡检点位距离限制
     */
    String PATROL_POINT_DISTANCE = "patrol.point.distance";

    /**
     * 问题上报异常频发点位默认值
     */
    String PROBLEM_REPORT_COUNT = "problem-report.count.value";
    /**
     * 设备告警异常频发点位默认值
     */
    String ALARM_COUNT = "alarm.count.value";
    /**
     * 设备告警正常间隔时间
     */
    String ALARM_NORMAL_INTERVAL_VALUE = "alarm.normal-interval.value";

    /**
     * 天气规则-天气设备序列号
     */
    String ALARM_SETTING_WEATHER_RULE_DEVICE_SERIAL = "alarm-setting.weather-rule.device-serial";
    /**
     * 天气规则-降雨量限值
     */
    String ALARM_SETTING_WEATHER_RULE_RAGA_LIMIT = "alarm-setting.weather-rule.raga-limit";

    /**
     * 雨水预警规则_雨天水位电导率_连续时间
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_DURATION = "alarm-setting.water-rule.rain-wale-ec.duration";
    /**
     * 雨水预警规则_雨天水位电导率_液位限值
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_WALE_LIMIT = "alarm-setting.water-rule.rain-wale-ec.wale-limit";
    /**
     * 雨水预警规则_雨天水位电导率_电导率限值
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_EC_LIMIT = "alarm-setting.water-rule.rain-wale-ec.ec-limit";

    /**
     * 雨水预警规则_晴天水位电导率_连续时间
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_DURATION = "alarm-setting.water-rule.sunny-wale-ec.duration";
    /**
     * 雨水预警规则_晴天水位电导率_液位限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_WALE_LIMIT = "alarm-setting.water-rule.sunny-wale-ec.wale-limit";
    /**
     * 雨水预警规则_晴天水位电导率_电导率限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_EC_LIMIT = "alarm-setting.water-rule.sunny-wale-ec.ec-limit";

    /**
     * 雨水预警规则-晴天净水水位电导率连续时间
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_DURATION = "alarm-setting.water-rule.sunny-clean-wale-ec.duration";
    /**
     * 雨水预警规则-晴天净水水位电导率液位限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_WALE_LIMIT = "alarm-setting.water-rule.sunny-clean-wale-ec.wale-limit";
    /**
     * 雨水预警规则-晴天净水水位电导率电导率限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_EC_LIMIT = "alarm-setting.water-rule.sunny-clean-wale-ec.ec-limit";

    /**
     * 雨水预警规则_雨天水位酸碱度_连续时间
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_DURATION = "alarm-setting.water-rule.rain-wale-ph.duration";
    /**
     * 雨水预警规则_雨天水位酸碱度_液位限值
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_WALE_LIMIT = "alarm-setting.water-rule.rain-wale-ph.wale-limit";
    /**
     * 雨水预警规则_雨天水位酸碱度_酸碱度限值最小值
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_PH_LIMIT_MIN = "alarm-setting.water-rule.rain-wale-ph.ph-limit.min";
    /**
     * 雨水预警规则_雨天水位酸碱度_酸碱度限值最大值
     */
    String ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_PH_LIMIT_MAX = "alarm-setting.water-rule.rain-wale-ph.ph-limit.max";

    /**
     * 雨水预警规则_晴天水位酸碱度_连续时间
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_DURATION = "alarm-setting.water-rule.sunny-wale-ph.duration";
    /**
     * 雨水预警规则_晴天水位酸碱度_液位限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_WALE_LIMIT = "alarm-setting.water-rule.sunny-wale-ph.wale-limit";
    /**
     * 雨水预警规则_晴天水位酸碱度_酸碱度限值最小值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_PH_LIMIT_MIN = "alarm-setting.water-rule.sunny-wale-ph.ph-limit.min";
    /**
     * 雨水预警规则_晴天水位酸碱度_酸碱度限值最大值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_PH_LIMIT_MAX = "alarm-setting.water-rule.sunny-wale-ph.ph-limit.max";

    /**
     * 雨水预警规则_晴天净水水位酸碱度_连续时间
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_DURATION = "alarm-setting.water-rule.sunny-clean-wale-ph.duration";
    /**
     * 雨水预警规则_晴天净水水位酸碱度_液位限值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_WALE_LIMIT = "alarm-setting.water-rule.sunny-clean-wale-ph.wale-limit";
    /**
     * 雨水预警规则_晴天净水水位酸碱度_酸碱度限值最小值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_PH_LIMIT_MIN = "alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.min";
    /**
     * 雨水预警规则_晴天净水水位酸碱度_酸碱度限值最大值
     */
    String ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_PH_LIMIT_MAX = "alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.max";

    /**
     * 雨水预警规则-晴天水位连续时间
     */
    String ALARM_SETTING_WATER_RULE_WATER_DURATION = "alarm-setting.water-rule.water.duration";
    /**
     * 雨水预警规则-晴天水位液位限值
     */
    String ALARM_SETTING_WATER_RULE_WATER_WALE_LIMIT = "alarm-setting.water-rule.water.wale-limit";

    /**
     * 污水预警规则_污水基础流量判断最近晴天天数
     */
    String ALARM_SETTING_SEWAGE_RULE_BASE_FLOW_SUNNY_DAY = "alarm-setting.sewage-rule.base-flow-sunny-day";
    /**
     * 污水预警规则_默认基础流量
     */
    String ALARM_SETTING_SEWAGE_RULE_DEFAULT_BASE_FLOW = "alarm-setting.sewage-rule.default-base-flow";
    /**
     * 污水预警规则_报警值
     */
    String ALARM_SETTING_SEWAGE_RULE_ALARM_VALUE = "alarm-setting.sewage-rule.alarm-value";

    /**
     * 管迈环境设备数据转发-开关
     */
    String DEVICE_GMHJ_DATA_FORWARD_SWITCH = "device-gmhj.data-forward.switch";



    /**
     * 污水零直排-智慧河道-埭溪设备默认报警值-前缀
     */
    String ALARM_SETTING_RIVER_COURSE_PREFIX = "alarm-setting.river-course.";


    /**
     * 污水零直排-雨水管控-埭溪设备默认报警值-前缀
     */
    String ALARM_SETTING_RAIN_PREFIX = "alarm-setting.Rain.";
}
