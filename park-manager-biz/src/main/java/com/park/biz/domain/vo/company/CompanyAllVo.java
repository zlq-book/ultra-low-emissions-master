package com.park.biz.domain.vo.company;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业视图对象 company
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业视图对象")
public class CompanyAllVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 企业名称
     */
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 信用代码
     */
    @ApiModelProperty("信用代码")
    private String companyCreditCode;

}
