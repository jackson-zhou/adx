package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 后台报表信息(ReportMat)表实体类
 *
 * @author cjf
 * @since 2024-05-17 12:14:22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_mat_cpa")
@EqualsAndHashCode(callSuper = true)
public class ReportMatCpa extends Model<ReportMatCpa> {
  /** 数据对应的上报请求时间(小时) */
    private Integer timeHour;
  /** Channel编号 */
    private Integer channelId;
  /** DSP编号 */
    private Integer dspId;
  /** 应用编号 */
    private Integer appId;
  /** 广告位编号 */
    private Integer slotId;
  /** DSP 广告位编号 */
    private Integer dspSlotId;
  /** 渠道 投放链接编号 */
    private Integer monitorId;
  /** DSP 投放链接编号 */
    private Integer linkId;
  /** 请求量 */
    private Integer reqSmt;
  /** 返回量 */
    private Integer resSmt;
  /** 有效竞价量 */
    private Integer uniWinSmt;
  /** 展示量 */
    private Integer showSmt;
  /** 有效展示量 */
    private Integer uniShowSmt;
  /** 点击量 */
    private Integer clkSmt;
  /** 有效点击量 */
    private Integer uniClkSmt;
  /** 激活 */
    private Integer activate;
  /** 唤起 */
    private Integer evoke;
  /** 登录 */
    private Integer login;
  /** 注册 */
    private Integer register;
  /** 付费 */
    private Integer payment;
  /** 获客 */
    private Integer customerAcquisition;
  /** 次留 */
    private Integer nextStay;
  /** 访问 */
    private Integer visits;
  /** 认证 */
    private Integer authentication;
  /** 下单 */
    private Integer placeOrder;
  /** 完单 */
    private Integer finishTheOrder;
  /** dsp的基础出价,单位0.0000001rmb */
    private Long basePrice;
  /** 媒体获胜竞价,单位0.0000001rmb */
    private Long winPrice;
  /** 标记 */
    private Integer mark;

}

