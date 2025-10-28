package com.dezhong.adx.rtb.bean;

import lombok.Data;

import java.util.List;

import java.util.Map;
import java.util.Set;

/**
 * @author by cjf on 2021/04/06.
 */
@Data
public class Slot {
    //DSP 广告位编号
    private Integer dspSlotId;
    // DSP 合作模式 0-固价 1-分成 2-竞价
    private Integer dspSettlementType;
    private Integer dspSlotTypeId;
    //DSP 编号
    private Integer dspId;
    //DSP 名称
    private String dspName;
    //DSP 提供广告位编号
    private String dspSlotCode;
    //DSP 广告位扩展信息
    private String dspSlotExt;
    // 是否均匀投放
    private Boolean isEvenly;
    // 投放时间限制
    private String putTime;
    // 投放时间段
    private int[] timeArray;
    //手机品牌（多个用"，"分隔）
    private String phoneBrand;
    //指定区域
    private String specificArea;
    //指定区域集合
    private Map<String, Set<String>> specificAreas;
    // 路由地址
    private String routeAddress;
    // 路由地址集合
    private List<String> routeAddressList;
    // 加密密钥
    private String ekey;
    // 价格替换宏
    private String priceMacro;
    // 渠道底价
    private Integer channelBidfloor;
    // DSP 底价
    private Integer dspBidFloor;
    // 应用类型/设备类型  1- Android    2 - ios    3 - 鸿蒙  4-其他
    private Integer appType;
    // 广告位优先级
    private Integer slotOrder;
    /**
     * 媒体-应用名称
     */
    private String appName;
    /**
     * 媒体-包名
     */
    private String appBundle;
    /**
     * 媒体-应用版本
     */
    private String appVer;
    private List<String> appVers;
    /**
     * 利润
     */
    private Integer profitRate;

    //渠道编号
    private Integer channelId;
    //渠道名称
    private String channelName;
    //渠道广告位编号
    private Integer slotId;
    //渠道应用编号
    private Integer appId;
    //渠道广告位类型
    private Integer slotTypeId;
    // 广告位流量大小
    private Integer flowSize;
    // 流量类型，1-展示限制，2-请求限制，3-点击限制
    private Integer flowType;
    // 广告位流量总大小
    private Integer flowSizeTotal;
    // 是否测试
    private Boolean isTest;
    // 竞价链接
    private String bidUrl;
    // qps
    private Integer qps;

    // 过滤关键字
    private String keyword;

    //是否自动提价
    private Integer autoPrice;

    // 是否启动投放
    private Boolean rtaStatus;
    // 是否取消频控
    private Boolean frequencyControlStatus;
    // 秒针请求限量
    private Integer secondHandSize;
    // 是否启动域名替换
    private Boolean replaceDomainStatus;
    // 替换主域名功能
    private String primaryDomainName;
    private List<String> primaryDomainNames;
}
