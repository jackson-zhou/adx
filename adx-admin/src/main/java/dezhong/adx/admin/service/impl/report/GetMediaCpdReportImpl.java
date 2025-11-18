package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetMediaCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportChannelRes;
import com.dezhong.adx.admin.dao.mapper.ReportDistMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.GetMediaCpdReportService;
import com.dezhong.adx.admin.util.ServletUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/8 19:55
 */
@Service
public class GetMediaCpdReportImpl implements GetMediaCpdReportService {
    @Resource
    ReportDistMapper reportDistMapper;

    @Resource
    private TokenService tokenService;

    @Override
    public Page<GetReportChannelRes> getMediaDspReportList(GetMediaCpdReportReq getMediaCpdReportReq){

        Page<GetReportChannelRes> page = getMediaCpdReportReq.getPage(new Page<>(), "slotId");

        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (1 == loginRes.getUser().getAccountType()) {
            getMediaCpdReportReq.setChannelId(tokenService.getAccountTypeId());
        }
        return page.setRecords(reportDistMapper.getMediaDspReportList(page , getMediaCpdReportReq));
    }
}
