package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetDspReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.DauInspectionRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetDspReportRes;

import jakarta.servlet.http.HttpServletResponse;

/**
 * @author by cjf on 2021/09/01.
 */
public interface DspReportService {

    Page<GetDspReportRes> getDspReportList(GetDspReportReq reportReq);

    String downDspReportList(GetDspReportReq req);

    void downDspReportListInfo(HttpServletResponse response , GetDspReportReq reportReq);

    void downDspReportListInfo2(HttpServletResponse response , GetDspReportReq reportReq);

    DauInspectionRes dauInspect(DauInspectionReq req);
}
