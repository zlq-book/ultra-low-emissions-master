package com.park.framework.jackson;
import java.io.IOException;
import java.text.DecimalFormat;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

/**
 * Double类型保留两位小数返回处理
 */
public class CustomerDoubleSerializer extends JsonSerializer<Double> {

    /**
     * 提供实例
     */
    public static final CustomerDoubleSerializer INSTANCE = new CustomerDoubleSerializer();


    //原本这里是  ##.00 ,带来的问题是如果数据库数据为0.00返回“ .00 “，改为0.00
    private DecimalFormat df = new DecimalFormat("0.00");
    @Override
    public void serialize(Double arg0, JsonGenerator arg1, SerializerProvider arg2) throws IOException {
        if(arg0 != null) {
            arg1.writeString(df.format(arg0));
        }
    }

}
