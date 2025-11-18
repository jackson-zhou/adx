package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;
@Data
@Builder
@TableName("web_report_detail")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReportDetail extends Model<ReportDetail> {
  //报表编号
  @TableId
  private Integer reportId;
  //时间
  private Integer reportDate;
  //广告编号
  private Integer slotId;
  //渠道编号
  private Integer channelId;
  //预算编号
  private Integer dspId;
  //渠道广告位编号
  private Integer dspSlotId;
  //展示数
  private Integer showSmt;
  //展示数 预期
  private Integer showSmtExpected;
  //点击数
  private Integer clkSmt;
  //点击数 预期
  private Integer clkSmtExpected;
  //结算方式(1:CPM,2:CPC3:CPD)
  private Integer settleWay;
  //结算金额
  private BigInteger expenses;
  //结算金额 预期
  private BigInteger expensesExpected;
  //备注
  private String remark;
  //对账状态 0-已对账，1-部分对账，2-未对账
  private Integer isRight;
  //标识 0-已展示，1-已对账，2-未对账
  private Integer mark;
  /**
   * 最后操作者名称
   */
  private String setShowName;
  /**
   * 最后操作者时间
   */
  private String setShowTime;
  //创建时间
  private String createTime;
  //修改时间
  private String updateTime;
}
