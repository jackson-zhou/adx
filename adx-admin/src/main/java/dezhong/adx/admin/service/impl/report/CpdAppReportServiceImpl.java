package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdAppReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdAppReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdReportRes;
import com.dezhong.adx.admin.dao.mapper.LogDistBidMapper;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.report.CpdAppReportService;
import com.dezhong.adx.admin.util.CSVUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.List;


@Service
public class CpdAppReportServiceImpl implements CpdAppReportService {

    @Resource
    private LogDistBidMapper logDistBidMapper;

    @Override
    public Page<GetCpdAppReportRes> getCpdReportList(GetCpdAppReportReq req) {
        Page<GetCpdAppReportRes> page = req.getPage(new Page<>(), "uniAdsSmt");  // 有效应用开始下载
        return page.setRecords(logDistBidMapper.getCpdAppReportList(page ,req));
    }

    @Override
    public String downCpdAppReportList(GetCpdAppReportReq req) {
        List<GetCpdAppReportRes> data = logDistBidMapper.getCpdAppReportList(null, req);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetCpdAppReportRes.class);
    }
}
