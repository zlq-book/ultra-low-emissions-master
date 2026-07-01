package com.park.biz.manager;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.stream.Collectors;

import com.park.biz.domain.bo.drain.*;
import com.park.biz.domain.bo.emission.LowDcsBo;
import com.park.biz.domain.dto.*;
import com.park.biz.domain.vo.drain.RainfallDataVo;
import com.park.biz.domain.vo.emission.LowCemsVo;
import lombok.Data;
import org.influxdb.InfluxDB;
import org.influxdb.dto.Point;
import org.influxdb.dto.Query;
import org.influxdb.dto.QueryResult;
import org.influxdb.impl.InfluxDBResultMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.domain.vo.drain.SensorWarnRecordVo;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.device.SensorDataStatsDateTypeEnum;
import com.park.common.utils.BeanCopyUtils;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/1/11
 * @description：
 * @modifiedBy： z
 * @version: 1.0
 */
@Slf4j
@Service
public class InfluxDbManager {

    private static final String DATABASE_NAME = "zdds_device";//污水零直排 database名称
    private static final String DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @Autowired
    private InfluxDB influxDB;

    public void createDateBase(InfluxDB influxDB) {
        Query query = new Query("CREATE DATABASE " + DATABASE_NAME);
        influxDB.query(query);
    }

    /**
     * 插入数据
     */
    public void insert(SensorDataDto dto) {
        //获取当前时间，并将当前时间时区+8个小时
        Date insertTime = new Date();
        Date d = new Date();
        SimpleDateFormat sbf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            //时间空格处理
            insertTime = sbf.parse(sbf.format(d));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Instant time = LocalDateTimeUtil.of(insertTime).plusHours(8)
            .toInstant(ZoneOffset.of("+8"));
        dto.setTime(time);
        dto.setCreateTime(dto.getCreateTime());
        Point point = Point.measurementByPOJO(dto.getClass()).addFieldsFromPOJO(dto)
            .build();
        influxDB.write(DATABASE_NAME, "autogen", point);
    }

    /**
     * 插入传感器报警记录数据
     */
    public void insertSensorWarnRecord(SensorWarnRecordDto dto) {
//        Instant time = LocalDateTimeUtil.of(dto.getCreateTime()).plusHours(8)
//            .toInstant(ZoneOffset.of("+8"));
//        dto.setTime(time);
        //获取当前时间，并将当前时间时区+8个小时
        Date insertTime = new Date();
        Date d = new Date();
        SimpleDateFormat sbf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            //时间空格处理
            insertTime = sbf.parse(sbf.format(d));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Instant time = LocalDateTimeUtil.of(insertTime).plusHours(8)
            .toInstant(ZoneOffset.of("+8"));
        dto.setTime(time);
        Point point = Point.measurementByPOJO(dto.getClass()).addFieldsFromPOJO(dto)
            .build();
        influxDB.write(DATABASE_NAME, "autogen", point);
    }

    public void insertDCS(DcsDataDto dto) {
        //获取当前时间，并将当前时间时区+8个小时
        Date insertTime = new Date();
        Date d = new Date();
        SimpleDateFormat sbf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            //时间空格处理
            insertTime = sbf.parse(sbf.format(d));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Instant time = LocalDateTimeUtil.of(insertTime).plusHours(8)
            .toInstant(ZoneOffset.of("+8"));
        dto.setTime(time);
        Point point = Point.measurementByPOJO(dto.getClass()).addFieldsFromPOJO(dto)
            .build();
        influxDB.write(DATABASE_NAME, "autogen", point);
    }

    /**
     * 传感器数据列表
     *
     * @param bo
     * @return
     */
    public TableDataInfo<SensorDataVo> dataList(SensorDataListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数量
        Long total = 0L;
        QueryResult countResult = execSql(getCountQuery(bo));
        List<SensorCountDto> countList = resultMapper.toPOJO(countResult, SensorCountDto.class);
        if (countList != null && countList.size() > 0 && countList.get(0) != null) {
            total = Double.valueOf(countList.get(0).getCount()).longValue();
        }
        //查询数据
        QueryResult queryResult = execSql(getListQuery(bo));
        List<SensorDataDto> dataList = resultMapper.toPOJO(queryResult, SensorDataDto.class);
        List<SensorDataVo> voList = BeanCopyUtils.copyListForcglib(dataList, SensorDataVo.class);
        return TableDataInfo.build(voList, total);
    }


    /**
     * 传感器数据列表
     *
     * @param bo
     * @return
     */
    public TableDataInfo<RainfallDataVo> rainfallDataList(SensorDataListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数量
        Long total = 0L;
        QueryResult countResult = execSql(getCountQuery(bo));
        List<SensorCountDto> countList = resultMapper.toPOJO(countResult, SensorCountDto.class);
        if (countList != null && countList.size() > 0 && countList.get(0) != null) {
            total = Double.valueOf(countList.get(0).getCount()).longValue();
        }
        //查询数据
        QueryResult queryResult = execSql(getListQuery(bo));
        List<SensorDataDto> dataList = resultMapper.toPOJO(queryResult, SensorDataDto.class);
        List<RainfallDataVo> voList = BeanCopyUtils.copyListForcglib(dataList, RainfallDataVo.class)
            .stream()
            .map(s -> {
                if(s.getDeviceSerial().equals("78DG580X3A23MSQ6")){
                    s.setDeviceName("园区降雨量监测点位");
                }
                return s;
            }).collect(Collectors.toList());
        return TableDataInfo.build(voList, total);
    }

    /**
     * 传感器数据列表
     *
     * @param bo
     * @return
     */
    public List<SensorDataVo> sensorDataList(SensorDataListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数据
        QueryResult queryResult = execSql(getListQuery(bo));
        List<SensorDataDto> dataList = resultMapper.toPOJO(queryResult, SensorDataDto.class);
        List<SensorDataVo> voList = BeanCopyUtils.copyListForcglib(dataList, SensorDataVo.class);
        return voList;
    }

    /**
     * 报警记录列表
     */
    public TableDataInfo<SensorWarnRecordVo> warnRecordList(SensorWarnRecordListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数量
        Long total = 0L;
        QueryResult countResult = execSql(getWarnRecordCountQuery(bo));
        List<SensorWarnRecordCountDto> countList = resultMapper.toPOJO(countResult, SensorWarnRecordCountDto.class);
        if (countList != null && countList.size() > 0 && countList.get(0) != null) {
            total = Double.valueOf(countList.get(0).getCount()).longValue();
        }
        //查询数据
        QueryResult queryResult = execSql(getWarnRecordListQuery(bo));
        List<SensorWarnRecordDto> dataList = resultMapper.toPOJO(queryResult, SensorWarnRecordDto.class);
        List<SensorWarnRecordVo> voList = BeanCopyUtils.copyListForcglib(dataList, SensorWarnRecordVo.class);
        return TableDataInfo.build(voList, total);
    }

    /**
     * 设备累计流量列表
     *
     * @param deviceId
     * @return
     */
    public List<DeviceTotalFlowDataDto> deviceTotalFlowDataList(Long deviceId) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数据
        QueryResult queryResult = execSql(getDeviceTotalFlowTodayData(deviceId));
        List<DeviceTotalFlowDataDto> dataList = resultMapper.toPOJO(queryResult, DeviceTotalFlowDataDto.class);
        return dataList;
    }

    /**
     * 传感器平均值分组列表
     *
     * @param bo
     * @return
     */
    public List<SensorMeanGroupDataDto> meanGroupDataList(SensorDataListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数据
        QueryResult queryResult = execSql(getMeanGroupQuery(bo));
        List<SensorMeanGroupDataDto> dataList = resultMapper.toPOJO(queryResult, SensorMeanGroupDataDto.class);
        return dataList;
    }

    /**
     * 传感器平均值分组列表（降雨量）
     *
     * @param bo
     * @return
     */
    public List<RainfallMeanGroupDataDto> rainfallMeanGroupDataList(SensorDataListBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        //查询数据
        QueryResult queryResult = execSql(getMeanGroupQuery(bo));
        List<RainfallMeanGroupDataDto> dataList = resultMapper.toPOJO(queryResult, RainfallMeanGroupDataDto.class);
        return dataList;
    }

    /**
     * 查询最新数据
     */
    public SensorDataDto queryLatestData(SensorDataLatestBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        QueryResult queryResult = execSql(getLatestQuery(bo));
        List<SensorDataDto> list = resultMapper.toPOJO(queryResult, SensorDataDto.class);
        if (list != null && list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    /**
     * 查询总数
     */
    public Double querySum(SensorDataStatsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        Double total = 0.0;
        QueryResult queryResult = execSql(getSumQuery(bo));
        List<SensorStatsDto> list = resultMapper.toPOJO(queryResult, SensorStatsDto.class);
        if (list != null && list.size() > 0 && list.get(0) != null) {
            total = Double.valueOf(list.get(0).getValue());
        }
        return total;
    }

    /**
     * 查询最小值
     */
    public Double queryMin(SensorDataStatsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        Double value = 0.0;
        QueryResult queryResult = execSql(getMinQuery(bo));
        List<SensorStatsDto> list = resultMapper.toPOJO(queryResult, SensorStatsDto.class);
        if (list != null && list.size() > 0 && list.get(0) != null) {
            value = Double.valueOf(list.get(0).getValue());
        }
        return value;
    }

    /**
     * 查询最大值
     */
    public Double queryMax(SensorDataStatsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        Double value = 0.0;
        QueryResult queryResult = execSql(getMaxQuery(bo));
        List<SensorStatsDto> list = resultMapper.toPOJO(queryResult, SensorStatsDto.class);
        if (list != null && list.size() > 0 && list.get(0) != null) {
            value = Double.valueOf(list.get(0).getValue());
        }
        return value;
    }

    /**
     * 查询（根据每日数据分组）
     */
    public List<SensorMinMeanDto> queryMinMeanGroupDay(SensorDataStatsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        QueryResult queryResult = execSql(getMinMeanGroupDayQuery(bo));
        return resultMapper.toPOJO(queryResult, SensorMinMeanDto.class);
    }

    public QueryResult execSql(String sql) {
        log.debug(">>>>>>>influxDB执行的SQL>>>>>>" + sql);
        Query query = new Query(sql, DATABASE_NAME);
        return influxDB.query(query);
    }

    public List<DcsDto> queryDcs(LowDcsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        QueryResult queryResult = execSql(getRawDataQuery(bo));
        return resultMapper.toPOJO(queryResult, DcsDto.class);
    }

    private String getRawDataQuery(LowDcsBo bo) {
        StringBuffer sql = new StringBuffer();
        // 对应数据库中 create_time 的格式：yyyy-MM-dd HH:mm:ss
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        String startTimeStr = sdf.format(bo.getSearchStartTime());
        String endTimeStr = sdf.format(bo.getSearchEndTime());

        // 1. 查询字段：明确要求返回 create_time 和 sensor_value
        sql.append("SELECT create_time, sensor_value ");

        // 2. 表名
        sql.append("FROM dcs_history_data ");

        // 3. 过滤条件：去掉了 mn 和 address，只保留时间范围和 alias 类型
        sql.append("WHERE time >= '").append(startTimeStr).append("' ");
        sql.append("AND time <= '").append(endTimeStr).append("' ");

        // 增加 Alias 过滤（例如查询 'CO' 类型的数据）
        if (bo.getAlias() != null) {
            sql.append("AND alias = '").append(bo.getAlias()).append("' ");
        }

        // 4. 排序
        sql.append("ORDER BY time ASC");

        return sql.toString();
    }

    public List<CemsDto> queryCems(LowDcsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        QueryResult queryResult = execSql(getCEMSDataQuery(bo));
        List<CemsDto> pojo = resultMapper.toPOJO(queryResult, CemsDto.class);
        return pojo;
    }

    public List<CemsDto> meanGroupQueryCems(LowDcsBo bo) {
        InfluxDBResultMapper resultMapper = new InfluxDBResultMapper();
        QueryResult queryResult = execSql(getMeanGroupQueryCems(bo));
        List<CemsDto> pojo = resultMapper.toPOJO(queryResult, CemsDto.class);
        return pojo;
    }

    private String getMeanGroupQueryCems(LowDcsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT MEAN(sensor_value) as sensor_value FROM dcs_history_data ");
        sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        if (bo.getPoint() != null) {
            sql.append("AND point = '").append(bo.getPoint()).append("' ");
        }
        // 必须查询所有需要展示的列
        sql.append("AND (\n" +
            "      \"alias\" = 'SO2' OR\n" +
            "      \"alias\" = 'particles' OR\n" +
            "      \"alias\" = 'NOx' OR\n" +
            "      \"alias\" = 'HCL' OR\n" +
            "      \"alias\" = 'CO' OR\n" +
            "      \"alias\" = 'NH3' OR\n" +
            "      \"alias\" = 'O2' OR\n" +
            "      \"alias\" = 'temperature' OR\n" +
            "      \"alias\" = 'pressure' OR\n" +
            "      \"alias\" = 'flow'\n" +
            "  ) ");

        if (3 == bo.getSearchType()) {
            sql.append(" GROUP BY time(1h),alias ");
        } else if(4 == bo.getSearchType()){
            sql.append(" GROUP BY time(1d),alias ");
        } else if(5 == bo.getSearchType()){
            sql.append(" GROUP BY time(1m),alias ");
        }
        sql.append(" order by time ASC  ");
        return sql.toString();
    }

    private String getCEMSDataQuery(LowDcsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT create_time,sensor_value,alias ");
        sql.append("FROM dcs_history_data ");
        sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        if (bo.getPoint() != null) {
            sql.append("AND point = '").append(bo.getPoint()).append("' ");
        }

        // 必须查询所有需要展示的列
        sql.append("AND (\n" +
            "      \"alias\" = 'SO2' OR\n" +
            "      \"alias\" = 'particles' OR\n" +
            "      \"alias\" = 'NOx' OR\n" +
            "      \"alias\" = 'HCL' OR\n" +
            "      \"alias\" = 'CO' OR\n" +
            "      \"alias\" = 'NH3' OR\n" +
            "      \"alias\" = 'O2' OR\n" +
            "      \"alias\" = 'temperature' OR\n" +
            "      \"alias\" = 'pressure' OR\n" +
            "      \"alias\" = 'flow'\n" +
            "  ) ");

        // 6. 排序
        sql.append("ORDER BY time ASC");
        return sql.toString();
    }

    /**
     * 查询列表sql
     *
     * @param bo
     * @return
     */
    private String getListQuery(SensorDataListBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT * FROM drain_sensor_history_data ");
        sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        sql.append(" order by time DESC  ");
        if (bo.getPageNum() != null && bo.getPageSize() != null) {
            Integer startLimit = bo.getPageSize();
            Integer endLimit = (bo.getPageNum() - 1) * bo.getPageSize();
            sql.append(" LIMIT ");
            sql.append(startLimit);
            sql.append(" OFFSET ");
            sql.append(endLimit);
        }
        return sql.toString();
    }

    /**
     * 查询数量sql
     *
     * @param bo
     * @return
     */
    private String getCountQuery(SensorDataListBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT COUNT(timestamp) FROM drain_sensor_history_data ");
        sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        return sql.toString();
    }

    /**
     * 查询报警记录列表sql
     *
     * @param bo
     * @return
     */
    private String getWarnRecordListQuery(SensorWarnRecordListBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT * FROM drain_sensor_warn_record ");
        sql.append(" where 1 = 1 ");
        if (bo.getWarnId() != null) {
            sql.append(" and warn_id = '")
                .append(bo.getWarnId())
                .append("' ");
        }
        sql.append(" order by time DESC  ");
        if (bo.getPageNum() != null && bo.getPageSize() != null) {
            Integer startLimit = bo.getPageSize();
            Integer endLimit = (bo.getPageNum() - 1) * bo.getPageSize();
            sql.append(" LIMIT ");
            sql.append(startLimit);
            sql.append(" OFFSET ");
            sql.append(endLimit);
        }
        return sql.toString();
    }

    /**
     * 查询报警记录数量sql
     *
     * @param bo
     * @return
     */
    private String getWarnRecordCountQuery(SensorWarnRecordListBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT COUNT(timestamp) FROM drain_sensor_warn_record ");
        sql.append(" where 1 = 1 ");
        if (bo.getWarnId() != null) {
            sql.append(" and warn_id = '")
                .append(bo.getWarnId())
                .append("' ");
        }
        return sql.toString();
    }

    /**
     * 查询最新数据sql
     *
     * @param bo
     * @return
     */
    private String getLatestQuery(SensorDataLatestBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT * FROM drain_sensor_history_data ");
        sql.append(" where  1 = 1 ");
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        sql.append(" order by time DESC  LIMIT 1 ");
        return sql.toString();
    }

    /**
     * 查询总数sql
     *
     * @param bo
     * @return
     */
    private String getSumQuery(SensorDataStatsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT SUM(" + bo.getSensorCode() + ") as value FROM drain_sensor_history_data ");
        if (bo.getSearchStartTime() != null && bo.getSearchEndTime() != null) {
            sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        } else {
            sql.append(" where  1 = 1 ");
        }
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        return sql.toString();
    }

    /**
     * 查询最小值sql
     *
     * @param bo
     * @return
     */
    private String getMinQuery(SensorDataStatsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT MIN(" + bo.getSensorCode() + ") as value FROM drain_sensor_history_data ");
        if (bo.getSearchStartTime() != null && bo.getSearchEndTime() != null) {
            sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        } else {
            sql.append(" where  1 = 1 ");
        }
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        return sql.toString();
    }

    /**
     * 查询最大值sql
     *
     * @param bo
     * @return
     */
    private String getMaxQuery(SensorDataStatsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT MAX(" + bo.getSensorCode() + ") as value FROM drain_sensor_history_data ");
        if (bo.getSearchStartTime() != null && bo.getSearchEndTime() != null) {
            sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        } else {
            sql.append(" where  1 = 1 ");
        }
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        return sql.toString();
    }

    /**
     * 查询统计数据sql
     *
     * @param bo
     * @return
     */
    private String getMinMeanGroupDayQuery(SensorDataStatsBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT MIN(" + bo.getSensorCode() + "), MEAN(" + bo.getSensorCode()
            + ")  FROM drain_sensor_history_data ");
        sql.append(" where  1 = 1 ");
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (CollectionUtil.isNotEmpty(bo.getDeviceIdList())) {
            sql.append(" and ( ");
            for (int i = 0; i < bo.getDeviceIdList().size(); i++) {
                Long id = bo.getDeviceIdList().get(i);
                if (i == 0) {
                    sql.append(" device_id = '" + id + "' ");
                } else {
                    sql.append(" OR device_id = '" + id + "' ");
                }
            }
            sql.append(" ) ");
        }
        sql.append(" GROUP BY time(1d) FILL(0) ");
        sql.append(" ORDER BY time DESC ");
        return sql.toString();
    }

    /**
     * 分组查询平均值sql
     *
     * @param bo
     * @return
     */
    private String getMeanGroupQuery(SensorDataListBo bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT MEAN(*) as avg FROM drain_sensor_history_data ");
        sql.append(getTimeRangeSql(bo.getSearchStartTime(), bo.getSearchEndTime()));
        if (bo.getDeviceId() != null) {
            sql.append(" and device_id = '")
                .append(bo.getDeviceId())
                .append("' ");
        }
        if (SensorDataStatsDateTypeEnum.ONE_HOUR.getCode().equals(bo.getStatsDateType())) {
            sql.append(" GROUP BY time(1h) FILL(0) ");
        } else if(SensorDataStatsDateTypeEnum.FOUR_HOUR.getCode().equals(bo.getStatsDateType())){
            sql.append(" GROUP BY time(4h) FILL(0) ");
        } else {
            sql.append(" GROUP BY time(1m) FILL(0) ");
        }
        sql.append(" order by time ASC  ");
        return sql.toString();
    }

    /**
     * 获取当日各累计流量设备列表
     *
     * @param  deviceId
     * @return
     */
    private String getDeviceTotalFlowTodayData(Long deviceId) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT * FROM drain_sensor_history_data ");
        sql.append(getTimeTodayRangeSql(DateUtil.offsetDay(DateUtil.date(), -1), DateUtil.parse(DateUtil.now())));
        if (deviceId != null) {
            sql.append(" and device_id = '")
                .append(deviceId)
                .append("' ");
        }
        sql.append(" order by time ASC  ");
        return sql.toString();
    }


    /**
     * 拼装时间范围sql
     *
     * @param startTime
     * @param endTime
     * @return
     */
    private String getTimeRangeSql(Date startTime, Date endTime) {
        StringBuffer sql = new StringBuffer();
        if (startTime != null && endTime != null) {
            sql.append(" where  time >= '");
            sql.append(DateUtil.format(startTime, DATETIME_FORMAT));
            sql.append("' and  time <= '");
            sql.append(DateUtil.format(endTime, DATETIME_FORMAT));
            sql.append("' ");
        } else {
            //不传递时间默认查询近5小时的数据
            Date date = new Date();
            sql.append(" where time >= '");
            sql.append(DateUtil.format(DateUtil.offsetHour(date, -5), DATETIME_FORMAT));
            sql.append("' and  time <= '");
            sql.append(DateUtil.format(date, DATETIME_FORMAT));
            sql.append("' ");
        }
        return sql.toString();
    }

    /**
     * 拼装时间范围sql(默认一天)
     *
     * @param startTime
     * @param endTime
     * @return
     */
    private String getTimeTodayRangeSql(Date startTime, Date endTime) {
        StringBuffer sql = new StringBuffer();
        if (startTime != null && endTime != null) {
            sql.append(" where  time >= '");
            sql.append(DateUtil.format(startTime, DATETIME_FORMAT));
            sql.append("' and  time <= '");
            sql.append(DateUtil.format(endTime, DATETIME_FORMAT));
            sql.append("' ");
        }
        return sql.toString();
    }
}
