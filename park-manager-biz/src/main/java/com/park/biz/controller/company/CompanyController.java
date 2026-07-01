package com.park.biz.controller.company;

import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.bo.company.CompanyImportBo;
import com.park.biz.domain.vo.company.CompanyAllVo;
import com.park.biz.domain.vo.company.CompanyAreaVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.manager.UserManager;
import com.park.biz.service.company.ICompanyService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.excel.ExcelResult;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.poi.ExcelUtil;
import com.park.system.service.ISysDeptService;
import com.park.system.service.ISysUserService;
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
 * 企业Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业控制器", tags = { "企业环保档案-一企一档" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/company")
public class CompanyController extends BaseController {

    private final ICompanyService iCompanyService;
    private final ISysDeptService sysDeptService;
    private final ISysUserService sysUserService;
    private final UserManager userManager;

    /**
     * 查询企业列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业列表")
    @PreAuthorize("@ss.hasPermi('biz:company:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyVo> list(@Validated(QueryGroup.class) CompanyBo bo, PageQuery pageQuery) {
        return iCompanyService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业环保码信息")
    @GetMapping("/hbsInfo/{id}")
    public AjaxResult<CompanyGradedVo> hbsInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyService.hbsInfo(id));
    }

    /**
     * 获取全部企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业")
    @GetMapping("/all")
    public AjaxResult<List<CompanyAllVo>> all() {
        return AjaxResult.success(iCompanyService.all());
    }

    /**
     * 导出企业列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业列表")
    @PreAuthorize("@ss.hasPermi('biz:company:export')")
    @Log(title = "一企一档", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyBo bo, HttpServletResponse response) {
        List<CompanyVo> list = iCompanyService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业", CompanyVo.class, response);
    }

    /**
     * 获取企业详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业详细信息")
//    @PreAuthorize("@ss.hasPermi('biz:company:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyService.queryById(id));
    }

    /**
     * 新增企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业")
    @PreAuthorize("@ss.hasPermi('biz:company:add')")
    @Log(title = "一企一档", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyBo bo) {
        return toAjax(iCompanyService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业")
    @PreAuthorize("@ss.hasPermi('biz:company:edit')")
    @Log(title = "一企一档", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyBo bo) {
        return toAjax(iCompanyService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业")
    @PreAuthorize("@ss.hasPermi('biz:company:remove')")
    @Log(title = "一企一档", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 根据信用码获取企业详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据信用码获取企业详细信息")
    @GetMapping("/infoByCreditCode/{creditCode}")
    public AjaxResult<CompanyVo> infoByCreditCode(@NotNull(message = "信用码不能为空")
    @PathVariable("creditCode") String creditCode) {
        return AjaxResult.success(iCompanyService.queryInfoByCreditCode(creditCode));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "一企一档", CompanyImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "一企一档", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyImportBo.class, true);
        for (int i = 0; i < excelResult.getList().size(); i++) {
            try {
                CompanyImportBo companyImportBo = excelResult.getList().get(i);

                CompanyBo bo = BeanCopyUtils.copy(companyImportBo, CompanyBo.class);
                bo.setCompanyPhone(companyImportBo.getManageUserPhone());

                //获取部门信息
//                SysDept sysDept = sysDeptService.selectDeptByName(companyImportBo.getDeptName());
//                if (sysDept == null) {
//                    throw new ServiceException("部门不存在");
//                }
//                bo.setDeptId(sysDept.getDeptId());
//                bo.setDeptName(sysDept.getDeptName());

                //获取用户信息
//                SysUser sysUser = sysUserService.selectUserByUserName(companyImportBo.getManageUserPhone());
//                if (sysUser == null) {
//                    throw new ServiceException("环保负责人不存在");
//                }
//                boolean isCompanyManager = sysUser.getRoles().stream().anyMatch(role -> {
//                    if (SysRoleEnum.COMPANY_MANAGER.getCode().equals(role.getRoleKey())) {
//                        return true;
//                    }
//                    return false;
//                });
//                if (!isCompanyManager) {
//                    throw new ServiceException("负责人账户不是企业管理员");
//                }
//
//                bo.setManageUserId(sysUser.getUserId());
//                bo.setManageUserName(sysUser.getNickName());
                iCompanyService.insertByBo(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add("第" + (i + 1) + "行数据错误：" + e.getMessage());
            }
        }
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询未绑定的企业管理用户")
    @GetMapping("/unboundCompanyManagerUserList")
    public AjaxResult<List<SysUser>> unboundCompanyManagerUserList(@RequestParam(required = false) Long id) {
        return AjaxResult.success(userManager.unboundCompanyManagerUser(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取当前登录用户企业id")
    @GetMapping("/getLoginUserCompanyId")
    public AjaxResult<Long> getLoginUserCompanyId() {
        return AjaxResult.success(userManager.getLoginUserCompanyId());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业区域")
    @GetMapping("/getAllArea")
    public AjaxResult<List<CompanyAreaVo>> getAllArea() {
        return AjaxResult.success(iCompanyService.getAllArea());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业区域名称")
    @GetMapping("/getAreaNameAll")
    public AjaxResult<List<CompanyAreaVo>> getAreaNameAll() {
        return AjaxResult.success(iCompanyService.getAreaNameAll());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanyVo>> queryList(@Validated(QueryGroup.class) CompanyBo bo) {
        List<CompanyVo> list = iCompanyService.queryList(bo);
        return AjaxResult.success(list);
    }
}
