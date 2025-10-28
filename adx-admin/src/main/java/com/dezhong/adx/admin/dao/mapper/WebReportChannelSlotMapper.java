package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelRealReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownChannelRealReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelRealReportRes;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.WebReportChannelSlot;

/**
 * 记录渠道广告位的真实请求个数。(WebReportChannelSlot)
 *
 * @author makejava
 * @since 2022-11-04 10:21:38
 */
public interface WebReportChannelSlotMapper extends BaseMapper<WebReportChannelSlot> {


    /**
     * 查询聚合数据。
     * @param yyyyMMddHH
     * @param mark
     * @return
     */
    List<WebReportChannelSlot> groupData(@Param("groupTime") String yyyyMMddHH, @Param("mark") Integer mark);

    /**
     * 查询聚合上一分钟的数据。
     * @param yyyyMMddHHmm
     * @param mark
     * @return
     */
    List<WebReportChannelSlot> groupDataByMinute(@Param("groupTime") String yyyyMMddHHmm, @Param("mark") Integer mark);
    /**
     * 查询渠道真实请求数据。
     * @param page
     * @param req
     * @return
     */
    List<GetChannelRealReportRes> selectChannelRealReportList(@Param("page") Page<GetChannelRealReportRes> page, @Param("req") GetChannelRealReportReq req);


    /**
     * 下载渠道真实请求数据。
     * @param page
     * @param req
     * @return
     */
    List<DownChannelRealReportRes> downSelectChannelRealReportList(@Param("page") Page<DownChannelRealReportRes> page, @Param("req") GetChannelRealReportReq req);

}

