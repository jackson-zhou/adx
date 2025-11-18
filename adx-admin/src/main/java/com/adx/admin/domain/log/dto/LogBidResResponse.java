package com.adx.admin.domain.log.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 响应日志查询响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogBidResResponse {
    private List<LogBidResItem> items;
    private Long total;
    private Integer page;
    private Integer pageSize;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LogBidResItem {
        private Integer timeHour;
        private Integer channelId;
        private String channelName;
        private Integer dspId;
        private String dspName;
        private Integer slotId;
        private String slotName;
        private Integer dspSlotId;
        private String dspSlotName;
        private String reason;
        private String resBody;
        private String dspResBody;
    }
}

