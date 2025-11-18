package com.dezhong.adx.rtb.bean.bid;

import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.bean.Slot;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 统一封装内部 service  响应类
 * 该实体主要提供 controller 素材数据和价格
 * 还有一些入库信息字段
 *
 * @author by cjf on 2020/03/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidResponse {

    // ========== 内部信息 ==========
    private Integer tagid;
    private Slot slot;
    /** 请求时长 */
    private long reqDuration;
    // ========== 竞价信息 ==========
    private String id;
    private String bidid;
    private String impid;
    /** 广告位宽 */
    private Integer sw;
    /** 广告位高 */
    private Integer sh;
    /** 利润,分 */
    private Integer rofit;
    /** 媒体竞价出价,单位0.0000001rmb */
    private Integer bidPrice;
    /** ADX竞价出价,单位0.0000001rmb */
    private Integer bidDspPrice;
    /** dsp的基础出价, 单位0.0000001rmb */
    private Integer basePrice;
    /** dsp获胜价格，单位0.0000001rmb */
    private Integer winPrice;
    /** 我们出价给媒体的，dsp 出价 - rofit */
    private Integer realBidPrice;
    /** 最终拍卖价格,单位0.0000001rmb */
    private Integer auctionPrice;
    // ========  DSP 信息 =========
    /** DSP 填充的创意素材 */
    private Creative creative;
    /** 投放审核的创意 */
    private CreativeDelivery creativeDelivery;
    /** 监测链接 */
    private List<Track> tracking;
    /** 带请求头监测链接 */
    private List<TrackingHeader> trackingHeader;
    /** 胜出通知地址 */
    private String nurl;
    /** 竞价失败回调的URL */
    private String lurl;
    private List<String> nurls;
    /** 0:不用特殊处理  1:需要特殊处理类广告*/
    private int clickposition;

    /** 渠道是否是分成模式 */
    private boolean isDividedInto;
    /** 渠道是否是固价 */
    private boolean isFixedPrice;
    private String dealid;

    /** 广告 ID */
    private String adid;
    /** 创意 ID */
    private String crid;
    /** 内部创意Id */
    private Integer creativeId;

    /** 拓展实体 */
    private BidResponseExt ext;

    /** Dau 配置ID*/
    private Integer dauConfId;

    private String clkDomain;
}

