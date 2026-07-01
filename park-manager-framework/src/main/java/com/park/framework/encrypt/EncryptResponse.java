package com.park.framework.encrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.park.common.annotation.Encrypt;
import com.park.common.config.EncryptProperties;
import com.park.common.utils.AESUtils;

/**
 * Created by Enzo Cotter on 2022/6/17.
 */
@EnableConfigurationProperties(EncryptProperties.class)
@ControllerAdvice
public class EncryptResponse implements ResponseBodyAdvice<Object> {

    private final ObjectMapper om = new ObjectMapper();

    @Autowired
    EncryptProperties encryptProperties;

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return returnType.hasMethodAnnotation(Encrypt.class);
    }

    @Override
    public Object beforeBodyWrite(Object vo, MethodParameter returnType, MediaType selectedContentType,
        Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request,
        ServerHttpResponse response) {
        try {
            if (vo != null) {
                //生成密钥
                byte[] encrypt = encryptProperties.getKey().getBytes();
                //构建
                byte[] bytes = om.writeValueAsBytes(vo);
                vo =  AESUtils.encrypt(bytes,encrypt);
//                SymmetricCrypto aes = new SymmetricCrypto(SymmetricAlgorithm.AES, encrypt);
//                vo = aes.encrypt(bytes);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return vo;
    }

}
