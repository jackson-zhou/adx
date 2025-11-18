package com.dezhong.adx.rtb.bean.index;

import com.dezhong.adx.rtb.dao.entity.Creative;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/11/30.
 */
@Data
public class SlotPlanCreative {

    /** 唯一编号 */
    private Integer planId;
    /** 模板编号 */
    private Integer tpid;
    /** 用户dsp编号（投放预算） */
    private Integer dspId;
    /** 广告dsp编号（对应预算方广告位） */
    private Integer dspSlotId;
    /** 控制方式（0-控制展示量 1-控制点击量 2-控制唤醒量） */
    private Integer controlWay;
    /** 日量级 */
    private Integer dailyWeight;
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
    /** 状态（0-暂停 1-开启 2-删除） */
    private Integer state;
    /** 创意数据 */
    private List<Creative> creativeList;
}
