package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanySelfTestBo;
import com.park.biz.domain.vo.company.CompanySelfTestVo;
import com.park.biz.service.company.ICompanySelfTestService;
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
 * @ClassName CompanySelfTestController
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/17 14:28
 * @Version 1.0
 */
@Validated
@Api(value = "企业自行检测控制器", tags = { "企业环保档案-自行检测" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companySelfTest")
public class CompanySelfTestController extends BaseController {

    private final ICompanySelfTestService iCompanySelfTestService;

    /*
     * 查询企业自行检测列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.company.CompanySelfTestVo>
     * @exception
     * @date 2024/5/17 14:34
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业自行检测列表")
    @PreAuthorize("@ss.hasPermi('biz:companySelfTest:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanySelfTestVo> list(@Validated(QueryGroup.class) CompanySelfTestBo bo,
                                                 PageQuery pageQuery) {
        return iCompanySelfTestService.queryPageList(bo, pageQuery);
    }

    /*
     * 获取企业自行检测详细信息
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<com.park.biz.domain.vo.company.CompanySelfTestVo>
     * @exception
     * @date 2024/5/17 15:01
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业自行检测详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companySelfTest:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanySelfTestVo> getInfo(@ApiParam("主键")
                                                      @NotNull(message = "主键不能为空")
                                                      @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanySelfTestService.queryById(id));
    }

    /*
     * 新增企业自行检测
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/5/17 15:01
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业自行检测")
    @PreAuthorize("@ss.hasPermi('biz:companySelfTest:add')")
    @Log(title = "自行检测", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanySelfTestBo bo) {
        return toAjax(iCompanySelfTestService.insertByBo(bo) ? 1 : 0);
    }

    /*
     * 修改企业自行检测
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/5/17 15:01
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业自行检测")
    @PreAuthorize("@ss.hasPermi('biz:companySelfTest:edit')")
    @Log(title = "自行检测", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanySelfTestBo bo) {
        return toAjax(iCompanySelfTestService.updateByBo(bo) ? 1 : 0);
    }

    /*
     * 删除企业自行检测
     * @author fanxq
     * @param ids
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/5/17 15:02
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业自行检测")
    @PreAuthorize("@ss.hasPermi('biz:companySelfTest:remove')")
    @Log(title = "自行检测", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iCompanySelfTestService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
