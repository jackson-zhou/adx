package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetMediaCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportChannelRes;

/**
 * Created by Szl on 2021/10/8 19:54
 */
public interface GetMediaCpdReportService {
    Page<GetReportChannelRes> getMediaDspReportList(GetMediaCpdReportReq getMediaCpdReportReq);
}
