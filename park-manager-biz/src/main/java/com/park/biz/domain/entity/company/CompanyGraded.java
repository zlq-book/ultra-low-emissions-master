package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import java.util.Date;

/**
 * 企业评级对象 companyGraded
 *
 * @author cdl
 * @date 2024-05-20
 */
@Data
@Accessors(chain = true)
@TableName("company_graded")
public class CompanyGraded extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * companyId
     */
    private Long companyId;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 评价等级
     */
    private Integer ratingLevel;

    /**
     * 总分
     */
    private Integer totalScore;

    /**
     * 专项整治得分
     */
    private Integer specialRectificationScore;

    /**
     * 专项已整改数
     */
    private Integer specialRectifiedNum;

    /**
     * 专项未整改数
     */
    private Integer specialUnrectifiedNum;

    /**
     * 专项总数
     */
    private Integer specialTotalNum;

    /**
     * 问题发现得分
     */
    private Integer problemDiscoveryScore;

    /**
     * 问题已整改数
     */
    private Integer problemRectifiedNum;

    /**
     * 问题未整改数
     */
    private Integer problemUnrectifiedNum;

    /**
     * 问题总数
     */
    private Integer problemTotalNum;

    /**
     * 码持续时间
     */
    private String lastedTime;

    /**
     * 是否历史数据
     */
    private String isHistroy;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
