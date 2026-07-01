package com.park.biz.domain.entity.emission;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.biz.domain.dto.DcsDataDto;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @ClassName LowDcs
 * @Description dcs变量实体类
 * @Author fanxq
 * @Date 2026/4/22 10:57
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("low_dcs")
public class LowDcs extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 单元(1.炉前储存单元;2.垃圾焚烧单元;3.烟气净化单元)
     */
    private Integer workUnit;
    /**
     * 类型(1.炉前垃圾给料系统 ;2.焚烧工况;3.炉膛温度;4.炉膛压力、氧含量;5.一次风系统;6.二次风系统;7.余热锅炉系统;8.除尘;9.半干法/干法脱硫脱酸系统;10.湿法脱硫脱酸系统;11.SNCR脱硝;12.SCR脱硝;13.重金属及二噁英类治理;14.非正常工况除臭)
     */
    private Integer type;
    /**
     * 点位(1.1#炉；2.2#炉；3.3#炉；4.4#炉；5.5#炉)
     */
    private Integer point;
    /**
     * 变量名称
     */
    private String sensorName;
    /**
     * 变量代码
     */
    private String sensorCode;
    /**
     * 单位
     */
    private String unit;
    /**
     * 实时内容
     */
    private String sensorValue;
    /**
     * 数据类型(1dcs;2cems)
     */
    private Integer dataType;
    /**
     * 别名
     */
    private String alias;
    /**
     * 上报时间
     */
    private Date reportTime;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

    public static DcsDataDto convertToDcsDataDto(LowDcs data){
        if (data == null) {
            return null;
        }
        DcsDataDto dto = new DcsDataDto();
        dto.setWork_unit(data.getWorkUnit().toString());
        dto.setType(data.getType().toString());
        dto.setPoint(data.getPoint().toString());
        dto.setSensor_name(data.getSensorName());
        dto.setSensor_code(data.getSensorCode());
        dto.setAlias(data.getAlias());
        dto.setUnit(data.getUnit());
        return dto;
    }
}
