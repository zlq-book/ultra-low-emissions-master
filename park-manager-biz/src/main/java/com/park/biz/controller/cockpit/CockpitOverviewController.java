package com.park.biz.controller.cockpit;

import com.park.biz.domain.bo.cockpit.CockpitOverviewBo;
import com.park.biz.domain.vo.cockpit.CockpitOverviewVo;
import com.park.biz.service.cockpit.ICockpitOverviewService;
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
 * @ClassName CockpitOverviewController
 * @Description 驾驶舱概况控制器
 * @Author fanxq
 * @Date 2023/10/11 11:08
 * @Version 1.0
 */
@Validated
@Api(value = "驾驶舱概况控制器", tags = {"驾驶舱概况设置"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/cockpitOverview")
public class CockpitOverviewController extends BaseController {

    private final ICockpitOverviewService iCockpitOverviewService;

    /*
     * 查询驾驶舱概况列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.cockpit.CockpitOverviewVo>
     * @exception
     * @date 2023/10/11 11:35
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询驾驶舱概况列表")
//    @PreAuthorize("@ss.hasPermi('biz:cockpitOverview:list')")
    @GetMapping("/list")
    public TableDataInfo<CockpitOverviewVo> list(@Validated(QueryGroup.class) CockpitOverviewBo bo, PageQuery pageQuery) {
        return iCockpitOverviewService.queryPageList(bo, pageQuery);
    }

    /*
     * 获取驾驶舱概况详细信息
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<com.park.biz.domain.vo.cockpit.CockpitOverviewVo>
     * @exception
     * @date 2023/10/11 11:35
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取驾驶舱概况详细信息")
    @PreAuthorize("@ss.hasPermi('biz:cockpitOverview:query')")
    @GetMapping("/{id}")
    public AjaxResult<CockpitOverviewVo> getInfo(@ApiParam("主键")
                                           @NotNull(message = "主键不能为空")
                                           @PathVariable("id") Long id) {
        return AjaxResult.success(iCockpitOverviewService.queryById(id));
    }

    /*
     * 新增驾驶舱概况
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/11 11:35
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增驾驶舱概况")
    @PreAuthorize("@ss.hasPermi('biz:cockpitOverview:add')")
    @Log(title = "驾驶舱概况", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CockpitOverviewBo bo) {
        return toAjax(iCockpitOverviewService.insertByBo(bo) ? 1 : 0);
    }

    /*
     * 修改驾驶舱概况
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/11 11:36
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改驾驶舱概况")
    @PreAuthorize("@ss.hasPermi('biz:cockpitOverview:edit')")
    @Log(title = "驾驶舱概况", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CockpitOverviewBo bo) {
        return toAjax(iCockpitOverviewService.updateByBo(bo) ? 1 : 0);
    }

    /*
     * 删除驾驶舱概况
     * @author fanxq
     * @param ids
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2023/10/11 11:36
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除驾驶舱概况")
    @PreAuthorize("@ss.hasPermi('biz:cockpitOverview:remove')")
    @Log(title = "驾驶舱概况", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iCockpitOverviewService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
