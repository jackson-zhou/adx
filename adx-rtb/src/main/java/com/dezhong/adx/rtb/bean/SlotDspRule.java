package com.dezhong.adx.rtb.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/02/21.
 */
@Data
public class SlotDspRule {
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** DSP 编号 */
    private Integer dspId;
    /** DSP 广告位类型 */
    private Integer slotTypeId;
    /** DSP 提供广告位id */
    private String dspSlotCode;
    /** DSP 提供广告位扩展信息 */
    private String dspSlotExt;
    /** DSP 广告预算类型 */
    private Integer billingType;
    /** DSP 合作模式 0-固价 1-分成 2-竞价 */
    private Integer settlementType;
    /** DSP CPM价格 */
    private Integer cpmPrice;
    /** DSP 最大值QPS */
    private Integer maxQps;
    /** 是否启动均匀投放，0-否，1-是 */
    private Integer evenlyStatus;
    /** 流量类型，1-展示，2-请求 */
    private Integer flowType;
    /** 流量值 */
    private Integer flowSize;
    /** 广告位流量均匀投放大小（默认跟flowSize数值一样大，避免需要判断 evenlyStatus） */
    private Integer flowUniformSize;

}
