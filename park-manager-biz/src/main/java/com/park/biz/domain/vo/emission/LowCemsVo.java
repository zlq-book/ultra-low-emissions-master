package com.park.biz.domain.vo.emission;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @ClassName LowCemsVo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/29 13:59
 * @Version 1.0
 */
@Data
@ApiModel("cems变量视图对象")
@ExcelIgnoreUnannotated
public class LowCemsVo {
    private static final long serialVersionUID = 1L;
    private String createTime;
    private Integer point;
    private BigDecimal so2;
    private BigDecimal particles;
    private BigDecimal nox;
    private BigDecimal hcl;
    private BigDecimal co;
    private BigDecimal nh3;
    private BigDecimal o2;
    private BigDecimal temperature;
    private BigDecimal pressure;
    private BigDecimal flow;
}
