package com.adx.admin.domain.report.dto;

import lombok.Data;

/**
 * 渠道报表查询请求
 */
@Data
public class GetChannelReportRequest {
    private String startTime; // 开始时间
    private String endTime; // 结束时间
    private String channelId; // 渠道ID
    private Integer dspId; // DSP编号
    private String dspSlotIdList; // DSP广告位编号列表（逗号分隔）
    private String slotIdList; // 广告位编号列表（逗号分隔）
    private Integer slotId; // 渠道广告位ID
    private Integer isDay; // 是否按日展示(1,是 2，否)
    private Integer isHour; // 是否按小时展示(1,是 2，否)
    private Integer isMonth; // 是否按照月份展示(1, 是 2，否)
    private Integer isDayHourMonth; // 按小时或天展示(0,正常,1,天 2,小时 3 月份)
    private Integer slotTypeId; // 广告位类型
    private String budget; // 所属上游预算
    private String dspSlotCode; // DSP广告位code
    private String timeHour; // 时间小时
    private Integer tag; // 是否按照 dsp_id,slot_id 分组
    private String remark; // 备注信息
    private Integer appType; // DSP广告位设备类型 1- Android  2 - ios  3 - 鸿蒙  4-其他
    
    // 分页参数
    private Integer page = 1;
    private Integer pageSize = 10;
    private String sortField; // 排序字段
    private String sortOrder; // 排序方向
}

