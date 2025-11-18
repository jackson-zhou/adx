package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdDetailReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdReportRes;

import java.util.List;


/**
 * Created by Szl on 2021/10/8 11:19
 */
public interface GetCpdReportService {
    Page<GetCpdReportRes> getCpdReportList(GetCpdReportReq getCpdReportReq);

    String downCpdReportList(GetCpdReportReq getCpdReportReq);

    List<GetCpdDetailReportRes> getCpdDetailReportList(GetCpdReportReq getCpdReportReq);
}
