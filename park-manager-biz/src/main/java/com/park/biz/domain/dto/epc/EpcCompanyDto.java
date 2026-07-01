package com.park.biz.domain.dto.epc;

import lombok.Data;

/**
 * 企业环保码信息
 * @Author: WenWeiJing
 * @Date: 2022/2/25
 */
@Data
public class EpcCompanyDto {

    /**
     * 公司名称
     */
    private String company_name;

    /**
     * 分数
     */
    private Integer fraction;

    /**
     * 年
     */
    private String year;

    /**
     * 月
     */
    private String month;

    /**
     * 日
     */
    private String day;

    /**
     * 分数：日常管理 - 环保管理制度
     */
    private Integer target_1;

    /**
     * 分数：日常管理 - 执法监管
     */
    private Integer target_2;

    /**
     * 分数：日常管理 - 公共投诉
     */
    private Integer target_3;

    /**
     * 分数：综合整治 - “一厂一策”整改累计完成率
     */
    private Integer target_4;

    /**
     * 分数：综合整治 - “一厂一策”整改累计完成率
     */
    private Integer target_5;

    /**
     * 分数：加分项 - 提前完成“一厂一策”整改任务
     */
    private Integer target_6;

    /**
     * 分数：综合整治 - 整改验收
     */
    private Integer target_7;

    /**
     * 挂牌督办。 1为打标 0为不打标
     */
    private Integer type_1;

    /**
     * 发生重大污染事故或重大生态破坏事件。 1为打标 0为不打标
     */
    private Integer type_2;

    /**
     * 生态环境损害。 1为打标 0为不打标
     */
    private Integer type_3;

    /**
     * 企业环境违法行为。 1为打标 0为不打标
     */
    private Integer type_4;

    /**
     * 企业虚假填报行为 （红码持续7天）。 1为打标 0为不打标
     */
    private Integer type_5;

    /**
     * 码名称
     */
    private String environmental_code_name;
}
