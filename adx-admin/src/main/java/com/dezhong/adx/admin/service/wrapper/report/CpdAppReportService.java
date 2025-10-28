package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdAppReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdAppReportRes;


public interface CpdAppReportService {
    /*查询CPA应用报表*/
    Page<GetCpdAppReportRes> getCpdReportList(GetCpdAppReportReq req);
    /*下载CPA应用报表*/
    String downCpdAppReportList(GetCpdAppReportReq req);
}
