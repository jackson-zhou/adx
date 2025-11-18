package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 后台报表信息(ReportMat)表服务接口
 *
 * @author Szl
 * @since 2021-12-21 16:16:39
 */
public interface ReportMatService extends IService<ReportMat> {
    /**
     * 获取数据Mat表
     * @param slotId,dspSlotId getMatList
     */
//    Integer getReportMatNumerical(Integer slotId, Integer dspSlotId);

    /**
     * 统计mat昨天的广告填充率列表
     */
    void countFillTheNotice();

    /**
     * 数据下滑预警.  同比昨日同时段数据展示请求下滑超50%邮件预警
     * @param today 今日时段
     * @param yesterday 昨天时段
     */
    void downWarning(String today, String yesterday);
}

