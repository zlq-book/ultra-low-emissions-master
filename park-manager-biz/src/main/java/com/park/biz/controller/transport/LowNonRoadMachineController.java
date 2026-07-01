package com.park.biz.controller.transport;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.biz.domain.bo.transport.LowNonRoadMachineImportBo;
import com.park.biz.domain.vo.transport.LowNonRoadMachineVo;
import com.park.biz.service.transport.ILowNonRoadMachineService;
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
import com.park.common.exception.ServiceException;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.Assert;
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
 * @ClassName LowNonRoadMachineController
 * @Description TODO
 * @Author sly
 * @Date 2026/3/19 9:59
 * @Version 1.0
 */
@Validated
@Api(value = "非道路移动机械控制器", tags = {"非道路移动机械管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/low-non-road-machine")
public class LowNonRoadMachineController extends BaseController {

    private final ILowNonRoadMachineService iLowNonRoadMachineService;

    /**
     * 添加或导入信息
     * @param bo
     * @return
     */

    @com.park.common.annotation.Encrypt
    @ApiOperation("新增非道路移动机械台账信息")
    @Log(title = "非道路移动机械台账信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/add")
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody LowNonRoadMachineBo bo) {
        return toAjax(iLowNonRoadMachineService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 编辑更新非道路移动机械台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改非道路移动机械台账信息")
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "非道路移动机械台账信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/edit")
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody LowNonRoadMachineBo bo) {
        return toAjax(iLowNonRoadMachineService.updateByBo(bo) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询非道路移动机械台账列表")
    @GetMapping("/list")
    public TableDataInfo<LowNonRoadMachineVo> list(@Validated(QueryGroup.class) @ModelAttribute LowNonRoadMachineBo bo, PageQuery pageQuery){
        return iLowNonRoadMachineService.queryPageList(bo, pageQuery,bo.getSearchStartTime(), bo.getSearchEndTime());
    }


    /**
     * 查询非道路移动机械台账列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据Id查询非道路移动机械台账")
    @GetMapping("/{id}")
    public AjaxResult<LowNonRoadMachineVo> getInfo(@ApiParam("主键")
                                              @NotNull(message = "主键不能为空")
                                              @PathVariable("id") Long id) {
        return AjaxResult.success(iLowNonRoadMachineService.queryById(id));
    }

    /**
     * 导出非道路移动机械台账列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出非道路移动机械台账列表")
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "非道路移动机械台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated @ModelAttribute LowNonRoadMachineBo bo, HttpServletResponse response) {
            List<LowNonRoadMachineVo> list = iLowNonRoadMachineService.queryListByDateRange(bo , bo.getSearchStartTime() , bo.getSearchEndTime());
            ExcelUtil.exportExcel(list, "非道路移动机械台账", LowNonRoadMachineVo.class, response);
    }

    /**
     * 修改
     */

    /**
     * 删除非道路移动机械台账信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("批量删除非道路移动机械台账")
    @PreAuthorize("@ss.hasPermi('biz:alarmPlan:remove')")
    @Log(title = "删除非道路移动机械台账", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iLowNonRoadMachineService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }





    @com.park.common.annotation.Encrypt
    @ApiOperation("下载模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "非道路移动机械台账", LowNonRoadMachineImportBo.class, response);
    }



    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "非道路移动机械台账", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<LowNonRoadMachineImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(),LowNonRoadMachineImportBo.class, true);
        List<LowNonRoadMachineBo> list = BeanUtil.copyToList(excelResult.getList(),
            LowNonRoadMachineBo.class);
        list.forEach(bo -> {
            try {
                iLowNonRoadMachineService.insertByBo(bo);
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
