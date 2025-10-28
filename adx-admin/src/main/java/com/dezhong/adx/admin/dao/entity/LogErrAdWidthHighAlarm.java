package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author by wenfang.shen on 2023/3/17
 */
@Data
@Builder
@TableName("log_err_ad_width_high_alarm")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LogErrAdWidthHighAlarm extends Model<LogErrAdWidthHigh> {
    @TableId
    private Integer id;
    /** 告警创建时间*/
    private String createTime;
    /** 邮件发送时间*/
    private String sendTime;
    /** 0未发送1发送*/
    private Integer sendStatus;
    /** 渠道名称*/
    private String channelName;
    /** 广告位名称*/
    private String slotName;
    /** 广告位id*/
    private Integer slotId;
    /** 百分比*/
    private String percent;
    /** 异常数据总数*/
    private Integer errorTotal;
    /** 告警比例*/
    private String alarmPercent;
    /** 告警类型 */
    private String alarmType;
    /** 1未替换｜2值超出范围｜3非数字|4浮点数值 */
    private Integer errType;
    /** 时间范围*/
    private String timeRange;
}
