package com.park.common.convert;

import org.apache.commons.lang3.time.DateFormatUtils;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.CellData;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.core.convert.Convert;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 时间戳转换
 * @Author: park
 * @Date: 2022/2/24
 */
@Slf4j
public class ExcelTimestampConvert implements Converter<String> {

    @Override
    public Class<String> supportJavaTypeKey() {
        return String.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }

    @Override
    public String convertToJavaData(CellData cellData, ExcelContentProperty contentProperty,
        GlobalConfiguration globalConfiguration) {
        return Convert.toStr(cellData.getData());
    }

    @Override
    public CellData<String> convertToExcelData(String data, ExcelContentProperty contentProperty,
        GlobalConfiguration globalConfiguration) {
        if (StringUtils.isNotNull(data)) {
            String str = Convert.toStr(data);
            String result = DateFormatUtils.format(Long.valueOf(str), DateUtils.YYYY_MM_DD_HH_MM_SS);
            return new CellData<>(result);
        }
        CellData<String> cellData = new CellData<>(data);
        cellData.setType(CellDataTypeEnum.STRING);
        return cellData;
    }

}
