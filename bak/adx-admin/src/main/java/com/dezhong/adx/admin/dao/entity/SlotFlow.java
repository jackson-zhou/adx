package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.util.Date;

/**
 * 广告位流量配置(WebSlotFlow)表实体类
 *
 * @author cjf
 * @since 2021-08-03 17:09:39
 */
@Data
@Builder
@TableName("web_slot_flow")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotFlow extends Model<SlotFlow> {
    /**
     * 广告流量编号
     */
    @TableId
    private Integer flowId;
    /**
     * 广告位编号
     */
    private Integer slotId;
    /**
     * DSP 广告位编号
     */
    private Integer dspSlotId;
    /**
     * 流量值
     */
    private Integer flowSize;
    /**
     * 流量类型
     */
    private Integer flowType;
    /**
     * 是否启动均匀投放，0-否，1-是
     */
    private Object isEvenly;
    /**
     * 投放状态：0-启动，1-停止
     */
    private Integer deliveryStatus;
    /**
     * 投放时间(
     * 比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代)
     */
    private String putTime;
    /**
     * 渠道最高价
     */
    private Integer channelBidfloor;
    /**
     * dsp低价
     */
    private Integer dspBidfloor;
    /**
     * 利润
     */
    private Integer profitRate;
    /**
     * 分成比例
     */
    private String dividedInto;
    /**
     * 扣量比例
     */
    private String deduction;
    /**
     * 开始投放时间
     */
    private Object startTime;
    /**
     * 结束投放时间
     */
    private Object endTime;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 修改时间
     */
    private Date updateTime;
    /**
     * 审核未通过描述理由
     */
    private String reason;
    /**
     * 优先级
     */
    private Integer slotOrder;
    /**
     * 限制请求量
     */
    private Integer requestLimits;
    /**
     * 置顶 0-正常 1-置顶
     */
    private Integer sort;
    /**
     * 手机品牌
     */
    private String phoneBrand;
    /**
     * 最后操作者
     */
    private String handlers;
    /**
     * 自动提价 0-否 1-是
     */
    private Integer autoPrice;
    /**
     * qps 限制
     */
    private Integer qps;

    /**
     * 指定地区
     */
    private String specificArea;

    /**
     * 指定地区 编号
     */
    private String areaId;

    /**
     * 过滤关键字
     */
    private String keyword;

    /**
     * 是否开启秒针过滤：0-否 1-是
     */
    private Integer rtaStatus;

    /**
     * 是否取消频控，0-否，1-是
     */
    private Integer frequencyControlStatus;

    /**
     * 秒针请求限量
     */
    private Integer secondHandSize;
}


