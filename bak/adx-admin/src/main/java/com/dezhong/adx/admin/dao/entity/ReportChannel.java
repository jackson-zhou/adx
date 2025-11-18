package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

@Data
@Builder
@TableName("web_report_channel")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReportChannel extends Model<ReportChannel> {

  //日期
  private Integer reportDate;
  //应用编号
  private Integer appId;
  //广告编号
  private Integer slotId;
  //渠道编号
  private Integer channelId;
  //展示数
  private Integer showSmt;
  //点击数
  private Integer clkSmt;
  //下载数
  private Integer downSmt;
  //收入
  private BigInteger income;

}
