package com.park.biz.controller.mobile;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.service.company.ICompanyEpFacilityService;
import com.park.biz.service.company.ICompanyService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "移动端-企业接口", tags = { "移动端-企业接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/company")
public class MobileCompanyController extends BaseController {

    private final ICompanyService iCompanyService;
    private final ICompanyEpFacilityService iCompanyEpFacilityService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业列表")
    @PreAuthorize("@ss.hasPermi('biz:phone:company-env-doc')")
    @GetMapping("/list")
    public TableDataInfo<CompanyVo> list(@Validated(QueryGroup.class) CompanyBo bo, PageQuery pageQuery) {
        return iCompanyService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业详情")
    @GetMapping("/info/{id}")
    public AjaxResult<CompanyVo> info(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyService.info(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业环保设施详情")
    @GetMapping("/epFacility/info/{id}")
    public AjaxResult<CompanyEpFacilityVo> epFacilityInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyEpFacilityService.queryById(id));
    }

}
