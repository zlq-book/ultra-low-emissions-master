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
 * 智慧排水-管网档案对象 drain_pipe_network_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@Accessors(chain = true)
@TableName("drain_pipe_network_archives")
public class DrainPipeNetworkArchives extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 管段ID
     */
    private String pipeSerial;
    /**
     * 管段编号
     */
    private String pipeName;
    /**
     * 管网类型:1.雨水管网,2.污水管网
     */
    private Integer pipeType;
    /**
     * 管径（DN ）
     */
    private BigDecimal pipeDiameter;
    /**
     * 管段长度（m）
     */
    private BigDecimal pipeLength;
    /**
     * 管材
     */
    private String pipeMaterial;
    /**
     * 标高（m）
     */
    private String elevation;
    /**
     * CCTV检测信息
     */
    private String cctvDetectionInformation;
    /**
     * 经度
     */
    private BigDecimal lon;
    /**
     * 纬度
     */
    private BigDecimal lat;
    /**
     * 末端经度
     */
    private BigDecimal lonEnd;
    /**
     * 末端纬度
     */
    private BigDecimal latEnd;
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
        if (getLon() != null && getLat() != null && getLonEnd() != null && getLatEnd() != null) {
            this.locationName = StrUtil.format(PointConstants.MANY_LAT_LON_LOCATION_TEMPLATE,
                getLon(), getLat(), getLonEnd(), getLatEnd());
        } else {
            this.locationName = "无";
        }
        return locationName;
    }

}
