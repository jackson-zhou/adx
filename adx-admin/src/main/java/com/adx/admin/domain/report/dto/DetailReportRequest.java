package com.adx.admin.domain.report.dto;

import lombok.Data;

/**
 * 明细报表查询请求
 */
@Data
public class DetailReportRequest {
    private String startTime; // 开始时间
    private String endTime; // 结束时间
    private String channelId; // 渠道ID
    private Integer dspId; // DSP编号
    private String slotIdList; // 广告位编号列表
    private String dspSlotIdList; // DSP广告位编号列表
    private Integer slotTypeId; // 广告位类型
    private String budget; // 所属上游预算
    private Integer isRight; // 是否对账 0-未对账 1-已对账
    
    // 分页参数
    private Integer page = 1;
    private Integer pageSize = 10;
    private String sortField; // 排序字段
    private String sortOrder; // 排序方向
}

