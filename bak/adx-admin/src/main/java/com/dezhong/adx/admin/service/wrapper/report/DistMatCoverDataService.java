package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.ReportLedger;

/**
 * Created by Szl on 2021/10/14 18:52
 */
public interface DistMatCoverDataService extends IService<ReportLedger> {
    /**
     * 获取数据Mat表
     *
     * @param timeHour getMatList
     */
    void getMatList(Integer timeHour);

    /**
     * 获取数据Dist表
     *
     * @param timeHour getDistList
     */
    void getDistList(Integer timeHour);
}

