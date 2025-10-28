package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListReq;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListRes;
import com.dezhong.adx.admin.dao.entity.ReportClkBehavior;

/**
 * 点击行为报表(ReportClkBehavior)表服务接口
 *
 * @author cjf
 * @since 2023-04-19 16:15:18
 */
public interface ReportClkBehaviorService extends IService<ReportClkBehavior> {

    /**
     * 获取点击坐标报表数据
     *
     * @param req ClkBehaviorListReq
     * @return ClkBehaviorListRes
     */
    Page<ClkBehaviorListRes> getClkBehaviorList(ClkBehaviorListReq req);

    /**
     * 获取点击坐标报表数据 csv
     *
     * @param req ClkBehaviorListReq
     * @return csv
     */
    String getClkBehaviorCsv(ClkBehaviorListReq req);
}

