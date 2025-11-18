package com.adx.admin.domain.report.service;

import com.adx.admin.domain.report.dto.DetailReportRequest;
import com.adx.admin.domain.report.dto.DetailReportResponse;

import java.util.List;

/**
 * 明细报表服务接口
 */
public interface DetailReportService {
    /**
     * 获取明细报表列表
     */
    List<DetailReportResponse> getDetailReportList(DetailReportRequest request);
    
    /**
     * 下载明细报表（CSV格式）
     */
    String downloadDetailReport(DetailReportRequest request);
    
    /**
     * 数据对账
     */
    void markAsReconciled(List<Integer> detailIds);
    
    /**
     * 添加备注
     */
    void addRemark(Integer detailId, String remark);
}

