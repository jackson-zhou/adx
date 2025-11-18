package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

@Data
@Builder
@TableName("web_report_confluence")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReportConfluence extends Model<ReportChannel> {
    //唯一编号
    @TableId
    private Integer reportId;
    //日期
    private Integer reportDate;
    //渠道编号
    private Integer channelId;
    //渠道名称
    private String channelName;
    //展示数
    private Integer showSmt;
    //展示数 预期用于修改下载等
    private Integer showSmtExpected;
    //点击数
    private Integer clkSmt;
    //点击数 预期用于修改下载等
    private Integer clkSmtExpected;
    //金额
    private BigInteger expenses;
    //是否结算 0-已结算 1-未结算
    private Integer isAccount;
    //金额 预期用于修改下载等
    private BigInteger expensesExpected;
    //是否开票 0-已开票 1-未开票
    private Integer isTicket;
    //发票存储路径
    private String ticketUrl;
    //是否对账（0-已对账，1-未对账，3-部分对账）
    private Integer isRight;
    //创建时间
    private String createTime;
    //修改时间
    private String updateTime;
}
