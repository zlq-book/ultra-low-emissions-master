package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 企业生产信息对象 company_product
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_product")
public class CompanyProduct extends BaseEntity {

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
     * 产品名称
     */
    private String productName;
    /**
     * 产线数量
     */
    private Integer productionLineCount;
    /**
     * 生产规模
     */
    private String productionScale;
    /**
     * 原辅材料名称
     */
    private String materialName;
    /**
     * 工艺流程图
     */
    private String flowFile;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
