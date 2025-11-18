package com.adx.admin.domain.report.dto;

import lombok.Data;

/**
 * 汇总报表查询请求
 */
@Data
public class SummaryReportRequest {
    private String startTime; // 开始时间
    private String endTime; // 结束时间
    private String channelId; // 渠道ID
    private Integer dspId; // DSP编号
    private String slotIdList; // 广告位编号列表
    private String dspSlotIdList; // DSP广告位编号列表
    private Integer slotTypeId; // 广告位类型
    private String budget; // 所属上游预算
    
    // 分页参数
    private Integer page = 1;
    private Integer pageSize = 10;
}

