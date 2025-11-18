package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiImpReq {
    /**
     * Imp 对象曝光唯一 ID,由媒体方产生。
     */
    private String id;
    /**
     * 媒体方的广告位 id,由 ssp 提供
     */
    private String tagid;
    /**
     * 横幅广告位信息。只有当前广告位以横幅形式展现时，该对象才会被设置。媒体方对接不填充此对象。
     */
    private XianTuiBannerReq banner;
    /**
     * 原生广告位信息。只有当前广告位以原生广告形式展现时，该对象才会被设置。媒体方对接不填充此对
     * 象。
     */
    private XianTuiNativeReq nativex;
    /**
     *视频广告位信息。只有当前广告位以视频形式展现时，该对象才会被设置。媒体方对接不填充此对象。
     */
    private XianTuiVideoReq video;
    /**
     * 私有交易
     */
    private XianTuiPmpReq pmp;
    /**
     * 是否使用 https 创意 url
     */
    private Boolean secure;
    /**
     * 竞价信息，包含允许的竞价类型和底价。
     */
    private XianTuiBidInfoReq bidinfo;
    /**
     * -允许的最大监测数量，可以针对曝光、点击、Deeplink 分别设置。
     * int32 imptrackerssize int32 clicktrackerssize int32 deeplinktrackerssize
     * 如果该字段为空，表示不限制数量
     */
    private Integer trackingsize;
    /**
     * 交易类型。取值： 0 - RTB
     * 1 - PD
     * 2- PDB
     * - PMP
     */
    private Integer tradingtype;
    /**
     * 媒体识别码，用于区分不同的媒体。
     * 媒体方请求时必填，取值由SSP 分配。媒体方对接不填充此值。
     */
    private String mediacode;
}
