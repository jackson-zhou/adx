package com.adx.admin.domain.log.service.impl;

import com.adx.admin.domain.log.dto.LogBidReqRequest;
import com.adx.admin.domain.log.dto.LogBidReqResponse;
import com.adx.admin.domain.log.repository.LogBidReqRepository;
import com.adx.admin.domain.log.service.LogBidReqService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 请求日志服务实现
 */
@Service
public class LogBidReqServiceImpl implements LogBidReqService {

    private final LogBidReqRepository logBidReqRepository;

    public LogBidReqServiceImpl(LogBidReqRepository logBidReqRepository) {
        this.logBidReqRepository = logBidReqRepository;
    }

    @Override
    public LogBidReqResponse list(LogBidReqRequest request) {
        // 处理时间格式
        if (request.getHoursOrDays() != null && request.getHoursOrDays() == 1) {
            // 按天查询，需要调整时间格式
            if (request.getStartTime() != null && request.getStartTime().toString().length() > 8) {
                request.setStartTime(Integer.parseInt(request.getStartTime().toString().substring(0, 8)));
            }
            if (request.getEndTime() != null && request.getEndTime().toString().length() > 8) {
                request.setEndTime(Integer.parseInt(request.getEndTime().toString().substring(0, 8)));
            }
        }

        List<LogBidReqResponse.LogBidReqItem> items = logBidReqRepository.findAll(request);
        Long total = logBidReqRepository.count(request);

        return LogBidReqResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }
}

