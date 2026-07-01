package com.park.biz.controller.sysInfo;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.bo.QrCodeBo;
import com.park.biz.domain.dto.QrImage;
import com.park.biz.manager.QrCodeManager;
import com.park.common.annotation.Encrypt;
import com.park.common.config.ParkSysInfo;
import com.park.common.core.domain.AjaxResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/21
 */
@Api(value = "系统信息", tags = {"系统信息"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/parkSys")
public class ParkSysInfoController {

    private final ParkSysInfo parkSysInfo;
    private final QrCodeManager qrCodeManager;

    /**
     * 系统信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询系统信息")
    @GetMapping("/sysInfo")
    public AjaxResult<ParkSysInfo> config() {

        return AjaxResult.success(parkSysInfo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("批量生产二维码")
    @PostMapping("/utils/qrcode/download")
    public void downloadQrcodeZip(@RequestBody List<QrCodeBo> qrCodeBo, HttpServletResponse response) throws IOException {
        //批量生成二维码
        List<QrImage> qrImages = qrCodeManager.create(qrCodeBo);
        response.setHeader("content-type", "application/octet-stream");
        response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=download.zip");

//        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=download.zip");
        qrCodeManager.pngZip(response.getOutputStream(), qrImages);
    }
}
