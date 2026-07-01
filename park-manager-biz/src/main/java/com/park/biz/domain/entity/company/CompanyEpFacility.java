package com.park.biz.domain.entity.company;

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
 * 企业环保设施对象 company_ep_facility
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_ep_facility")
public class CompanyEpFacility extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 设施名称
     */
    private String facilityName;
    /**
     * 设施类别:1.废气处理设施,2.废水处理设施,3.危/固废仓库
     */
    private Integer facilityType;
    /**
     * 安装位置
     */
    private String facilityLocation;
    /**
     * 主要处理污染物
     */
    private String pollutant;
    /**
     * 经度
     */
    private BigDecimal facilityLongitude;
    /**
     * 纬度
     */
    private BigDecimal facilityLatitude;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    public String getFacilityLocation() {
        if (StrUtil.isNotBlank(facilityLocation)) {
            return facilityLocation;
        }
        if (getFacilityLatitude() != null && getFacilityLongitude() != null) {
            this.facilityLocation = StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE,
                getFacilityLongitude(), getFacilityLatitude());
        } else {
            this.facilityLocation = "无";
        }
        return facilityLocation;
    }

}
