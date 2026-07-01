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
 * 智慧排水-雨污井档案对象 drain_rain_sewage_well_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@Accessors(chain = true)
@TableName("drain_rain_sewage_well_archives")
public class DrainRainSewageWellArchives extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 窨井ID
     */
    private String wellSerial;
    /**
     * 窨井名称
     */
    private String wellName;
    /**
     * 窨井类别
     */
    private Integer wellType;
    /**
     * 窨井材质
     */
    private String wellMaterial;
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
