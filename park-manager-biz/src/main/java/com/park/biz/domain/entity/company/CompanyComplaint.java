package com.park.biz.domain.entity.company;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业信访投诉对象 company_complaint
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_complaint")
public class CompanyComplaint extends BaseEntity {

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
     * 污染类型
     */
    private String pollutionType;
    /**
     * 反映内容
     */
    private String complaintContent;
    /**
     * 信访日期
     */
    private Date petitionDate;
    /**
     * 是否回复:0.否,1.是
     */
    private Integer isReply;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
