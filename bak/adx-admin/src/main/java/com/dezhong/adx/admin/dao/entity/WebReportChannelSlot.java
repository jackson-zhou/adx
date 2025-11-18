package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 记录渠道广告位的真实请求个数。(WebReportChannelSlot)��ʵ����
 *
 * @author makejava
 * @since 2022-11-04 10:21:38
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_channel_slot")
@EqualsAndHashCode(callSuper = true)
public class WebReportChannelSlot extends Model<WebReportChannelSlot> {
    /** 数据对应的上报请求时间(小时) */
    private Integer timeHour;
    /** Channel编号 */
    private Integer channelId;
    /** 广告位编号 */
    private Integer slotId;
    /** 请求量 */
    private Integer reqSmt;
    /** 返回量 */
    private Integer resSmt;
    /** 竞价量 */
    private Integer winSmt;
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
    /** dp点击量 */
    private Integer dpSmt;
    /** 应用开始下载 */
    private Integer adsSmt;
    /** 应用开始完成 */
    private Integer adeSmt;
    /** 应用开始安装 */
    private Integer aisSmt;
    /** 应用安装完成 */
    private Integer aieSmt;
    /** 请求时长 */
    private Integer reqDuration;
    /** 媒体竞价出价,单位0.0000001rmb */
    private Long bidPrice;
    /** dsp的基础出价,单位0.0000001rmb */
    private Long basePrice;
    /** 我们出价给媒体的,单位0.0000001rmb */
    private Long realBidPrice;
    /** 最终拍卖价格,单位0.0000001rmb */
    private Long auctionPrice;
    /** 标记 */
    private Integer mark;
    /** ADX竞价出价,单位0.0000001rmb */
    private Long bidDspPrice;
    /** 媒体获胜竞价,单位0.0000001rmb */
    private Long winPrice;
    /** 计划编号 */
    private Integer planId;
    /** 创意编号 */
    private Integer creativeId;
    /** 超时数 */
    private Integer timeoutNumber;
    /** deeplink填充数 */
    private Integer deeplinkNumber;
    /** 分钟 */
    private Long timeMinute;
    /** dp 点击个数 */
    private Integer dpClkSmt;
    /** 真实请求数 */
    private Integer realReq;
    /** 真实响应数 */
    private Integer realRes;
}

