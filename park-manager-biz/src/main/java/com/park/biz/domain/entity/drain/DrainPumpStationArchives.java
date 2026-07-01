package com.park.biz.domain.entity.drain;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.constant.PointConstants;
import com.park.common.core.domain.BaseEntity;

import cn.hutool.core.util.StrUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 智慧排水-泵站档案对象 drain_pump_station_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@Accessors(chain = true)
@TableName("drain_pump_station_archives")
public class DrainPumpStationArchives extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 泵站编号
     */
    private String pumpStationSerial;
    /**
     * 泵站名称
     */
    private String pumpStationName;
    /**
     * 泵站类别
     */
    private Long pumpStationType;
    /**
     * 水泵数量
     */
    private Long waterPumpCount;
    /**
     * 水泵型号
     */
    private String waterPumpType;
    /**
     * 经度
     */
    private BigDecimal lon;
    /**
     * 纬度
     */
    private BigDecimal lat;
    /**
     * 位置名称
     */
    private String locationName;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    public String getLocationName() {
        if (StrUtil.isNotBlank(locationName)) {
            return locationName;
        }
        if (getLon() != null && getLat() != null) {
            this.locationName = StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE,
                getLon(), getLat());
        } else {
            this.locationName = "无";
        }
        return locationName;
    }

}
