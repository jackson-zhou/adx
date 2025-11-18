package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportSecondhandReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportSecondhandRes;
import com.dezhong.adx.admin.dao.entity.ReportSecondhand;

/**
 * 秒针过滤统计表(ReportSecondhand)表服务接口
 *
 * @author Szl
 * @since 2022-08-11 16:42:52
 */
public interface ReportSecondhandService extends IService<ReportSecondhand> {
    Page<GetReportSecondhandRes> getReportSecondhand(GetReportSecondhandReq req);

    void groupSecondhand(Integer time, Integer mark);

    /**
     * 每小时提醒秒针过滤比例
     */
//    void secondHandReminder();

    /**
     * 每五分钟 秒针数据录入
     */
    void secondHandEntry();
    /**
     * 每小时提醒秒针过滤比例
     */
    void secondHandWarning();
}

