package com.dezhong.adx.rtb.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/6/16 18:53
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WebCoorDefineRtb {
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
    /** 实际告位的宽 */
    private Integer sw;
    /** 实际告位的高 */
    private Integer sh;
    /** 用户按下横坐标替换次数 */
    private Integer downX;
    /** 用户按下纵坐标替换次数 */
    private Integer downY;
    /** 用户抬起横坐标替换次数 */
    private Integer upX;
    /** 用户抬起纵坐标替换次数 */
    private Integer upY;
    /** 时间戳替换次数 */
    private Integer ts;

    /** 毫秒时间戳替换次数 */
    private Integer tss;

    /** 状态标记 0 表示未合并  1 已合并 */
    private Integer mark;
    /** 有效点击量 */
    private Integer uniClkSmt;
}
