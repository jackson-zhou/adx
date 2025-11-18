package com.dezhong.adx.admin.service.wrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.AddFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateFinanceReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetFinanceRes;
import com.dezhong.adx.admin.dao.entity.ReportFinance;

import jakarta.servlet.http.HttpServletResponse;

/**
 * (ReportFinance)表服务接口
 *
 * @author szl
 * @since 2023-08-10 10:37:22
 */
public interface ReportFinanceService extends IService<ReportFinance> {
    void addFinance(AddFinanceReq req);

    void updateFinance(UpdateFinanceReq req);

    Page<GetFinanceRes> getFinance(GetFinanceReq req);

    void deleteFinance(Integer reportId);

    void downFinanceXlsx(GetFinanceReq req, HttpServletResponse response);
}

