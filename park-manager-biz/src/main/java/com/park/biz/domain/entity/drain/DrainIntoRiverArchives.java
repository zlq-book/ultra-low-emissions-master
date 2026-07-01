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
 * 智慧排水-入河排口档案对象 drain_into_river_archives
 *
 * @author ruoyi
 * @date 2022-01-20
 */
@Data
@Accessors(chain = true)
@TableName("drain_into_river_archives")
public class DrainIntoRiverArchives extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 排口编号
     */
    private String drainSerial;
    /**
     * 排口名称
     */
    private String drainName;
    /**
     * 排放企业
     */
    private String drainCompany;
    /**
     * 排放企业ID
     */
    private Long drainCompanyId;
    /**
     * 排口类型:1.雨水排口,2.污水排口
     */
    private Integer drainType;
    /**
     * 排口位置
     */
    private String drainLocation;
    /**
     * 排入水体名称
     */
    private String drainRiverName;
    /**
     * 排放方式
     */
    private Integer drainEmissionType;
    /**
     * 河道河长
     */
    private String riverLength;
    /**
     * 河长联系方式
     */
    private String riverManagerPhone;
    /**
     * 入河方式
     */
    private Integer intoRiverType;
    /**
     * 排口照片
     */
    private String drainPhoto;
    /**
     * 监控状态
     */
    private Integer monitorType;
    /**
     * 经度
     */
    private BigDecimal lon;
    /**
     * 纬度
     */
    private BigDecimal lat;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

    public String getDrainLocation() {
        if (StrUtil.isNotBlank(drainLocation)) {
            return drainLocation;
        }
        if (getLon() != null && getLat() != null) {
            this.drainLocation = StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE,
                getLon(), getLat());
        } else {
            this.drainLocation = "无";
        }
        return drainLocation;
    }

}
