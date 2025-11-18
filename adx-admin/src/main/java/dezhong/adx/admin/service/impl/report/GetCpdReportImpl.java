package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdDetailReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdReportRes;
import com.dezhong.adx.admin.dao.mapper.ReportDistMapper;
import com.dezhong.adx.admin.service.wrapper.report.GetCpdReportService;
import com.dezhong.adx.admin.util.CSVUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/10/8 11:38
 */
@Service
public class GetCpdReportImpl implements GetCpdReportService {
    @Resource
    private ReportDistMapper reportDistMapper;
    /**
     * 后端查询CDP报表
     */
    @Override
    public Page<GetCpdReportRes> getCpdReportList(GetCpdReportReq getCpdReportReq) {
        Page<GetCpdReportRes> page = getCpdReportReq.getPage(new Page<>(), "uniAdsSmt");
        return page.setRecords(reportDistMapper.getCpdReportList(page, getCpdReportReq));
    }


    /**
     * 后端下载CPD报表
     */
    @Override
    public String downCpdReportList(GetCpdReportReq getCpdReportReq) {
        List<GetCpdReportRes> data = reportDistMapper.getCpdReportList(null, getCpdReportReq);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetCpdReportRes.class);
    }


    /*
     * 后端查询CDP报表明细
     * */
    @Override
    public List<GetCpdDetailReportRes> getCpdDetailReportList(GetCpdReportReq getCpdReportReq) {
        return reportDistMapper.getCpdDetailReportList(getCpdReportReq);
    }
}
