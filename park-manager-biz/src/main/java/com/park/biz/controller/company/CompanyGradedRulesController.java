package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanyGradedRulesBo;
import com.park.biz.domain.vo.company.CompanyGradedRulesSummaryVo;
import com.park.biz.domain.vo.company.CompanyGradedRulesVo;
import com.park.biz.service.company.ICompanyGradedRulesService;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * 企业Controller
 *
 * @author cdl
 * @date 2024-05-24
 */
@Validated
@Api(value = "企业评级规则控制器", tags = { "企业分级管理-评分规则"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyGradedRules")
public class CompanyGradedRulesController extends BaseController {

    private final ICompanyGradedRulesService iCompanyGradedRulesService;

    /**
     * 查询企业评级规则列表
     */
//    @com.park.common.annotation.Encrypt
//    @ApiOperation("查询企业评级规则列表")
//    @GetMapping("/list")
//    public TableDataInfo<CompanyGradedRulesSummaryVo> list(@Validated(QueryGroup.class) CompanyGradedRulesBo bo, PageQuery pageQuery) {
//        return iCompanyGradedRulesService.queryPageList(bo, pageQuery);
//    }

    /**
     * 获取全部企业评级规则
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业评级规则")
    @GetMapping("/all")
    public AjaxResult<List<CompanyGradedRulesSummaryVo>> all() {
        return AjaxResult.success(iCompanyGradedRulesService.all());
    }

    /**
     * 新增企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业评级规则")
    @PreAuthorize("@ss.hasPermi('biz:companyGradedRules:add')")
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody List<CompanyGradedRulesBo> boList) {
        return toAjax(iCompanyGradedRulesService.insertByBo(boList) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业评级规则")
    @PreAuthorize("@ss.hasPermi('biz:companyGradedRules:edit')")
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody List<CompanyGradedRulesSummaryVo> boList) {
        return toAjax(iCompanyGradedRulesService.updateByBo(boList) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业评级规则")
    @PreAuthorize("@ss.hasPermi('biz:companyGradedRules:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyGradedRulesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业评级规则列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanyGradedRulesSummaryVo>> queryList(@Validated(QueryGroup.class) CompanyGradedRulesBo bo) {
        List<CompanyGradedRulesSummaryVo> list = iCompanyGradedRulesService.queryList(bo);
        return AjaxResult.success(list);
    }
}
