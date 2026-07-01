package com.park.biz.service.emission;

import com.park.biz.domain.bo.emission.LowDcsBo;
import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.entity.emission.LowDcs;
import com.park.biz.domain.vo.emission.LowCemsVo;
import com.park.biz.domain.vo.emission.LowDcsReportVo;
import com.park.biz.domain.vo.emission.LowDcsVo;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.List;

/**
 * @ClassName ILowDcsService
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/22 15:48
 * @Version 1.0
 */
public interface ILowDcsService extends IServicePlus<LowDcs, LowDcsVo>{

    TableDataInfo<LowDcsVo> queryPageList(LowDcsBo bo, PageQuery pageQuery);

    void synBluetronAttributeData();

    void synBluetronCurrentData();

    List<LowDcsReportVo> reportDcsData(List<LowDcsBo> listBo);
    List<LowDcsVo> queryList(LowDcsBo bo);

    List<LowCemsVo> cemsDataList(LowDcsBo bo);

    List<LowDcsReportVo> reportCemsData(LowDcsBo bo);
}
