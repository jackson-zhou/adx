package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouAdInsertScreenInfoBeanRes {
    /** 自动关闭倒计时时间,单位:s */
    private Integer autoCloseTime;
    /** 挽留弹窗的样式, 0: 关闭, 1:简版小弹 窗， 2：半屏弹窗 */
    private Integer retainWindowStyle;
    /** 挽留弹窗的文案 */
    private String retainWindowText;
    /** 出挽留弹窗依赖的广告曝光次数 */
    private Integer retainWindowBasedAdShowCount;
    /** 自然日内挽留弹窗的展示次数 */
    private Integer retainWindowDailyShowCount;
    /** 循环聚合广告(adStyle = 16 )的开关, 只 有插屏有这个字段 */
    private Boolean cycleAggregateSwitch;
    /** 循环聚合广告样式，0:默认样式 2，1:样式 1 */
    private Integer cycleAggregateStyle;
    /** 在展示插屏广告后出现循环聚合广告的时间间隔，单位为秒 */
    private Integer cycleAggregateInterval;
    /** 循环聚合广告天级展示次数 */
    private Integer cycleAggregateDailyShowCount;

}















