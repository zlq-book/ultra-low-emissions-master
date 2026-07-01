package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 企业问题对象
 *
 * @author cdl
 * @date 2024-06-10
 */
@Data
@Accessors(chain = true)
@TableName("company_rectification_records")
public class CompanyRectificationRecords extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * problemId
     */
    private Long problemId;

    /**
     * specialId
     */
    private Long specialId;

    /**
     * 整改措施
     */
    private String rectificationMeasures;

    /**
     * 整改状态
     */
    private String rectificationStatus;

    /**
     * 整改时间
     */
    private Date rectificationTime;

    /**
     * 现场图片
     */
    private String rectificationPic;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
