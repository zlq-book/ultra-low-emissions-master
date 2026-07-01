package com.park.biz.manager;

import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.park.biz.domain.bo.QrCodeBo;
import com.park.biz.domain.dto.QrImage;
import com.park.common.utils.StringUtils;
import org.springframework.stereotype.Service;


import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/3/25
 * @description：二维码生产
 * @modifiedBy： z
 * @version: 1.0
 */
@Service
public class QrCodeManager {


    /**
     * 将生成的二维码字节流压缩导出
     *
     * @param outputStream
     * @param qrImages
     */
    public void pngZip(OutputStream outputStream, List<QrImage> qrImages) {
        //Zip输出流
        ZipOutputStream zipOutputStream = null;
        try {
            zipOutputStream = new ZipOutputStream(outputStream);
            for (QrImage file : qrImages) {
                ZipEntry zipEntry = new ZipEntry(file.getName() + ".png");
                zipOutputStream.putNextEntry(zipEntry);
                //写数据
                zipOutputStream.write(file.getBytes(), 0, file.getBytes().length);
                zipOutputStream.flush();
            }
            zipOutputStream.flush();
            zipOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 关闭流
            try {
                if (zipOutputStream != null) {
                    zipOutputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public List<QrImage> create(List<QrCodeBo> list) throws FileNotFoundException {
//        QrConfig config = new QrConfig(300, 300);
//        // 设置边距，既二维码和背景之间的边距
//        config.setMargin(3);
//        // 设置前景色，既二维码颜色（青色）
//        config.setForeColor(Color.CYAN);
//        // 设置背景色（灰色）
//        config.setBackColor(Color.GRAY);
        byte[] bytes = null;

        List<QrImage> qrImages = new ArrayList<>();

        QrImage qrImage;
        // 生成二维码到文件，也可以到流
        for (QrCodeBo qrCodeBo : list) {
            //将首列作为二维码内容
            qrImage = new QrImage();
            if (StringUtils.isBlank(qrCodeBo.getValue())) {
                continue;
            }
            //将首列作为二维码内容
            bytes = QrCodeUtil.generatePng(qrCodeBo.getValue(),
                300, 300);
            qrImage.setBytes(bytes);
            if (StringUtils.isNotBlank(qrCodeBo.getName())) {
                qrImage.setName(qrCodeBo.getName());
            } else {
                qrImage.setName("未命名" + System.currentTimeMillis());
            }
            qrImages.add(qrImage);
        }

        return qrImages;
    }
}
