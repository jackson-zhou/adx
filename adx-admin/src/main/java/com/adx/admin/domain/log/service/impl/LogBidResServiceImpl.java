package com.adx.admin.domain.log.service.impl;

import com.adx.admin.domain.log.dto.LogBidResRequest;
import com.adx.admin.domain.log.dto.LogBidResResponse;
import com.adx.admin.domain.log.repository.LogBidResRepository;
import com.adx.admin.domain.log.service.LogBidResService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 响应日志服务实现
 */
@Service
public class LogBidResServiceImpl implements LogBidResService {

    private final LogBidResRepository logBidResRepository;

    public LogBidResServiceImpl(LogBidResRepository logBidResRepository) {
        this.logBidResRepository = logBidResRepository;
    }

    @Override
    public LogBidResResponse list(LogBidResRequest request) {
        // 处理时间格式
        if (request.getHoursOrDays() != null && request.getHoursOrDays() == 1) {
            if (request.getStartTime() != null && request.getStartTime().toString().length() > 8) {
                request.setStartTime(Integer.parseInt(request.getStartTime().toString().substring(0, 8)));
            }
            if (request.getEndTime() != null && request.getEndTime().toString().length() > 8) {
                request.setEndTime(Integer.parseInt(request.getEndTime().toString().substring(0, 8)));
            }
        }

        List<LogBidResResponse.LogBidResItem> items = logBidResRepository.findAll(request);
        Long total = logBidResRepository.count(request);

        return LogBidResResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }
}

