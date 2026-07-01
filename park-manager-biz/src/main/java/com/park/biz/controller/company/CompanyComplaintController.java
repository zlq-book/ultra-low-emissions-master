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

import com.park.biz.domain.bo.company.CompanyComplaintBo;
import com.park.biz.domain.bo.company.CompanyComplaintImportBo;
import com.park.biz.domain.vo.company.CompanyComplaintVo;
import com.park.biz.service.company.ICompanyComplaintService;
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
 * 企业信访投诉Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业信访投诉控制器", tags = { "企业环保档案-信访投诉" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyComplaint")
public class CompanyComplaintController extends BaseController {

    private final ICompanyComplaintService iCompanyComplaintService;

    /**
     * 查询企业信访投诉列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业信访投诉列表")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyComplaintVo> list(@Validated(QueryGroup.class) CompanyComplaintBo bo,
        PageQuery pageQuery) {
        return iCompanyComplaintService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业信访投诉列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业信访投诉列表")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:export')")
    @Log(title = "企业信访投诉", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyComplaintBo bo, HttpServletResponse response) {
        List<CompanyComplaintVo> list = iCompanyComplaintService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业信访投诉", CompanyComplaintVo.class, response);
    }

    /**
     * 获取企业信访投诉详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业信访投诉详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyComplaintVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyComplaintService.queryById(id));
    }

    /**
     * 新增企业信访投诉
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业信访投诉")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:add')")
    @Log(title = "企业信访投诉", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyComplaintBo bo) {
        return toAjax(iCompanyComplaintService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业信访投诉
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业信访投诉")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:edit')")
    @Log(title = "企业信访投诉", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyComplaintBo bo) {
        return toAjax(iCompanyComplaintService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业信访投诉
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业信访投诉")
    @PreAuthorize("@ss.hasPermi('biz:companyComplaint:remove')")
    @Log(title = "企业信访投诉", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyComplaintService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "企业信访投诉", CompanyComplaintImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "企业信访投诉", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyComplaintImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyComplaintImportBo.class, true);
        List<CompanyComplaintBo> list = BeanUtil.copyToList(excelResult.getList(), CompanyComplaintBo.class);
        list.forEach(bo -> {
            try {
                iCompanyComplaintService.insertByBo(bo);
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
