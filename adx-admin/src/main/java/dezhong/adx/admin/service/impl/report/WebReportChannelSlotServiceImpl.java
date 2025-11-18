package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelRealReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownChannelRealReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelRealReportRes;
import com.dezhong.adx.admin.dao.entity.WebReportChannelSlot;
import com.dezhong.adx.admin.dao.mapper.WebReportChannelSlotMapper;
import com.dezhong.adx.admin.service.wrapper.report.WebReportChannelSlotService;
import com.dezhong.adx.admin.util.CSVUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 记录渠道广告位的真实请求个数。(WebReportChannelSlot)
 *
 * @author makejava
 * @since 2022-11-04 10:21:38
 */
@Service
public class WebReportChannelSlotServiceImpl extends ServiceImpl<WebReportChannelSlotMapper, WebReportChannelSlot> implements WebReportChannelSlotService {

    @Resource
    private WebReportChannelSlotMapper webReportChannelSlotMapper;
    @Override
    @Transactional                    // mark  0 未合并 1 已合并
    public void groupChannelRealReqReport(String yyyyMMddHH, Integer mark) {
        // 查询并聚合数据。
        List<WebReportChannelSlot> list = webReportChannelSlotMapper.groupData(yyyyMMddHH,mark);
        // 删除数据。
        webReportChannelSlotMapper.delete(new QueryWrapper<WebReportChannelSlot>().lambda()
                .le(WebReportChannelSlot::getTimeHour,yyyyMMddHH).eq(WebReportChannelSlot::getMark,mark));
        // 插入数据。
        saveBatch(list);
    }

    @Override
    public Page<GetChannelRealReportRes> getChannelRealReportList(GetChannelRealReportReq req) {
        Page<GetChannelRealReportRes> page = req.getPage(new Page<>(), "reqSmt");
        List<GetChannelRealReportRes> list = webReportChannelSlotMapper.selectChannelRealReportList(page,req);
        return page.setRecords(list);
    }

    @Override
    public String downChannelDetailReportList(GetChannelRealReportReq req) {
        Page<DownChannelRealReportRes> page = req.getPage(new Page<>(), "reqSmt");
        page.setSize(-1);
        List<DownChannelRealReportRes> list = webReportChannelSlotMapper.downSelectChannelRealReportList(page,req);
        if (CollectionUtils.isEmpty(list)) {
            return "";
        }
        return CSVUtil.generateCsvContent(list, DownChannelRealReportRes.class);
    }

    @Override                               // mark  0 未合并 1 已合并
    public void groupChannelRealReqReportByMinute(String yyyyMMddHHmm, int mark) {
        // 查询并聚合数据。
        List<WebReportChannelSlot> list = webReportChannelSlotMapper.groupDataByMinute(yyyyMMddHHmm,mark);
        // 删除数据。
        webReportChannelSlotMapper.delete(new QueryWrapper<WebReportChannelSlot>().lambda()
                .eq(WebReportChannelSlot::getTimeMinute,yyyyMMddHHmm).eq(WebReportChannelSlot::getMark,mark));
        // 插入数据。
        saveBatch(list);
    }
}

