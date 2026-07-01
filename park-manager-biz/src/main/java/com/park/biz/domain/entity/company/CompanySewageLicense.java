package com.park.biz.domain.entity.company;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业排污许可对象 company_sewage_license
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_sewage_license")
public class CompanySewageLicense extends BaseEntity {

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
    private Date issuanceDate;
    /**
     * 有效期开始时间
     */
    private Date validStartDate;
    /**
     * 有效期结束时间
     */
    private Date validEndDate;
    /**
     * 许可证正本
     */
    private String licenseOriginalFile;
    /**
     * 许可证副本
     */
    private String licenseCopyFile;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
