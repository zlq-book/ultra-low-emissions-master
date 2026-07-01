package com.park.activiti.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 企业对象 company
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company")
public class MyCompany extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 信用代码
     */
    private String companyCreditCode;
    /**
     * 行业类型
     */
    private String industryType;
    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    private Integer emissionType;
    /**
     * 厂区面积(单位m2)
     */
    private String companyArea;
    /**
     * 所属部门id
     */
    private Long deptId;
    /**
     * 所属部门
     */
    private String deptName;
    /**
     * 管理人员id
     */
    private Long manageUserId;
    /**
     * 管理人员
     */
    private String manageUserName;
    /**
     * 法人
     */
    private String legalPerson;
    /**
     * 注册资本
     */
    private String registeredCapital;
    /**
     * 联系方式
     */
    private String companyPhone;
    /**
     * 图片
     */
    private String companyImg;
    /**
     * 经度
     */
    private String companyLongitude;
    /**
     * 纬度
     */
    private String companyLatitude;
    /**
     * 企业位置
     */
    private String companyPosition;
    /**
     * 通讯地址
     */
    private String companyAddress;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
