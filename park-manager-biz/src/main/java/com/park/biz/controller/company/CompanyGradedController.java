package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanyGradedBo;
import com.park.biz.domain.vo.company.CompanyGradedLevelNumVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.biz.service.company.ICompanyGradedService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import io.swagger.annotations.*;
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
@Api(value = "企业评级控制器", tags = { "企业分级管理-分级列表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyGraded")
public class CompanyGradedController extends BaseController {

    private final ICompanyGradedService icompanyGradedService;

    /**
     * 查询企业列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业评级分页列表")
    @GetMapping("/list")
    public TableDataInfo<CompanyGradedVo> list(@Validated(QueryGroup.class) CompanyGradedBo bo, PageQuery pageQuery) {
        return icompanyGradedService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取全部企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业评级")
    @GetMapping("/all")
    public AjaxResult<List<CompanyGradedVo>> all() {
        return AjaxResult.success(icompanyGradedService.all());
    }

    /**
     * 新增企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业评级")
    @PreAuthorize("@ss.hasPermi('biz:companyGraded:add')")
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyGradedBo bo) {
        return toAjax(icompanyGradedService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业评级")
    @PreAuthorize("@ss.hasPermi('biz:companyGraded:edit')")
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyGradedBo bo) {
        return toAjax(icompanyGradedService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业评级")
    @PreAuthorize("@ss.hasPermi('biz:companyGraded:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(icompanyGradedService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业评级列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanyGradedVo>> queryList(@Validated(QueryGroup.class) CompanyGradedBo bo) {
        List<CompanyGradedVo> list = icompanyGradedService.queryList(bo);
        return AjaxResult.success(list);
    }

    /**
     * 获取企业分级数量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业分级数量")
    @Log(title = "获取企业分级数量", businessType = BusinessType.INSERT)
    @GetMapping("/getCompanyGradedNums")
    public AjaxResult<List<CompanyGradedLevelNumVo>> getCompanyGradedNums() {
        return AjaxResult.success(icompanyGradedService.getCompanyGradedNums());
    }
}
