package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 点击行为报表(ReportClkBehavior)表实体类
 *
 * @author cjf
 * @since 2023-04-19 16:16:02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_clk_behavior")
@EqualsAndHashCode(callSuper = true)
public class ReportClkBehavior extends Model<ReportClkBehavior> {
    /** 数据上报的时间 */
    private Integer timeHour;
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

