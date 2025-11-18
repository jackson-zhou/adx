package com.adx.admin.domain.report.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * 渠道报表响应
 */
@Data
public class GetChannelReportResponse {
    private String reportTime; // 报表时间
    private Integer channelId; // 渠道编号
    private String channelName; // 渠道名称
    private Integer dspId; // DSP编号
    private String dspName; // DSP名称
    private String slotName; // 广告位名称
    private String slotId; // 广告位ID
    private Integer dspSlotId; // DSP广告位ID
    private String dspSlotName; // DSP广告位名称
    
    // 统计数据
    private BigInteger reqSmt; // 请求数
    private BigInteger resSmt; // 响应数
    private BigInteger uniShowSmt; // 展示数
    private BigInteger uniClkSmt; // 点击数
    private BigDecimal income; // 收入
    private BigDecimal cost; // 成本
    private BigDecimal profit; // 利润
    private String fillRate; // 填充率
    private String clickRate; // 点击率
    private String ecpm; // eCPM
    private String bidRate; // 竞得率
    private BigDecimal ecpmAverage; // 平均eCPM
    private BigDecimal channelEcpm; // 渠道eCPM
    private Integer time; // 时长
    private String deeplinkNumberProportion; // 深度链接比例
    private String timeoutNumberProportion; // 超时比例
    private BigInteger dauSlotReqSmt; // 请求DAU
}

