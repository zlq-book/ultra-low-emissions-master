package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanySelfTestBo;
import com.park.biz.domain.bo.company.CompanyTraceabilityBo;
import com.park.biz.domain.vo.company.CompanySelfTestVo;
import com.park.biz.domain.vo.company.CompanyTraceabilityVo;
import com.park.biz.service.company.ICompanyTraceabilityService;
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

/**
 * @ClassName CompanyTraceabilityController
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/13 14:50
 * @Version 1.0
 */
@Validated
@Api(value = "企业溯源控制器", tags = { "企业溯源" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyTraceability")
public class CompanyTraceabilityController extends BaseController {

    private final ICompanyTraceabilityService iCompanyTraceabilityService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业溯源列表")
    @PreAuthorize("@ss.hasPermi('biz:companyTraceability:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyTraceabilityVo> list(@Validated(QueryGroup.class) CompanyTraceabilityBo bo, PageQuery pageQuery) {
        return iCompanyTraceabilityService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业溯源详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyTraceability:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyTraceabilityVo> getInfo(@ApiParam("主键")
                                                 @NotNull(message = "主键不能为空")
                                                 @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyTraceabilityService.queryById(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业溯源")
    @PreAuthorize("@ss.hasPermi('biz:companyTraceability:add')")
    @Log(title = "企业溯源", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyTraceabilityBo bo) {
        return toAjax(iCompanyTraceabilityService.insertByBo(bo) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业溯源")
    @PreAuthorize("@ss.hasPermi('biz:companyTraceability:edit')")
    @Log(title = "企业溯源", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyTraceabilityBo bo) {
        return toAjax(iCompanyTraceabilityService.updateByBo(bo) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业溯源")
    @PreAuthorize("@ss.hasPermi('biz:companyTraceability:remove')")
    @Log(title = "企业溯源", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iCompanyTraceabilityService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
