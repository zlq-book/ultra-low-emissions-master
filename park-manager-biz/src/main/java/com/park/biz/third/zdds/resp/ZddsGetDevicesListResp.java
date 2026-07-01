package com.park.biz.third.zdds.resp;


import com.park.biz.third.gmhj.resp.GmhjQueryBaseFacilityResp;
import lombok.Data;

import java.util.List;

/**
 * @Description: 用户设备-获取设备列表
 * @Author: wanghailin
 * @Date: 2023/5/31
 */
@Data
public class ZddsGetDevicesListResp {

    /**
     * 设备数据
     */
    private List<ZddsGetDevicesResp> dataList;
}
