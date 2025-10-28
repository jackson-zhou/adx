package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * DSP 广告位信息(SlotDsp)表实体类
 *
 * @author cjf
 * @since 2022-02-21 16:43:39
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_slot_dsp")
@EqualsAndHashCode(callSuper = true)
public class SlotDsp extends Model<SlotDsp> {
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** DSP 编号 */
    private Integer dspId;
    /** DSP 广告位类型 */
    private Integer slotTypeId;
    /** DSP 广告位名称 */
    private String dspSlotName;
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
    /** DSP 状态 0-启动，1-禁止*/
    private Integer isEnable;
    /** 应用名称 */
    private String appName;
    /** 媒体-包名 */
    private String appBundle;
    /** 媒体-应用版本 */
    private String appVer;
    /** DSP 上游预算 */
    private String budget;
    /** 是否启动均匀投放，0-否，1-是 */
    private Integer evenlyStatus;
    /** 流量类型，1-展示，2-请求 */
    private Integer flowType;
    /** 流量值 */
    private Integer flowSize;
    /** 创建时间 */
    private String createTime;
    /** 修改时间 */
    private String updateTime;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.dspSlotId;
    }
    }

