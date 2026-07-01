package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanyWaterBalanceEditBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceListBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceRecordBo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceCalculateVo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceVo;
import com.park.biz.service.company.ICompanyWaterBalanceRecordService;
import com.park.biz.service.company.ICompanyWaterBalanceService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 企业水平衡Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业水平衡控制器", tags = { "企业水平衡监管-水平衡测算" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyWaterBalance")
public class CompanyWaterBalanceController extends BaseController {

    private final ICompanyWaterBalanceService iCompanyWaterBalanceService;
    private final ICompanyWaterBalanceRecordService iCompanyWaterBalanceRecordService;

    /**
     * 查询企业水平衡列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业水平衡列表")
    @PreAuthorize("@ss.hasPermi('biz:companyWaterBalance:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyWaterBalanceCalculateVo> list(CompanyWaterBalanceListBo bo, PageQuery pageQuery) {
        return iCompanyWaterBalanceService.queryPageList(bo, pageQuery);
    }

    /*
     * 查询具体企业水平衡列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo>
     * @exception
     * @date 2023/9/12 14:10
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询具体企业水平衡列表")
    @PreAuthorize("@ss.hasPermi('biz:companyWaterBalance:balanceRecordList')")
    @GetMapping("/balanceRecordList")
    public TableDataInfo<CompanyWaterBalanceRecordVo> balanceRecordList(CompanyWaterBalanceRecordBo bo, PageQuery pageQuery) {
        return iCompanyWaterBalanceRecordService.selectPageCompanyWaterBalanceRecordList(bo, pageQuery);
    }

    /**
     * 获取企业水平衡详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业水平衡详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyWaterBalance:query')")
    @GetMapping("/{companyId}")
    public AjaxResult<CompanyWaterBalanceVo> getInfo(@PathVariable("companyId") Long companyId) {
        return AjaxResult.success(iCompanyWaterBalanceService.queryByCompanyId(companyId));
    }

    /**
     * 修改企业水平衡
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业水平衡")
    @PreAuthorize("@ss.hasPermi('biz:companyWaterBalance:edit')")
    @Log(title = "企业水平衡", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@RequestBody CompanyWaterBalanceEditBo bo) {
        return toAjax(iCompanyWaterBalanceService.updateByBo(bo) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业核算比列表")
    @PreAuthorize("@ss.hasPermi('biz:companyWaterBalance:export')")
    @Log(title = "企业核算比", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyWaterBalanceRecordBo bo, HttpServletResponse response) {
        List<CompanyWaterBalanceRecordVo> list = iCompanyWaterBalanceRecordService.queryCompanyWaterBalanceRecordList(bo);
        ExcelUtil.exportExcel(list, "企业核算比", CompanyWaterBalanceRecordVo.class, response);
    }
}
