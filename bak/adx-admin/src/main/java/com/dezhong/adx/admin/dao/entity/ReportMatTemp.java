package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 后台报表信息(ReportMatTemp)表实体类
 *
 * @author Szl
 * @since 2022-05-25 20:10:52
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_mat_temp")
@EqualsAndHashCode(callSuper = true)
public class ReportMatTemp extends Model<ReportMatTemp> {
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
    /** DAU请求数 dsp_slot_id+slot_id*/
    private Integer dauReqSmt;
    /** DAU请求统计 dsp_slot_id*/
    private Integer dauDspSlotReqSmt;
    /** DAU请求统计 slot_id*/
    private Integer dauSlotReqSmt;
    /** DAU配置ID*/
    private Integer dauConfId;
    /** 有效的填充。 DSP金额 > 渠道金额 + 利润*/
    private Integer effectiveResSmt;
}

