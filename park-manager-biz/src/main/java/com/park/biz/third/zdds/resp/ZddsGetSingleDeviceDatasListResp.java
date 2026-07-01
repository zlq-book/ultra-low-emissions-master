package com.park.biz.third.zdds.resp;

import lombok.Data;

import java.util.List;

/**
 * @Description: 获取单个设备的传感器数据 接收参数
 * @Author: wanghailin
 * @Date: 2023/5/30
 */
@Data
public class ZddsGetSingleDeviceDatasListResp {
    /**
     * 传感器数据
     */
    private List<ZddsGetSingleDeviceDatasResp> sensorsList;
}
