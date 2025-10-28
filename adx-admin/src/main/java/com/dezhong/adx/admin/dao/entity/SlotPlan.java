package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 广告计划表(SlotPlan)表实体类
 *
 * @author Szl
 * @since 2021-10-28 19:27:24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_slot_plan")
@EqualsAndHashCode(callSuper = true)
public class SlotPlan extends Model<SlotPlan> {
    /** 唯一编号 */
    @TableId
    private Integer planId;
    /**
     * 创建时间整数
     */
    private Integer creationTime;
    /** 模板编号 */
    private Integer tpid;
    /** 用户dsp编号（投放预算） */
    private Integer dspId;
    /** 广告dsp编号（对应预算方广告位） */
    private Integer dspSlotId;
    /** 计划名称 */
    private String planName;
    /** 控制方式（0-控制展示量 1-控制点击量 2-控制唤醒量） */
    private Integer controlWay;
    /** 日量级 */
    private Integer dailyWeight;
    /** 开始投放时间 */
    private String startTime;
    /** 结束投放时间 */
    private String endTime;
    /** 投放时间(
比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代) */
    private String putTime;
    /** 是否均匀投放（0-否 1-是） */
    private Integer isEvenly;
    /** 投放机型编号(格式：1，2，3，4，5，) */
    private String modelIds;
    /** 投放方式（0-通透 1-定向投放） */
    private Integer putWay;
    /** 人群包路径 */
    private String testUrl;
    /** 状态（0-暂停 1-开启 2-删除）*/
    private Integer state;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.planId;
    }
    }

