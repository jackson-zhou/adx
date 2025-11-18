package com.adx.admin.domain.log.dto;

import lombok.Data;

/**
 * 请求日志查询请求
 */
@Data
public class LogBidReqRequest {
    private Integer page = 1;
    private Integer pageSize = 20;
    private Integer channelId;
    private Integer slotId;
    private Integer dspId;
    private Integer dspSlotId;
    private Integer hoursOrDays; // 1-按天 2-按小时
    private Integer startTime; // 开始时间（格式：yyyyMMdd 或 yyyyMMddHH）
    private Integer endTime; // 结束时间（格式：yyyyMMdd 或 yyyyMMddHH）
}

