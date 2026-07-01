package com.park.common.enums;

import com.park.common.enums.device.DeviceTypeEnum;

import lombok.Getter;

/**
 * 点位类型枚举
 */
@Getter
public enum PointTypeEnum {
    ALL(-1, "全部"),
    OTHER(0, "其他"),
    COMPANY(1000, "企业"),
    EP_FACILITY(1100, "企业-环保设施"),
    GW_WATER_ARCHIVE(2001, "档案-管网-雨水管网"),
    GW_SEWAGE_ARCHIVE(2002, "档案-管网-工业污水管网"),
    GW_LIFE_ARCHIVE(2003, "档案-管网-生活污水管网"),
    GW_PRETREATMENT_ARCHIVE(2004, "档案-管网-预处理厂管网"),
    RHPK_ARCHIVE(2100, "档案-入河排口"),
//    YWJ_ARCHIVE(2200, "档案-雨污井"),
    YWJ_RAINWATER_ARCHIVE(2201, "档案-雨污井-雨水井"),
    YWJ_SEWAGE_ARCHIVE(2202, "档案-雨污井-工业污水井"),
    YWJ_SEWAGE_LIFE_ARCHIVE(2203, "档案-雨污井-生活污水井"),
    BZ_ARCHIVE(2300, "档案-泵站"),
    YSGW_MONITOR(3000, "设备-雨水排放监控"),
    YPK_SYSTEM(3100, "设备-雨水自动控制"),
    WSGW_MONITOR(3200, "设备-污水管网监控"),
    HDSZ_MONITOR(3300, "设备-河道水质监控"),
    DEVICE_EXHAUST_GAS(3400, "设备-废气"),
    DEVICE_VOCS(3500, "设备-VOCs"),
    DEVICE_WASTEWATER_STANDARD_OUTLET(3600, "设备-废水标排口"),
    DEVICE_TOTAL_WASTE_WATER_OUTLET(3700, "设备-废水总排口"),
    RHPK_MONITOR(3800, "设备-入河排口监控"),
    DEVICE_BUOY(3900, "浮标站"),
    DEVICE_RIVER(4000, "河道微站"),
    RAIN_MONITOR(4100, "设备-雨水管网监控"),
    AI(4200, "视频AI"),
    WSGW_VIDEO(4300, "污水管网视频"),
    ;

    private final Integer code;
    private final String desc;

    PointTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 根据设备类型获取点位类型
     *
     * @param deviceType
     * @return
     */
    public static Integer getPointTypeByDeviceType(Integer deviceType) {
        Integer pointType = null;
        if (DeviceTypeEnum.PIPE.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.YPK_SYSTEM.getCode();
        } else if (DeviceTypeEnum.RAIN_OUTLET.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.YSGW_MONITOR.getCode();
        } else if (DeviceTypeEnum.Shaoxing_SewagePipe.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.WSGW_MONITOR.getCode();
        } else if (DeviceTypeEnum.ShaoXing_River.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.HDSZ_MONITOR.getCode();
        } else if (DeviceTypeEnum.EXHAUST_GAS.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.DEVICE_EXHAUST_GAS.getCode();
        } else if (DeviceTypeEnum.VOCS.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.DEVICE_VOCS.getCode();
        } else if (DeviceTypeEnum.WASTEWATER_STANDARD_OUTLET.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.DEVICE_WASTEWATER_STANDARD_OUTLET.getCode();
        } else if (DeviceTypeEnum.TOTAL_WASTE_WATER_OUTLET.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.DEVICE_TOTAL_WASTE_WATER_OUTLET.getCode();
        } else if (DeviceTypeEnum.RIVER_DRAIN.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.RHPK_MONITOR.getCode();
        } else if (DeviceTypeEnum.HaiNing_Buoy.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.DEVICE_BUOY.getCode();
        } else if (DeviceTypeEnum.Shaoxing_RainWaterPipe.getCode().equals(deviceType)) {
            pointType = PointTypeEnum.RAIN_MONITOR.getCode();
        }
        return pointType;
    }

    /**
     * 根据点位类型获取设备类型
     */
    public static Integer getDeviceTypeByPointType(Integer pointType) {
        Integer deviceType = null;
        if (PointTypeEnum.YSGW_MONITOR.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.HaiNing_PIPE.getCode();
        } else if (PointTypeEnum.YPK_SYSTEM.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.PIPE.getCode();
        } else if (PointTypeEnum.WSGW_MONITOR.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.JiaPu_SewagePipe.getCode();
        } else if (PointTypeEnum.HDSZ_MONITOR.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.ShaoXing_River.getCode();
        } else if (PointTypeEnum.RHPK_MONITOR.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.RIVER_DRAIN.getCode();
        } else if (PointTypeEnum.DEVICE_EXHAUST_GAS.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.EXHAUST_GAS.getCode();
        } else if (PointTypeEnum.DEVICE_VOCS.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.VOCS.getCode();
        } else if (PointTypeEnum.DEVICE_WASTEWATER_STANDARD_OUTLET.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.WASTEWATER_STANDARD_OUTLET.getCode();
        } else if (PointTypeEnum.DEVICE_TOTAL_WASTE_WATER_OUTLET.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.TOTAL_WASTE_WATER_OUTLET.getCode();
        }else if (PointTypeEnum.DEVICE_BUOY.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.HaiNing_Buoy.getCode();
        }else if (PointTypeEnum.DEVICE_RIVER.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.HaiNing_River.getCode();
        }else if (PointTypeEnum.RAIN_MONITOR.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.JiaPu_RainWaterPipe.getCode();
        }else if (PointTypeEnum.AI.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.JiaPu_Video.getCode();
        }else if (PointTypeEnum.WSGW_VIDEO.getCode().equals(pointType)) {
            deviceType = DeviceTypeEnum.JiaPu_WasteWaterVideo.getCode();
        }
        return deviceType;
    }

    public static String getDesc(Integer code) {
        for (PointTypeEnum value : PointTypeEnum.values()) {
            if(value.code.equals(code)){
                return value.getDesc();
            }
        }
        return null;
    }
}
