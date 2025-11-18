package com.adx.admin.domain.report.service.impl;

import com.adx.admin.domain.report.dto.GetChannelReportRequest;
import com.adx.admin.domain.report.dto.GetChannelReportResponse;
import com.adx.admin.domain.report.repository.ReportMatRepository;
import com.adx.admin.domain.report.service.ChannelReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 渠道报表服务实现
 */
@Slf4j
@Service
public class ChannelReportServiceImpl implements ChannelReportService {

    private final ReportMatRepository reportMatRepository;

    public ChannelReportServiceImpl(ReportMatRepository reportMatRepository) {
        this.reportMatRepository = reportMatRepository;
    }

    @Override
    public List<GetChannelReportResponse> getChannelReportList(GetChannelReportRequest request, Integer accountId) {
        try {
            // 根据时间范围确定年份（用于选择表）
            String year = extractYear(request.getStartTime());
            
            // 计算分页参数
            Integer offset = (request.getPage() - 1) * request.getPageSize();
            
            return reportMatRepository.getChannelReportList(
                request,
                accountId,
                year,
                offset,
                request.getPageSize()
            );
        } catch (Exception e) {
            log.error("获取渠道报表列表失败", e);
            throw new RuntimeException("获取渠道报表列表失败", e);
        }
    }

    @Override
    public List<GetChannelReportResponse> getChannelDetailReportList(GetChannelReportRequest request) {
        try {
            String year = extractYear(request.getStartTime());
            return reportMatRepository.getChannelDetailReportList(request, year);
        } catch (Exception e) {
            log.error("获取渠道报表明细失败", e);
            throw new RuntimeException("获取渠道报表明细失败", e);
        }
    }

    @Override
    public String downloadChannelReportList(GetChannelReportRequest request, Integer accountId) {
        try {
            List<GetChannelReportResponse> data = getChannelReportList(request, accountId);
            return convertToCsv(data);
        } catch (Exception e) {
            log.error("下载渠道报表失败", e);
            throw new RuntimeException("下载渠道报表失败", e);
        }
    }

    @Override
    public String downloadChannelDetailReportList(GetChannelReportRequest request) {
        try {
            List<GetChannelReportResponse> data = getChannelDetailReportList(request);
            return convertToCsv(data);
        } catch (Exception e) {
            log.error("下载渠道报表明细失败", e);
            throw new RuntimeException("下载渠道报表明细失败", e);
        }
    }

    /**
     * 从时间字符串中提取年份
     */
    private String extractYear(String timeStr) {
        if (timeStr != null && timeStr.length() >= 4) {
            return timeStr.substring(0, 4);
        }
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy"));
    }

    /**
     * 转换为CSV格式
     */
    private String convertToCsv(List<GetChannelReportResponse> data) {
        if (data == null || data.isEmpty()) {
            return "";
        }
        
        StringBuilder csv = new StringBuilder();
        // CSV头部
        csv.append("报表时间,渠道ID,渠道名称,DSP ID,DSP名称,广告位ID,广告位名称,DSP广告位ID,DSP广告位名称,");
        csv.append("请求数,响应数,展示数,点击数,收入,成本,利润,填充率,点击率,eCPM\n");
        
        // CSV数据
        for (GetChannelReportResponse item : data) {
            csv.append(item.getReportTime() != null ? item.getReportTime() : "").append(",");
            csv.append(item.getChannelId() != null ? item.getChannelId() : "").append(",");
            csv.append(item.getChannelName() != null ? item.getChannelName() : "").append(",");
            csv.append(item.getDspId() != null ? item.getDspId() : "").append(",");
            csv.append(item.getDspName() != null ? item.getDspName() : "").append(",");
            csv.append(item.getSlotId() != null ? item.getSlotId() : "").append(",");
            csv.append(item.getSlotName() != null ? item.getSlotName() : "").append(",");
            csv.append(item.getDspSlotId() != null ? item.getDspSlotId() : "").append(",");
            csv.append(item.getDspSlotName() != null ? item.getDspSlotName() : "").append(",");
            csv.append(item.getReqSmt() != null ? item.getReqSmt() : 0).append(",");
            csv.append(item.getResSmt() != null ? item.getResSmt() : 0).append(",");
            csv.append(item.getUniShowSmt() != null ? item.getUniShowSmt() : 0).append(",");
            csv.append(item.getUniClkSmt() != null ? item.getUniClkSmt() : 0).append(",");
            csv.append(item.getIncome() != null ? item.getIncome() : 0).append(",");
            csv.append(item.getCost() != null ? item.getCost() : 0).append(",");
            csv.append(item.getProfit() != null ? item.getProfit() : 0).append(",");
            csv.append(item.getFillRate() != null ? item.getFillRate() : "0%").append(",");
            csv.append(item.getClickRate() != null ? item.getClickRate() : "0%").append(",");
            csv.append(item.getEcpm() != null ? item.getEcpm() : "0").append("\n");
        }
        
        return csv.toString();
    }
}

