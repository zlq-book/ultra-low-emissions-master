package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanyPatrolFormBo;
import com.park.biz.domain.vo.company.CompanyPatrolFormVo;
import com.park.biz.service.company.ICompanyPatrolFormService;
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
import javax.validation.constraints.NotNull;
import java.util.Arrays;
import java.util.List;

/**
 * 企业巡查表单Controller
 *
 * @author cdl
 * @date 2024-05-30
 */
@Validated
@Api(value = "企业巡查表单控制器", tags = { "企业分级管理-表单记录"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyPatrolForm")
public class CompanyPatrolFormController extends BaseController {

    private final ICompanyPatrolFormService iCompanyPatrolFormService;

    /**
     * 查询企业巡查表单列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业巡查表单列表")
    @GetMapping("/list")
    public TableDataInfo<CompanyPatrolFormVo> list(@Validated(QueryGroup.class) CompanyPatrolFormBo bo, PageQuery pageQuery) {
        return iCompanyPatrolFormService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取全部企业巡查表单
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业巡查表单")
    @GetMapping("/all")
    public AjaxResult<List<CompanyPatrolFormVo>> all() {
        return AjaxResult.success(iCompanyPatrolFormService.all());
    }

    /**
     * 获取企业详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业巡查表单详细信息")
//    @PreAuthorize("@ss.hasPermi('biz:CompanyPatrolForm:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyPatrolFormVo> getInfo(@ApiParam("主键")
                                         @NotNull(message = "主键不能为空")
                                         @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyPatrolFormService.queryById(id));
    }

    /**
     * 新增企业巡查表单
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业巡查表单")
    @PreAuthorize("@ss.hasPermi('biz:companyPatrolForm:add')")
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyPatrolFormBo bo) {
        return toAjax(iCompanyPatrolFormService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业巡查表单")
    @PreAuthorize("@ss.hasPermi('biz:companyPatrolForm:edit')")
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyPatrolFormBo bo) {
        return toAjax(iCompanyPatrolFormService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业巡查表单")
    @PreAuthorize("@ss.hasPermi('biz:companyPatrolForm:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyPatrolFormService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业巡查表单列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanyPatrolFormVo>> queryList(@Validated(QueryGroup.class) CompanyPatrolFormBo bo) {
        List<CompanyPatrolFormVo> list = iCompanyPatrolFormService.queryList(bo);
        return AjaxResult.success(list);
    }
}
