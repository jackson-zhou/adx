package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/10/8 11:24
 */
@Data
@Builder
@TableName("web_report_dist")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReportDist extends Model<ReportDist> {
    //数据对应的上报请求时间(小时)
    private Integer timeHour;
    //Channel编号
    private Integer channelId;
    //DSP编号
    private Integer dspId;
    //应用编号
    private Integer appId;
    //广告位编号
    private Integer slotId;
    //DSP 广告位编号
    private Integer dspSlotId;
    //cpc 请求量
    private Integer cpcReqSmt;
    //cpc 返回量
    private Integer cpcResSmt;
    //app 请求量
    private Integer appReqSmt;
    //app 返回量
    private Integer appResSmt;
    //请求时长
    private Integer reqDuration;
    //展示量
    private Integer showSmt;
    //有效展示量
    private Integer uniShowSmt;
    //应用开始下载
    private Integer adsSmt;
    //有效应用开始下载
    private Integer uniAdsSmt;
    //应用开始完成
    private Integer adeSmt;
    //有效应用开始完成
    private Integer uniAdeSmt;
    //应用开始安装
    private Integer aisSmt;
    //有效应用开始安装
    private Integer uniAisSmt;
    //应用安装完成
    private Integer aieSmt;
    //有效应用安装完成
    private Integer uniAieSmt;
    //dsp的基础出价,单位0.0000001rmb
    private BigInteger basePrice;
    //我们出价给媒体的,单位0.0000001rmb
    private BigInteger realBidPrice;
    //标记
    private Integer mark;
}
