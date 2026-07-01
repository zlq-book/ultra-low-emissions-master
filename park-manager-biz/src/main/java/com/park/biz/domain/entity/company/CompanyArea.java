package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName CompanyArea
 * @Description 企业区域实体类
 * @Author fanxq
 * @Date 2023/10/12 15:27
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("company_area")
public class CompanyArea {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 区域名称
     */
    private String areaName;
    /**
     * 区域范围
     */
    private String areaRange;
    /**
     * 经度
     */
    private String areaLongitude;
    /**
     * 纬度
     */
    private String areaLatitude;
}
