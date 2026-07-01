package com.park.biz.domain.entity.company;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业排水许可对象 company_drain_license
 *
 * @author ruoyi
 * @date 2022-01-16
 */
@Data
@Accessors(chain = true)
@TableName("company_drain_license")
public class CompanyDrainLicense extends BaseEntity {

    private static final long serialVersionUID=1L;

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
     * 许可证编号
     */
    private String licenseNo;
    /**
     * 发证时间
     */
    private String issuanceDate;
    /**
     * 有效期开始时间
     */
    private String validStartDate;
    /**
     * 有效期结束时间
     */
    private String validEndDate;
    /**
     * 排水去向
     */
    private String drainWhere;
    /**
     * 排水量（m³/日）
     */
    private BigDecimal drainSize;
    /**
     * 排水许可证
     */
    private String licenseFile;
    /**
     * 管网平面图
     */
    private String pipeNetworkImg;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
