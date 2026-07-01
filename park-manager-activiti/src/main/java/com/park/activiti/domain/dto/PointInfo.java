package com.park.activiti.domain.dto;

import lombok.Data;

/**
 * 问题点位信息
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/30
 */
@Data
public class PointInfo {

    /**
     * 设备号
     */
    private String serialNumber;

    /**
     * 设备位置
     */
    private String place;

    /**
     * 设备类型
     */
    private String type;

    /**
     * 故障上报次数
     */
    private String size;

    public Integer getSizeForInt() {
        if (this.size == null) {
            return null;
        }
        return Integer.valueOf(this.size);
    }
}
