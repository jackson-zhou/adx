package com.dezhong.adx.admin.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/3/18
 */
@Data
public class LogErrAdWidthHighAlarmListRes {

    private Integer id;
    /** 广告位名称*/
    private String slotName;
    /** 广告位id*/
    private Integer slotId;
    /** 百分比*/
    private Integer percent;
    /** 异常总记录*/
    private Long errorTotal;
    /** 告警比例*/
    private Integer alarmPercent;
    /** 时间范围*/
    private String timeRange;
}
