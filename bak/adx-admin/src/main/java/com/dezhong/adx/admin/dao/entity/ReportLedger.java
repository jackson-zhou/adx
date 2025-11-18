package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/09/24.
 */
@Data
@Builder
@TableName("web_report_ledger")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReportLedger extends Model<ReportLedger> {
    //主鍵
    @TableId
    private Integer reportId;
    //时间
    private Integer reportDate;
    //应用编号
    private Integer appId;
    //广告位Id
    private Integer slotId;
    //DSP广告位Id
    private Integer dspSlotId;
    //渠道Id
    private Integer channelId;
    //DSP ID
    private Integer dspId;
    //请求数   X
    private Integer reqSmt;
    //返回数   X
    private Integer resSmt;
    //展示数
    private Integer showSmt;
    //展示数 预期
    private Integer showSmtExpected;
    //点击数
    private Integer clkSmt;
    //点击数预期
    private Integer clkSmtExpected;
    //下载数
//    private Integer downSmt;
//    //下载数预期
//    private Integer downSmtExpected;
    //收入
    private BigInteger income;
    //支出
    private BigInteger expenses;
    //支出预期
    private BigInteger expensesExpected;
    //收入预期
    private BigInteger incomeExpected;
    //数据来源（0：数据库，1：Excel）
    private Integer dataSources;
    //是否导入（1-是 0-否）
    private Integer isImport;
    //是否展示（1-是 0-否）
    private Integer isShow;
    //结算方式(1:CPM,2:CPC3:CPD)
    private Integer settleWay;
    //分成比例
    private String dividedInto;
    //扣量比例
    private String deduction;
    //创建时间
    private String createTime;
    //修改时间
    private String updateTime;
    //报表 设置/展示 者
    private String setShowName;
    //报表 设置/展示 时间
    private String setShowTime;
    //报表 导入 者
    private String importerName;
    //报表 导入 时间
    private String importerTime;
}
