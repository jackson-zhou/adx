package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.ReportDist;

/**
 * 应用分发后台报表信息(ReportDist)表服务接口
 *
 * @author Szl
 * @since 2022-01-17 11:11:30
 */
public interface ReportDistService extends IService<ReportDist> {
    /**
     * 聚合 Dist 表中的数据
     * @param groupTime String
     * @param mark int
     */
    void groupReportDist(String groupTime, Integer mark);

    /**
     * 五分钟聚合一次Dist表中的数据。
     * @param groupTime
     * @param mark
     */
    void groupReportDistMinute(String groupTime, Integer mark);
}

