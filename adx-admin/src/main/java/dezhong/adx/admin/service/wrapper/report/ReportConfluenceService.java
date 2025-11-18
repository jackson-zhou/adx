package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.DownDetailCFReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetConfluenceListReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateConfluenceAccountReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetConfluenceListRes;
import com.dezhong.adx.admin.dao.entity.ReportConfluence;

import jakarta.servlet.http.HttpServletResponse;

/**
 * Created by Szl on 2021/10/24 10:31
 */
public interface ReportConfluenceService  extends IService<ReportConfluence> {
    /**
     * 获取总汇列表
     * @param req getConfluenceList
     * @return GetConfluenceListRes
     */
    Page<GetConfluenceListRes> getConfluenceList(GetConfluenceListReq req);

    /**
     * 修改汇总结算状态
     * @param req UpdateConfluenceAccountReq
     */
    void updateAccount(UpdateConfluenceAccountReq req);

    /**
     * 下载汇总明细
     * @param response downDetailCFList
     * @param req void
     */
    void downDetailCFList(HttpServletResponse response, DownDetailCFReq req);

    /**
     * 下载对账单报表
     * @param req DownDetailCFReq
     * @param response downDetailMediaList
     */
//    void downDetailMediaList(DownDetailCFReq req, HttpServletResponse response);
}
