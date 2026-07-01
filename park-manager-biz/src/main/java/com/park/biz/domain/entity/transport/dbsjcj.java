package com.park.biz.domain.entity.transport;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName dbsjcj
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/18 10:08
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("dbsjcj")
public class dbsjcj {
    private static final long serialVersionUID = 1L;

    private String 编号;

    private String 毛重;

    private String 皮重;

    private String 净重;

    private String 毛重时间;

    private String 皮重时间;

    private String 更新时间;

    private String 车牌号;

    private String 类型;

    private String 公司;
}
