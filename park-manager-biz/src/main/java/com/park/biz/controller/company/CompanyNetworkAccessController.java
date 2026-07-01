package com.park.biz.controller.company;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.company.CompanyNetworkAccessBo;
import com.park.biz.domain.bo.company.CompanyNetworkAccessImportBo;
import com.park.biz.domain.bo.company.CompanySewageLicenseBo;
import com.park.biz.domain.bo.company.CompanySewageLicenseImportBo;
import com.park.biz.domain.vo.company.CompanyNetworkAccessVo;
import com.park.biz.domain.vo.company.CompanySewageLicenseVo;
import com.park.biz.service.company.ICompanyNetworkAccessService;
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
import com.park.common.excel.ExcelResult;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @ClassName CompanyNetworkAccessController
 * @Description 企业入网证
 * @Author fanxq
 * @Date 2024/7/11 15:13
 * @Version 1.0
 */
@Validated
@Api(value = "企业入网证控制器", tags = { "企业环保档案-入网证" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyNetworkAccess")
public class CompanyNetworkAccessController extends BaseController {

    private final ICompanyNetworkAccessService iCompanyNetworkAccessService;

    /**
     * 查询企业入网证列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业入网证列表")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyNetworkAccessVo> list(@Validated(QueryGroup.class) CompanyNetworkAccessBo bo,
                                                      PageQuery pageQuery) {
        return iCompanyNetworkAccessService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业入网证列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业入网证列表")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:export')")
    @Log(title = "企业入网证", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyNetworkAccessBo bo, HttpServletResponse response) {
        List<CompanyNetworkAccessVo> list = iCompanyNetworkAccessService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业入网证", CompanyNetworkAccessVo.class, response);
    }

    /**
     * 获取企业入网证详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业入网证详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyNetworkAccessVo> getInfo(@ApiParam("主键")
                                                      @NotNull(message = "主键不能为空")
                                                      @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyNetworkAccessService.queryById(id));
    }

    /**
     * 新增企业入网证
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业入网证")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:add')")
    @Log(title = "企业入网证", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyNetworkAccessBo bo) {
        return toAjax(iCompanyNetworkAccessService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业入网证
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业入网证")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:edit')")
    @Log(title = "企业入网证", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyNetworkAccessBo bo) {
        return toAjax(iCompanyNetworkAccessService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业入网证
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业入网证")
    @PreAuthorize("@ss.hasPermi('biz:companyNetworkAccess:remove')")
    @Log(title = "企业入网证", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iCompanyNetworkAccessService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "企业入网证", CompanyNetworkAccessImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "企业排污许可", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyNetworkAccessImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyNetworkAccessImportBo.class, true);
        List<CompanyNetworkAccessBo> list = BeanUtil.copyToList(excelResult.getList(), CompanyNetworkAccessBo.class);
        list.forEach(bo -> {
            try {
                iCompanyNetworkAccessService.insertByBo(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add(e.getMessage());
            }
        });
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success();
    }
}
