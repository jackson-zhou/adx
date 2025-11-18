package com.adx.admin.domain.log.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 竞价日志查询响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogBidResponse {
    private List<LogBidItem> items;
    private Long total;
    private Integer page;
    private Integer pageSize;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LogBidItem {
        private Integer timeHourRes;
        private String dateRes;
        private Integer channelId;
        private String channelName;
        private Integer dspId;
        private String dspName;
        private Integer slotId;
        private String slotName;
        private Integer dspSlotId;
        private String dspSlotName;
        private Integer appId;
        private String appName;
        private String appBundle;
        private String appVer;
        private Integer reqSmt; // 请求量
        private Integer resSmt; // 返回量
        private Integer winSmt; // 竞价量
        private Integer showSmt; // 展示量
        private Integer clkSmt; // 点击量
        private Integer dpstSmt; // deeplink开始调起
        private Integer dpsuSmt; // deeplink调起成功
        private Integer dpfaSmt; // deeplink调起失败
        private Integer bidPrice; // 媒体竞价出价
        private Integer bidDspPrice; // ADX竞价出价
        private Integer basePrice; // DSP基础出价
        private Integer winPrice; // DSP最终拍卖价格
        private Integer auctionPrice; // 最终拍卖价格
    }
}

