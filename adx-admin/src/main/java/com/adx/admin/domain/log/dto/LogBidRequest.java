package com.adx.admin.domain.log.dto;

import lombok.Data;

/**
 * 竞价日志查询请求
 */
@Data
public class LogBidRequest {
    private Integer page = 1;
    private Integer pageSize = 20;
    private Integer channelId;
    private Integer slotId;
    private Integer dspId;
    private Integer dspSlotId;
    private Integer appId;
    private Integer hoursOrDays; // 1-按天 2-按小时
    private Integer startTime;
    private Integer endTime;
}

