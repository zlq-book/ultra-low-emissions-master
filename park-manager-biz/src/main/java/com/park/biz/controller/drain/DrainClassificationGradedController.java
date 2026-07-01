package com.park.biz.controller.drain;

import com.park.biz.domain.bo.drain.DrainClassificationAlarmBo;
import com.park.biz.domain.bo.drain.DrainClassificationGradedBo;
import com.park.biz.domain.bo.drain.DrainClassificationProblemBo;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.company.CompanyGradedLevelNumVo;
import com.park.biz.domain.vo.drain.DrainClassificationAlarmVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedVo;
import com.park.biz.service.drain.IDrainClassificationGradedService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * @ClassName DrainClassificationGradedController
 * @Description 评价列表控制器
 * @Author fanxq
 * @Date 2024/9/18 10:25
 * @Version 1.0
 */
@Validated
@Api(value = "评价列表控制器", tags = {"排口分级管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainClassificationGraded")
public class DrainClassificationGradedController extends BaseController {

    private final IDrainClassificationGradedService iDrainClassificationGradedService;

    /*
     * 新增排口评价
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/23 14:55
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增排口评价")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationGraded:add')")
    @Log(title = "评价列表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody DrainClassificationGradedBo bo) {
        return toAjax(iDrainClassificationGradedService.insertByBo(bo) ? 1 : 0);
    }

    /*
     * 查询最新排口数据
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>>
     * @exception
     * @date 2024/9/18 10:41
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询最新排口数据")
    @GetMapping("/getDataList")
    public AjaxResult<List<DrainClassificationGradedVo>> getCockpitCompanyTraceability(@Validated DrainClassificationGradedBo bo) {
        List<DrainClassificationGradedVo> list = iDrainClassificationGradedService.queryList(bo);
        return AjaxResult.success(list);
    }

    /*
     * 查询评价列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/18 14:20
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询评价列表")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationGraded:list')")
    @GetMapping("/list")
    public TableDataInfo<DrainClassificationGradedVo> list(@Validated(QueryGroup.class) DrainClassificationGradedBo bo, PageQuery pageQuery) {
        return iDrainClassificationGradedService.queryPageList(bo, pageQuery);
    }

    /*
     * 查询历史评价列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/19 16:05
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询历史评价列表")
    @GetMapping("/historyList")
    public TableDataInfo<DrainClassificationGradedVo> historyList(@Validated(QueryGroup.class) DrainClassificationGradedBo bo, PageQuery pageQuery) {
        return iDrainClassificationGradedService.selectPageDrainClassificationGradedList(bo, pageQuery);
    }

    /*
     * 导出评价列表
     * @author fanxq
     * @param bo
     * @param response
     * @exception
     * @date 2024/9/18 14:20
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出评价列表")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationGraded:export')")
    @Log(title = "评价列表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainClassificationGradedBo bo, HttpServletResponse response) {
        List<DrainClassificationGradedVo> list = iDrainClassificationGradedService.queryList(bo);
        ExcelUtil.exportExcel(list, "评价列表", DrainClassificationGradedVo.class, response);
    }

    /*
     * 导出历史评价列表
     * @author fanxq
     * @param bo
     * @param response
     * @exception
     * @date 2024/9/19 16:27
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出历史评价列表")
    @Log(title = "评价列表", businessType = BusinessType.EXPORT)
    @PostMapping("/historyExport")
    public void historyExport(@Validated DrainClassificationGradedBo bo, HttpServletResponse response) {
        List<DrainClassificationGradedVo> list = iDrainClassificationGradedService.selectDrainClassificationGradedList(bo);
        ExcelUtil.exportExcel(list, "历史评价列表", DrainClassificationGradedVo.class, response);
    }

    /*
     * 查询近30天数据
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>>
     * @exception
     * @date 2024/9/20 15:44
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询近30天数据")
    @GetMapping("/getGradedList30")
    public AjaxResult<List<DrainClassificationGradedVo>> getGradedList30(@Validated DrainClassificationGradedBo bo) {
        List<DrainClassificationGradedVo> list = iDrainClassificationGradedService.getGradedList30(bo.getDrainId());
        return AjaxResult.success(list);
    }

    /*
     * 查询近7天的数据
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>>
     * @exception
     * @date 2024/9/23 16:09
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询近7天数据")
    @GetMapping("/getGradedList7")
    public AjaxResult<List<DrainClassificationGradedVo>> getGradedList7(@Validated DrainClassificationGradedBo bo) {
        List<DrainClassificationGradedVo> list = iDrainClassificationGradedService.getGradedList7(bo.getDrainId());
        return AjaxResult.success(list);
    }
    /*
     * 获取排口分级数量
     * @author fanxq
     * @return com.park.common.core.domain.AjaxResult<java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo>>
     * @exception
     * @date 2024/9/23 15:52
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取排口分级数量")
    @GetMapping("/getDrainGradedNums")
    public AjaxResult<List<DrainClassificationGradedLevelNumVo>> getDrainGradedNums() {
        return AjaxResult.success(iDrainClassificationGradedService.getDrainGradedNums());
    }

    /*
     * 根据id获取排口的得分
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<java.util.List<com.park.biz.domain.vo.cockpit.NameValue>>
     * @exception
     * @date 2024/9/23 16:31
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据id获取排口的得分")
    @GetMapping("/getscore")
    public AjaxResult<List<NameValue>> getscore(@RequestParam(value = "id", required = false) Long id) {
        List<NameValue> map = iDrainClassificationGradedService.getscore(id);
        return AjaxResult.success(map);
    }

    /*
     * 删除评价列表
     * @author fanxq
     * @param drainIds
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/24 16:10
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除评价列表")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationGraded:remove')")
    @Log(title = "评价列表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("排口id串")
                                   @NotEmpty(message = "排口id不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iDrainClassificationGradedService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
