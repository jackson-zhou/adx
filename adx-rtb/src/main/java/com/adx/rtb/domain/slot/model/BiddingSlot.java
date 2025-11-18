package com.adx.rtb.domain.slot.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 竞价用的 Slot 信息（扩展版本，包含更多竞价相关字段）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BiddingSlot {
    // 基础信息
    private Integer slotId;
    private Integer dspSlotId;
    private Integer dspId;
    private String dspName;
    private String dspSlotCode;
    private String dspSlotExt;
    private Integer dspSettlementType; // 0-固价 1-分成 2-竞价
    private Integer channelId;
    private String channelName;
    private Integer appId;
    private Integer slotTypeId;
    
    // 竞价相关
    private Integer slotOrder; // 优先级
    private Integer channelBidfloor; // 渠道底价
    private Integer dspBidFloor; // DSP 底价
    private Integer profitRate; // 利润率
    private Integer autoPrice; // 是否自动提价
    private Integer qps; // QPS 限制
    
    // 匹配规则
    private Boolean isTest; // 是否测试
    private Boolean isEvenly; // 是否均匀投放
    private String putTime; // 投放时间
    private int[] timeArray; // 时间段
    private String phoneBrand; // 手机品牌
    private String specificArea; // 指定区域
    private Map<String, Set<String>> specificAreas; // 区域集合
    private String keyword; // 关键字过滤
    
    // RTA 相关
    private Boolean rtaStatus; // RTA 状态
    private Boolean frequencyControlStatus; // 频控状态
    private Integer secondHandSize; // 秒针请求限量
    
    // 应用信息
    private String appName;
    private String appBundle;
    private String appVer;
    private List<String> appVers;
    private Integer appType; // 1-Android 2-iOS 3-鸿蒙 4-其他
    
    // 流量控制
    private Integer flowSize;
    private Integer flowType; // 1-展示 2-请求 3-点击
    private Integer flowSizeTotal;
    
    // 路由和加密
    private String routeAddress;
    private List<String> routeAddressList;
    private String ekey; // 加密密钥
    private String priceMacro; // 价格宏
    
    // 域名替换
    private Boolean replaceDomainStatus;
    private String primaryDomainName;
    private List<String> primaryDomainNames;
}

