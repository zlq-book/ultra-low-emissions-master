package com.park.biz.controller.mobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.mobile.ArchiveListBo;
import com.park.biz.domain.vo.ArchiveVo;
import com.park.biz.manager.ArchiveManager;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "移动端-设施接口", tags = { "移动端-设施接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/archive")
public class MobileArchiveController extends BaseController {

    private final ArchiveManager archiveManager;

    @com.park.common.annotation.Encrypt
    @ApiOperation("设施列表")
    @GetMapping("/list")
    @PreAuthorize("@ss.hasPermi('biz:phone:drain-facility')")
    public TableDataInfo<ArchiveVo> list(@Validated ArchiveListBo bo, PageQuery pageQuery) {
        return archiveManager.archivePageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设施详情")
    @GetMapping("/info")
    public AjaxResult<ArchiveVo> info(@RequestParam("archiveId") Long archiveId,
        @RequestParam("archiveType") Integer archiveType) {
        return AjaxResult.success(archiveManager.archiveInfo(archiveId, archiveType));
    }



    @ApiOperation("设施列表")
    @GetMapping("/listtest")
   // @PreAuthorize("@ss.hasPermi('biz:phone:drain-facility')")
    public TableDataInfo<ArchiveVo> test1(@Validated ArchiveListBo bo, PageQuery pageQuery) {
        return archiveManager.archivePageList(bo, pageQuery);
    }

    @ApiOperation("设施详情")
    @GetMapping("/infotest")
    public AjaxResult<ArchiveVo> test2(@RequestParam("archiveId") Long archiveId,
                                      @RequestParam("archiveType") Integer archiveType) {
        return AjaxResult.success(archiveManager.archiveInfo(archiveId, archiveType));
    }

}
