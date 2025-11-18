package com.dezhong.adx.rtb.manager.paijin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/13 17:22.
 */
@Data
public class PaiJinAdsRes {
    /**
     * 广告位ID
     */
    private String slotId;
    /**
     * 广告唯一标示
     */
    private String adKey;
    /**
     * rtb 参与竞价价格，rtb 模式有填充时有值，(100=1 元)详
     * 情与商务沟通
     */
    private Integer floorPrice;
    /**
     * 物料元数据组
     */
    private List<PaiJinMetaGroupRes> metaGroup;
    /**
     * 广告监控信息
     */
    private List<PaiJinTrackRes> tracks;
    /**
     * 广告 logo 图标地址 媒体需要在渲染的时候添加
     */
    private String adlogo;
    /**
     * 广告小图标地址
     *
     * 媒体需要在渲染的时候添加
     */
    private String adtext;
    /**
     * 开屏广告做适配的时候素材填充背景 图，非开屏广
     * 告忽略
     */
    private String adsimg;
    /**
     * 广告展示 ID
     */
    private String viewId;
    /**
     * HTML 片段
     */
    private String htmlSnippet;
    /**
     * 是否宏替换标志，该字段不为空且值为 1，表示上报
     * 连接 或 clickUrl 需要进行宏替换处理
     */
    private Integer protocolType;
}
