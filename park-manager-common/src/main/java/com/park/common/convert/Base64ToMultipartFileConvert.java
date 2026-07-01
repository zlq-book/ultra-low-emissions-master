package com.park.common.convert;

import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 *
 * author   : bigtrack
 * date     : 2023/9/7 16:09
 * description: 感谢蚁联
 *
 */
public class Base64ToMultipartFileConvert implements MultipartFile {
    private final String deviceId;
    private final byte[] fileContent;
    private final String suffix;
    private final String contentType;



    public Base64ToMultipartFileConvert(String deviceId, String data, String suffix, String contentType) {
        this.deviceId = deviceId;
        this.suffix = suffix;
        this.contentType = contentType;
        this.fileContent = Base64.getDecoder().decode(data.getBytes(StandardCharsets.UTF_8));
    }


    @Override
    public String getContentType() {
        return contentType;
    }

    @Override
    public boolean isEmpty() {
        return fileContent == null || fileContent.length == 0;
    }

    @Override
    public long getSize() {
        return fileContent.length;
    }

    @Override
    public byte[] getBytes() throws IOException {
        return fileContent;
    }

    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(fileContent);
    }

    @Override
    public void transferTo(File dest) throws IOException, IllegalStateException {

    }

    @Override
    public String getName() {
        return "river_drain_" + this.deviceId;
    }

    @Override
    public String getOriginalFilename() {
        return this.deviceId + System.currentTimeMillis() + "." + suffix;
    }

}

