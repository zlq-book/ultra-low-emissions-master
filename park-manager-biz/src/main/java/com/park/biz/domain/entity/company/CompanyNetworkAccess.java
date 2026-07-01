package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName CompanyNetworkAccess
 * @Description 入网证
 * @Author fanxq
 * @Date 2024/7/10 15:30
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("company_network_access")
public class CompanyNetworkAccess extends BaseEntity {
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
     * 证书编号
     */
    private String licenseNo;
    /**
     * 排放管径
     */
    private String emissionDiameter;
    /**
     * 污水排放量
     */
    private BigDecimal sewageDischarge;
    /**
     * 污水性质
     */
    private String sewageType;
    /**
     * 预处理工艺或设施
     */
    private String technology;
    /**
     * 发证时间
     */
    private Date issuanceDate;
    /**
     * 有效期结束时间
     */
    private Date expirationDate;
    /**
     * 入网证书
     */
    private String networkAccessFile;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
