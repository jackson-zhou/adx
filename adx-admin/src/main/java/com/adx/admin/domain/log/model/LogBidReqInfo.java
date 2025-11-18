package com.adx.admin.domain.log.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 请求日志实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogBidReqInfo {
    private Integer timeHour;
    private Integer channelId;
    private Integer dspId;
    private Integer slotId;
    private Integer dspSlotId;
    private String reason;
    private String reqBody;
    private String dspReqBody;
}

