package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @ClassName CompanySelfTest
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/16 16:48
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("company_self_test")
public class CompanySelfTest extends BaseEntity {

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
     * 检测年份
     */
    private Date testYear;
    /**
     * 检测季度
     */
    private Integer testQuarter;
    /**
     * 检测报告
     */
    private String testFile;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
