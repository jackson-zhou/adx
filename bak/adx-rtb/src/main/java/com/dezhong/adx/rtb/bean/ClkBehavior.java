package com.dezhong.adx.rtb.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2023/04/19.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClkBehavior {

    /** 数据上报的时间 */
    private String timeHour;
    /** 渠道编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 渠道广告位编号 */
    private Integer slotId;
    /** DSP广告位编号 */
    private Integer dspSlotId;
    /** 点击次数 */
    private Integer clkSmt;
    /** 常规点击 */
    private Integer regular;
    /** 滑动点击 */
    private Integer swipe;
    /** 摇一摇 */
    private Integer shake;
    /** 自定义手势 */
    private Integer customGestures;
    /** 扭一扭 */
    private Integer twist;
    /** 擦除 */
    private Integer erase;
    /** 异常数据 */
    private Integer abnormal;
}












