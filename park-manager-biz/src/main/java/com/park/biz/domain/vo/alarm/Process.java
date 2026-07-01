package com.park.biz.domain.vo.alarm;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;


/**
 * 流程节点 alarm_info
 *
 * @author bigtrack
 * @date 2023-12-15
 */
@Data
public class    Process  {


    /**
     *
     */
	private String title;
    /**
     *
     */
    private String pictureUrl;
    /**
     *
     */
    private String describe;
    /**
     *
     */
    private String datetime;

}
