package com.park.biz.domain.entity.company;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 企业巡查表单对象
 *
 * @author cdl
 * @date 2024-06-05
 */
@Data
@Accessors(chain = true)
@TableName("company_patrol_form")
public class CompanyPatrolForm extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * problemId问题id
     */
    private Long problemId;

    /**
     * companyId
     */
    private Long companyId;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 巡查人签名
     */
    private String inspectorSign;

    /**
     * 企业现场负责人签名
     */
    private String leaderSign;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
