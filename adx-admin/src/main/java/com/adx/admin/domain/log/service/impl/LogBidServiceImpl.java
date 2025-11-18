package com.adx.admin.domain.log.service.impl;

import com.adx.admin.domain.log.dto.LogBidRequest;
import com.adx.admin.domain.log.dto.LogBidResponse;
import com.adx.admin.domain.log.repository.LogBidRepository;
import com.adx.admin.domain.log.service.LogBidService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 竞价日志服务实现
 */
@Service
public class LogBidServiceImpl implements LogBidService {

    private final LogBidRepository logBidRepository;

    public LogBidServiceImpl(LogBidRepository logBidRepository) {
        this.logBidRepository = logBidRepository;
    }

    @Override
    public LogBidResponse list(LogBidRequest request) {
        // 处理时间格式
        if (request.getHoursOrDays() != null && request.getHoursOrDays() == 1) {
            if (request.getStartTime() != null && request.getStartTime().toString().length() > 8) {
                request.setStartTime(Integer.parseInt(request.getStartTime().toString().substring(0, 8)));
            }
            if (request.getEndTime() != null && request.getEndTime().toString().length() > 8) {
                request.setEndTime(Integer.parseInt(request.getEndTime().toString().substring(0, 8)));
            }
        }

        List<LogBidResponse.LogBidItem> items = logBidRepository.findAll(request);
        Long total = logBidRepository.count(request);

        return LogBidResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }
}

