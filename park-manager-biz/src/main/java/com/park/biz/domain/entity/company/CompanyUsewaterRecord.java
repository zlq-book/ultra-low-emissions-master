package com.park.biz.domain.entity.company;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业用水量对象 company_usewater_record
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_usewater_record")
public class CompanyUsewaterRecord extends BaseEntity {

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
     * 用水来源:1.自来水,2.河道
     */
    private Integer waterSource;
    /**
     * 水量（m³）
     */
    private BigDecimal waterVolume;
    /**
     * 统计月份
     */
    private String recordMonth;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
