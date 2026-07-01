package com.park.biz.controller.company;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;
import org.springframework.web.multipart.MultipartFile;

import com.park.biz.domain.bo.company.CompanyEpFacilityBo;
import com.park.biz.domain.bo.company.CompanyEpFacilityImportBo;
import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.service.company.ICompanyEpFacilityService;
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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 企业环保设施Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业环保设施控制器", tags = { "企业环保档案-环保设施" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyEpFacility")
public class CompanyEpFacilityController extends BaseController {

    private final ICompanyEpFacilityService iCompanyEpFacilityService;

    /**
     * 查询企业环保设施列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业环保设施列表")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyEpFacilityVo> list(@Validated(QueryGroup.class) CompanyEpFacilityBo bo,
        PageQuery pageQuery) {
        return iCompanyEpFacilityService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业环保设施列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业环保设施列表")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:export')")
    @Log(title = "企业环保设施", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyEpFacilityBo bo, HttpServletResponse response) {
        List<CompanyEpFacilityVo> list = iCompanyEpFacilityService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业环保设施", CompanyEpFacilityVo.class, response);
    }

    /**
     * 获取企业环保设施详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业环保设施详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyEpFacilityVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyEpFacilityService.queryById(id));
    }

    /**
     * 新增企业环保设施
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业环保设施")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:add')")
    @Log(title = "企业环保设施", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyEpFacilityBo bo) {
        return toAjax(iCompanyEpFacilityService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业环保设施
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业环保设施")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:edit')")
    @Log(title = "企业环保设施", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyEpFacilityBo bo) {
        return toAjax(iCompanyEpFacilityService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业环保设施
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业环保设施")
    @PreAuthorize("@ss.hasPermi('biz:companyEpFacility:remove')")
    @Log(title = "企业环保设施", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyEpFacilityService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "企业环保设施", CompanyEpFacilityImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "企业环保设施", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyEpFacilityImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyEpFacilityImportBo.class, true);
        List<CompanyEpFacilityBo> list = BeanUtil.copyToList(excelResult.getList(), CompanyEpFacilityBo.class);
        list.forEach(bo -> {
            try {
                iCompanyEpFacilityService.insertByBo(bo);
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
