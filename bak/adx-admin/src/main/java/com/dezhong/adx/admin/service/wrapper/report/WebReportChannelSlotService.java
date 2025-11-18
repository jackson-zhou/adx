package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelRealReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelRealReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelReportRes;
import com.dezhong.adx.admin.dao.entity.WebReportChannelSlot;

/**
 * 记录渠道广告位的真实请求个数。(WebReportChannelSlot)�����ӿ�
 *
 * @author makejava
 * @since 2022-11-04 10:21:38
 */
public interface WebReportChannelSlotService extends IService<WebReportChannelSlot> {

    /**
     * 根据类型标记和时间聚合报表数据。
     * 只能聚合上一个小时的。
     * @param yyyyMMddHH
     * @param
     */
    void groupChannelRealReqReport(String yyyyMMddHH, Integer mark);

    /**
     * 查询渠道真实请求数报表
     * @param reportReq
     * @return
     */
    Page<GetChannelRealReportRes> getChannelRealReportList(GetChannelRealReportReq reportReq);

    /**
     * 下载渠道真实请求数报表。
     * @param reportReq
     * @return
     */
    String downChannelDetailReportList(GetChannelRealReportReq reportReq);

    /**
     * 每分钟合并一次真实请求报表数据。
     * @param yyyyMMddHH
     * @param i
     */
    void groupChannelRealReqReportByMinute(String yyyyMMddHH, int i);
}

