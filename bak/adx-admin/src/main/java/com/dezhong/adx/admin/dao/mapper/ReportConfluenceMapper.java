package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DownDetailCFReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetConfluenceListReq;
import com.dezhong.adx.admin.controller.bean.req.report.MediaReconciliationReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetConfluenceListRes;
import com.dezhong.adx.admin.controller.bean.res.report.MediaReconciliationRes;
import com.dezhong.adx.admin.dao.entity.ReportConfluence;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Created by Szl on 2021/10/24 10:27
 */
public interface ReportConfluenceMapper extends BaseMapper<ReportConfluence> {
    /**
     * 查询 汇总列表
     * @param page GetConfluenceListRes
     * @param req GetConfluenceListReq
     * @return GetConfluenceListRes
     */
    List<GetConfluenceListRes> getConfluenceList(Page<GetConfluenceListRes> page , @Param("req") GetConfluenceListReq req);

    /**
     * 下载汇总明细表
     */
    List<DownDetailListRes> downDetailCFList(@Param("req") DownDetailCFReq req);

    /**
     * 查询媒体结算对账
     * @param req MediaReconciliationReq
     * @return MediaReconciliationRes
     */
    List<MediaReconciliationRes> getMediaReconciliationList(Page<MediaReconciliationRes> page ,
                                                            @Param("req") MediaReconciliationReq req , @Param("channelId") Integer channelId);
}
